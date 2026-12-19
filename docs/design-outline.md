# ClaimFlow – Week 1 Design Outline

## 1. Organisation

### What I will build
- Support multiple companies within a single system installation.
- Register Suvidha Assure Services Private Limited as the first company.
- Maintain separate data for each company.
- Restrict companies from accessing other companies' records.
- Return a "Not found" response when a company attempts to access another company's records.
- Verify company-level data isolation through automated tests.

### Waiting for clarification
- How will additional companies be created and registered?
- Who will have permission to create or manage companies?
- What company information is mandatory during registration?


## 2. Branches

### What I will build
- Allow each company to have its own branches.
- Associate users with their respective branches.
- Maintain branch information for claim tracking.
- Record the user's branch whenever a claim is updated.
- Maintain separate claim numbering for each branch and financial year.

### Waiting for clarification
- What are the actual branch names and details?
- Can a user belong to multiple branches?
- Who is responsible for creating and managing branches?
- How should a user's active branch be selected?

## 3. User Roles

### What I will build
- Implement the six user roles specified in the BRD:
  1. Administrator
  2. Contact Centre Agent
  3. Claims Executive
  4. Technical Officer
  5. Service Partner
  6. Finance
- Provide access according to each user's role and responsibilities.
- Restrict Service Partners to their assigned claims.
- Prevent one Service Partner from accessing another Service Partner's claims and rates.
- Maintain records of user activities and claim changes.

### Waiting for clarification
- What is the detailed permission for each role and module?
- Can one user have multiple roles?
- Can users work across multiple branches?
- Who is responsible for assigning and changing user roles?

## 4. Claim Numbering

### What I will build
- Generate a unique claim number for every registered claim.
- Maintain separate numbering sequences for each branch and financial year.
- Prevent duplicate and missing claim numbers.
- Ensure consecutive numbering even when multiple users register claims simultaneously.
- Retain the claim number when a claim is cancelled, along with the cancellation reason.

### Waiting for clarification
- What is the exact claim number format?
- How should the financial year appear in the claim number?
- What should happen to numbering when a new financial year begins?
- How should claim numbering be handled if a claim is transferred between branches?

## 5. Stage Sequence

### What I will build
- Implement the fixed claim stages in the sequence specified by the BRD:
  1. Registered
  2. Partner assigned
  3. Diagnosed
  4. Estimate submitted
  5. Approved for repair / Approved for replacement / Rejected
  6. Repaired / Voucher issued
  7. Customer confirmed
  8. Closed
- Prevent users from skipping mandatory stages.
- Validate every stage transition before allowing it.
- Maintain claim history, including the stage, responsible user and timestamp.
- Allow a closed claim to be reopened within 30 days if the same fault returns, with a reason.

### Waiting for clarification
- Which user roles can move claims between stages?
- What are the exact conditions for each stage transition?
- What happens when a customer does not confirm the repair?
- Are there any exceptions to the fixed stage sequence?

---

## Open Questions and Assumptions

- All unanswered points will be discussed with the client or recorded as assumptions with mentor approval.
- No missing business rules will be implemented based on guesses.
- The design will be updated after receiving client clarification.
- The final design document will be shared with the mentor for review and approval.

<div style="break-after: page;"></div>



# Week 2 – Repeat Load Verification

## 1. Objective

To verify that the same CSV file can be loaded multiple times without creating duplicate records or changing the existing results.

## 2. Source File Details

- File Name: SAS_PLANS_19NOV.csv
- Total Data Rows: 24,606
- Header Rows: 1
- Initial Row Count Verification: Completed

## 3. Test Scenarios

### Test Case 1: First File Load

**Objective:** Verify that the source CSV file is processed successfully.

**Expected Result:**
- File should be processed through the background loader.
- Valid records should be loaded.
- Corrected and rejected records should be accounted for.
- Import report should show the processing summary.

### Test Case 2: Second File Load

**Objective:** Verify repeat-load behaviour using the same source file.

**Expected Result:**
- The same file should not create duplicate records.
- Existing load results should remain unchanged.
- The second load should be handled consistently.

### Test Case 3: Row Count and Report Verification

**Objective:** Verify that all source rows are accounted for in the import report.

**Expected Result:**
- Loaded, Corrected, and Left out counts should be available.
- The total of these categories should account for all 24,606 data rows.
- Reasons should be available for corrected or left-out records where applicable.

## 4. BRD Requirement Verification

- **R27:** File loading through a background job.
- **R28:** Every row accounted for as Loaded, Corrected, or Left out, with reasons where applicable.
- **R29:** Repeated loading of the same file must not change the result.

## 5. Verification Summary

The repeat-load verification covers background processing, row-level accounting, duplicate prevention, and consistency of results across repeated loads.

## 6. Test Execution Results

| Test Scenario | Expected Result | Status |
|---|---|---|
| First File Load | File processed successfully | To be recorded |
| Second File Load | No additional duplicate records | To be recorded |
| Report Comparison | Counts match source rows | To be recorded |
| Database Duplicate Check | No duplicate records created | To be recorded |

## 7. Final Verification Checklist

- [ ] First load verified
- [ ] Second load verified
- [ ] First and second load results compared
- [ ] Source row count compared with import report
- [ ] Duplicate records checked
- [ ] R27 verified
- [ ] R28 verified
- [ ] R29 verified

## 8. Conclusion

The verification activities are designed to confirm background CSV processing, complete row accounting, and repeat-load consistency. Final results should be recorded based on the executed tests.
