# ClaimFlow – Week 2 Row Count Verification Report

## 1. Objective

To verify that every data row in the source CSV file is accounted for in the ClaimFlow import report.

## 2. Source File Details

- **File Name:** SAS_PLANS_19NOV.csv
- **Total Data Rows:** 24,606
- **Header Rows:** 1
- **File Format:** CSV

## 3. Row Count Verification

The source file contains 24,606 data rows, excluding the header row.

The import report should account for all source rows under the following categories:

1. Loaded
2. Corrected
3. Left out

## 4. Expected Row Count Calculation

**Formula:**

Total Source Rows = Loaded + Corrected + Left out

**Expected Total:** 24,606

| Category | Expected Verification |
|---|---|
| Loaded | Count to be recorded |
| Corrected | Count to be recorded |
| Left out | Count to be recorded |
| Total Accounted Rows | 24,606 |

## 5. Verification Procedure

1. Identify the total number of data rows in the source CSV file.
2. Execute the CSV loader.
3. Obtain the import report.
4. Record the Loaded, Corrected, and Left out counts.
5. Add the three category counts.
6. Compare the calculated total with the source file's 24,606 data rows.
7. Check that corrected and left-out records have appropriate reasons.

## 6. BRD Requirement Mapping

**R28 – Row Accounting**

Every source row must be accounted for as Loaded, Corrected, or Left out, with a reason wherever applicable.

## 7. Expected Result

- Every source data row should be accounted for.
- The total of Loaded, Corrected, and Left out should equal 24,606.
- Corrected and left-out records should have appropriate reasons.
- No source data row should be unaccounted for.

## 8. Conclusion

This report defines the row-count verification process for the ClaimFlow CSV loader and provides a basis for comparing source file records with the import report.