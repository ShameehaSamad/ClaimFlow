package ClaimFlow.claimflow_backend;

import ClaimFlow.claimflow_backend.loader.BackgroundLoader;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.HexFormat;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.testcontainers.containers.MySQLContainer;

import static org.junit.jupiter.api.Assertions.*;

class LoaderEvidenceRunTest {
    private static final String COMPANY_SQL = "SELECT company_id FROM organisation WHERE code = 'SAS'";
    private static final String COUNT_SQL = "SELECT COUNT(*) FROM plan WHERE company_id = ?";
    private static final String DUP_SQL = """
            SELECT COUNT(*) AS duplicate_groups, COALESCE(SUM(n - 1), 0) AS extra_rows
            FROM (SELECT plan_no, COUNT(*) AS n FROM plan WHERE company_id = ?
                  GROUP BY plan_no HAVING COUNT(*) > 1) d
            """;
    private static final String BATCH_SQL = """
            SELECT id, file_name, file_sha256, status, total_rows, loaded_as_is_count,
                   loaded_with_correction_count, skipped_count
            FROM plan_import_batch WHERE company_id = ? AND file_sha256 = ?
            ORDER BY id DESC LIMIT 1
            """;
    private static final String SNAPSHOT_SQL = "SELECT * FROM plan WHERE company_id = ? ORDER BY id";

    record State(long count, long duplicateGroups, long extraRows, String digest) {}
    record Run(Map<String,Object> batch, State state) {}

    @Test
    void executeActualLoaderTwice() throws Exception {
        Path csv = Path.of(System.getenv("CSV_PATH")).toAbsolutePath();
        Path out = Path.of(System.getenv("EVIDENCE_DIR")).toAbsolutePath();
        Files.createDirectories(out);
        String sha = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(csv)));
        try (var mysql = new MySQLContainer<>("mysql:8.4")) {
            mysql.start();
            try (var context = new SpringApplication(ClaimflowBackendApplication.class).run(
                    "--server.port=0",
                    "--spring.datasource.url=" + mysql.getJdbcUrl(),
                    "--spring.datasource.username=" + mysql.getUsername(),
                    "--spring.datasource.password=" + mysql.getPassword(),
                    "--spring.jpa.show-sql=false", "--spring.devtools.restart.enabled=false",
                    "--logging.level.root=WARN", "--app.loader.report.enabled=false")) {
                var jdbc = context.getBean(JdbcTemplate.class);
                var loader = context.getBean(BackgroundLoader.class);
                String company = jdbc.queryForObject(COMPANY_SQL, String.class);
                State before = state(jdbc, company);
                Run first = run(loader, jdbc, company, sha, csv, out.resolve("load1_output.txt"), 1);
                Run second = run(loader, jdbc, company, sha, csv, out.resolve("load2_output.txt"), 2);
                String db = """
                        Database: isolated MySQL 8.4 Testcontainers instance
                        Scope: organisation code SAS, company_id = %s
                        All counts below are measured from the database.
                        
                        SQL: %s
                        Bind: company_id
                        SQL: %s
                        Bind: company_id
                        SQL: %s
                        Bind: company_id, CSV SHA-256
                        SQL: %s
                        Bind: company_id
                        Snapshot: SHA-256 over every column of every matching row in id order, with length-prefixed values.
                        
                        Before run 1: %s
                        After run 1: %s
                        After run 2: %s
                        Batch 1: %s
                        Batch 2: %s
                        """.formatted(company, COUNT_SQL, DUP_SQL, BATCH_SQL, SNAPSHOT_SQL,
                        before, first.state(), second.state(), first.batch(), second.batch());
                Files.writeString(out.resolve("database_verification.txt"), db);
                boolean unchanged = first.state().digest().equals(second.state().digest());
                boolean sameCount = first.state().count() == second.state().count();
                String comparison = """
                        Week 2 CSV load comparison
                        
                        File: %s
                        SHA-256: %s
                        Environment: isolated MySQL 8.4, same loader and same report directory for both runs.
                        
                        Run 1 batch: %s
                        Run 2 batch: %s
                        Row count before run 1: %d
                        Row count after run 1: %d
                        Row count after run 2: %d
                        Same row count after both runs: %s
                        All existing plan columns unchanged after run 2 (snapshot SHA-256): %s
                        Duplicate plan-number groups after run 1: %d
                        Duplicate plan-number groups after run 2: %d
                        Extra duplicate rows after run 2: %d
                        
                        A second batch audit row is expected. It does not represent a duplicate plan.
                        """.formatted(csv.getFileName(), sha, first.batch(), second.batch(), before.count(),
                        first.state().count(), second.state().count(), sameCount, unchanged,
                        first.state().duplicateGroups(), second.state().duplicateGroups(), second.state().extraRows());
                Files.writeString(out.resolve("comparison_report.txt"), comparison);
                assertEquals("COMPLETED", first.batch().get("status"));
                assertEquals("DUPLICATE_FILE", second.batch().get("status"));
                assertTrue(first.state().count() > before.count(), "First run should insert plans");
                assertTrue(sameCount, "Second run changed plan count");
                assertTrue(unchanged, "Second run changed plan data");
                assertEquals(0L, second.state().duplicateGroups());
            }
        }
    }

    private Run run(BackgroundLoader loader, JdbcTemplate jdbc, String company, String sha,
            Path csv, Path file, int number) throws Exception {
        var buffer = new ByteArrayOutputStream();
        var originalOut = System.out;
        var originalErr = System.err;
        try (var capture = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            System.setErr(capture);
            System.out.println("Run " + number + " started: " + Instant.now());
            System.out.println("CSV: " + csv);
            System.out.println("SHA-256: " + sha);
            loader.run(csv.toString());
            Map<String,Object> batch = jdbc.queryForMap(BATCH_SQL, company, sha);
            State state = state(jdbc, company);
            System.out.println("Database batch result: " + batch);
            System.out.println("Database state: " + state);
            System.out.println("Run " + number + " finished: " + Instant.now());
            return new Run(batch, state);
        } catch (Exception e) {
            e.printStackTrace(System.err);
            throw e;
        } finally {
            System.setOut(originalOut);
            System.setErr(originalErr);
            Files.write(file, buffer.toByteArray());
        }
    }

    private State state(JdbcTemplate jdbc, String company) throws Exception {
        long count = jdbc.queryForObject(COUNT_SQL, Long.class, company);
        Map<String,Object> dup = jdbc.queryForMap(DUP_SQL, company);
        var digest = MessageDigest.getInstance("SHA-256");
        try (var conn = jdbc.getDataSource().getConnection();
             var stmt = conn.prepareStatement(SNAPSHOT_SQL)) {
            stmt.setString(1, company);
            try (var rs = stmt.executeQuery()) {
                int columns = rs.getMetaData().getColumnCount();
                while (rs.next()) {
                    for (int col = 1; col <= columns; col++) {
                        String value = rs.getString(col);
                        byte[] bytes = value == null ? new byte[0] : value.getBytes(StandardCharsets.UTF_8);
                        digest.update(ByteBuffer.allocate(4).putInt(value == null ? -1 : bytes.length).array());
                        digest.update(bytes);
                    }
                }
            }
        }
        return new State(count, ((Number)dup.get("duplicate_groups")).longValue(),
                ((Number)dup.get("extra_rows")).longValue(), HexFormat.of().formatHex(digest.digest()));
    }
}