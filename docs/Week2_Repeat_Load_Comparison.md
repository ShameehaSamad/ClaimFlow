# ClaimFlow – Week 2 Repeat Load Comparison Report

## 1. Objective

Compare two attempts to load the same CSV file and verify that the second attempt does not create duplicate plan records or change the data stored by the first attempt.

## 2. Source File Details

- **File:** `SAS_PLANS_19NOV.csv`
- **Data rows per attempt:** 24,606
- **Header rows:** 1
- **SHA-256:** `c9fcd91bc0f968fb720165012c91defc0a8a1e5c0fc77b602927c86c74528520`
- **Test database:** isolated MySQL 8.4 Testcontainers instance

## 3. Actual Load Comparison

| Comparison item | First load | Second load |
|---|---:|---:|
| Batch ID | 1 | 2 |
| Status | `COMPLETED` | `DUPLICATE_FILE` |
| Input rows | 24,606 | 24,606 |
| Loaded as-is | 0 | 0 |
| Loaded with correction | 18,914 | 0 |
| Left out / skipped | 5,692 | 24,606 |
| Stored plan rows after attempt | 18,914 | 18,914 |
| Duplicate plan-number groups | 0 | 0 |
| Extra duplicate plan rows | 0 | 0 |

## 4. Database Consistency Check

- Plan rows before first load: 0
- Plan rows after first load: 18,914
- Plan rows after second load: 18,914
- Database snapshot SHA-256 after first load: `1af17217408abec2db827d9e2a1798063b88ac82b77dd0c014b24e04f9562cb0`
- Database snapshot SHA-256 after second load: `1af17217408abec2db827d9e2a1798063b88ac82b77dd0c014b24e04f9562cb0`

The matching snapshot hashes indicate that the plan data remained unchanged between the two measured states. A second import-batch audit row is expected and is not a duplicate plan record.

## 5. BRD Requirement

**R29 – Repeat Load Idempotency:** The repeated attempt was identified by the same file SHA-256 and recorded as `DUPLICATE_FILE`. The stored plan count and snapshot remained unchanged, with zero duplicate plan-number groups and zero extra duplicate rows.

## 6. Conclusion

The evidence supports that the first attempt stored 18,914 plans and the second attempt did not add or alter plan data in the isolated test database. Refer to `Week2_Evidence/` for the raw run outputs, SQL/database verification, and Maven test log.
