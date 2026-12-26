# Week 2 CSV Load Verification

## 1. Objective

Verify that loading `SAS_PLANS_19NOV.csv` twice creates no duplicate plans and leaves the first run's stored records unchanged.

## 2. Test environment

- Backend loader from the ClaimFlow project
- Isolated MySQL 8.4 database
- Same CSV file and loader report directory for both runs
- Verification date 26 December 2026

The existing project database and loader source were left unchanged.

## 3. Execution results

| Metric | First run | Second run |
|---|---:|---:|
| Batch ID | 1 | 2 |
| Status | COMPLETED | DUPLICATE_FILE |
| Input records | 24,606 | 24,606 |
| Loaded as-is | 0 | 0 |
| Loaded with correction | 18,914 | 0 |
| Left out | 5,692 | 24,606 |
| Stored plan rows | 18,914 | 18,914 |
| Duplicate plan-number groups | 0 | 0 |

## 4. Comparison and conclusion

The first run inserted 18,914 plans. The second run detected the identical file hash and left out all input rows. The database row count remained 18,914.

The SHA-256 snapshot of all stored plan columns matched after both runs. No duplicate plan-number groups or extra duplicate rows were found. The second batch ID identifies a separate import audit entry.

See the [detailed comparison](evidence/comparison_report.txt) for first-run exclusion reasons.

## 5. Evidence

- [First run output](evidence/load1_output.txt)
- [Second run output](evidence/load2_output.txt)
- [Comparison report](evidence/comparison_report.txt)
- [Database queries and results](evidence/database_verification.txt)
- [Test execution log](evidence/execution_test_log.txt)

## 6. Result

**PASS** — The repeated load created no duplicate plans and left the stored plan data unchanged in the isolated test database.