# ClaimFlow – Week 2 Test Execution Report

## 1. Test Overview

**Task:** Repeat Load Verification

**Project:** ClaimFlow Phase 1

**Source File:** SAS_PLANS_19NOV.csv

**Total Data Rows:** 24,606

**Header Rows:** 1

**Objective:** To verify CSV file processing, repeat-load consistency, row-count accounting, and duplicate prevention.

## 2. Test Environment

- Application: ClaimFlow
- Backend: Spring Boot
- Database: MySQL
- Test Type: CSV Loader Verification
- Input Format: CSV

## 3. Test Scenarios

### TC01 – First Load Verification

**Purpose:** Verify that the source CSV file is processed through the background loader.

**Test Procedure:**
1. Select the source CSV file.
2. Submit the file for processing.
3. Check the loader execution.
4. Review the import summary.

**Expected Result:**
- The file should be processed successfully.
- Valid records should be loaded.
- Corrected and left-out records should be accounted for.
- An import summary should be generated.

### TC02 – Second Load Verification

**Purpose:** Verify that loading the same source file again does not change the existing results.

**Test Procedure:**
1. Submit the same CSV file again.
2. Review the second load result.
3. Compare the first and second load results.

**Expected Result:**
- The same file should not create additional duplicate records.
- Existing results should remain unchanged.
- Repeat loading should be handled consistently.

### TC03 – Row Count Verification

**Purpose:** Verify that the import report accounts for every source data row.

**Test Procedure:**
1. Identify the source file data-row count.
2. Review the import report.
3. Compare the source row count with the report categories.

**Expected Result:**
- Loaded, Corrected, and Left out counts should be available.
- The combined count should account for all 24,606 source data rows.
- Reasons should be provided for corrected or left-out records wherever applicable.

### TC04 – Duplicate Record Verification

**Purpose:** Verify that repeated file loading does not create duplicate records.

**Test Procedure:**
1. Review the database records after the first load.
2. Execute the same file again.
3. Compare database record counts.
4. Check for duplicate records.

**Expected Result:**
- No additional duplicate records should be created.
- Existing database records should remain consistent.

## 4. Expected Test Outcomes

| Test Case | Expected Outcome |
|---|---|
| TC01 – First Load | Successful file processing |
| TC02 – Second Load | No additional duplicate records |
| TC03 – Row Count | All 24,606 data rows accounted for |
| TC04 – Duplicate Check | No duplicate records created |

## 5. BRD Requirement Mapping

| Requirement | Description | Verification |
|---|---|---|
| R27 | File loading through a background job | Background loader execution |
| R28 | Every row accounted for as Loaded, Corrected, or Left out | Import report comparison |
| R29 | Repeated loading must not change the result | First and second load comparison |

## 6. Verification Evidence to Collect

- Source CSV row-count evidence.
- First load execution result.
- Second load execution result.
- Import report from both loads.
- Database row-count comparison.
- Duplicate record verification result.

## 7. Conclusion

This test execution report defines the verification approach for the ClaimFlow CSV loader. The test scenarios cover background processing, row-level accounting, repeat-load consistency, and duplicate prevention.

Final execution evidence and actual results should be attached after the corresponding verification activities are performed.