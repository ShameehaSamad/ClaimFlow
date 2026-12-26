# ClaimFlow – Week 2 Test Execution Report

## 1. Test Overview

- **Task:** Repeat Load Verification
- **Project:** ClaimFlow Phase 1
- **Source file:** `SAS_PLANS_19NOV.csv`
- **Source data rows:** 24,606 (one header row excluded)
- **Execution date:** 26 December 2026
- **Objective:** Verify first-load row accounting, repeat-load handling, and duplicate prevention.

## 2. Test Environment

- Application component: ClaimFlow `BackgroundLoader`
- Test database: isolated MySQL 8.4 Testcontainers instance
- Test framework: JUnit 5 / Maven
- Test class: `ClaimFlow.claimflow_backend.LoaderEvidenceRunTest`

## 3. Executed Test Scenarios and Results

| Test scenario | Actual result | Status |
|---|---|---|
| TC01 – First load | Batch 1 `COMPLETED`; 18,914 loaded with correction; 5,692 left out | PASS |
| TC02 – Second load | Batch 2 `DUPLICATE_FILE`; all 24,606 input rows skipped; stored count remained 18,914 | PASS |
| TC03 – Row count | 0 + 18,914 + 5,692 = 24,606 source data rows | PASS |
| TC04 – Duplicate/data integrity | 0 duplicate plan-number groups; 0 extra duplicate rows; database snapshot unchanged after second attempt | PASS |

## 4. Maven Test Execution

The supplied execution log records:

- Test class: `ClaimFlow.claimflow_backend.LoaderEvidenceRunTest`
- Tests run: 1
- Failures: 0
- Errors: 0
- Skipped: 0
- Build result: `BUILD SUCCESS`
- Test elapsed time: 382.1 seconds

## 5. BRD Requirement Mapping

| Requirement | Verification evidence | Result |
|---|---|---|
| R27 – Background file loading | Integration test invokes the ClaimFlow `BackgroundLoader` against the source CSV | Executed |
| R28 – Every row accounted for | First-load counts total 24,606; left-out reason breakdown is included in the comparison evidence | PASS |
| R29 – Repeat load does not change result | Second batch is `DUPLICATE_FILE`; row count and database snapshot remain unchanged | PASS |

## 6. Evidence Included

See `Week2_Evidence/`:

- `LoaderEvidenceRunTest.java` – test source
- `load1_output.txt` – first run output
- `load2_output.txt` – second run output
- `comparison_report.txt` – row reasons and run comparison
- `database_verification.txt` – SQL queries, counts, and snapshot values
- `execution_test_log.txt` – Maven test result
- `README.md` – evidence index and summary

## 7. Conclusion and Scope

The supplied test evidence shows a successful first load and duplicate-file handling on the second attempt. The isolated MySQL test database contained 18,914 plan rows after both attempts; no duplicate plan-number groups or extra duplicate rows were found, and the measured database snapshot was unchanged after the second attempt.

These results are from the isolated Testcontainers test database. They do not claim that a production database was tested.
