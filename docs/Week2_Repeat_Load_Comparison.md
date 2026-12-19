# ClaimFlow – Week 2 Repeat Load Comparison Report

## 1. Objective

To compare the results of the first and second loading of the same CSV file and verify that repeated loading does not create duplicate records or change existing results.

## 2. Source File Details

- **File Name:** SAS_PLANS_19NOV.csv
- **Total Data Rows:** 24,606
- **Header Rows:** 1
- **File Format:** CSV

## 3. Load Comparison

| Comparison Item | First Load | Second Load |
|---|---|---|
| Source File | SAS_PLANS_19NOV.csv | SAS_PLANS_19NOV.csv |
| Input Data Rows | 24,606 | 24,606 |
| File Processing | Initial processing | Repeat processing |
| Batch Identification | To be recorded | To be recorded |
| Database Records | To be recorded | To be recorded |
| Duplicate Records | To be checked | To be checked |

## 4. Comparison Checks

### 4.1 File Consistency
Verify that the same source file is used for both load attempts.

### 4.2 Batch Identification
Compare the batch identifiers to confirm the expected repeat-load handling.

### 4.3 Database Record Count
Compare database record counts before and after the second load.

### 4.4 Duplicate Prevention
Verify that the second load does not introduce duplicate records.

### 4.5 Report Consistency
Compare the import reports and confirm that the results remain consistent.

## 5. Expected Results

- The same source file should be recognised during repeat loading.
- Existing records should not be duplicated.
- Database record counts should remain consistent after repeat loading.
- Import results should remain unchanged.
- All source rows should be accounted for in the import report.

## 6. BRD Requirement

**R29 – Repeat Load Idempotency**

Loading the same file again must not change the existing result or create additional duplicate records.

## 7. Conclusion

The comparison report provides a structured approach to checking repeat-load consistency, batch identification, database record counts, and duplicate prevention.

Actual comparison values and supporting evidence must be added after execution and verification.