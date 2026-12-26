# ClaimFlow – Week 2 Row Count Verification Report

## 1. Objective

Verify that every source CSV data row is accounted for by the first import attempt and that the repeated-file attempt is recorded without inserting duplicate plans.

## 2. Source File Details

- **File:** `SAS_PLANS_19NOV.csv`
- **Data rows:** 24,606
- **Header rows:** 1
- **File SHA-256:** `c9fcd91bc0f968fb720165012c91defc0a8a1e5c0fc77b602927c86c74528520`

## 3. First Load – Row Accounting

| Category | Actual rows |
|---|---:|
| Loaded as-is | 0 |
| Loaded with correction | 18,914 |
| Left out | 5,692 |
| **Total accounted for** | **24,606** |

Calculation: 0 + 18,914 + 5,692 = 24,606. The result matches the source data-row count.

The loader evidence records these left-out reasons:

| Left-out reason | Rows |
|---|---:|
| Invalid invoice value | 3,231 |
| Repeated `PLAN_NO` in source CSV; all rows with this `PLAN_NO` were left out | 1,507 |
| `INVOICE_VAL` is required | 496 |
| `PINCODE` is required | 213 |
| Invalid pincode | 198 |
| Invalid pincode; Invalid invoice value | 45 |
| `PINCODE` is required; `INVOICE_VAL` is required | 2 |
| **Total left out** | **5,692** |

## 4. Second Load – Duplicate File Handling

The same file hash was recognised as already imported. Batch 2 was recorded with status `DUPLICATE_FILE`; 24,606 input rows were skipped on this repeat attempt. The stored plan count remained 18,914.

## 5. BRD Requirement Mapping

**R28 – Row Accounting:** First-load categories account for all 24,606 source rows. The detailed loader output and comparison report contain the recorded exclusion reasons.

## 6. Conclusion

The first-load row-accounting total matches the source CSV row count exactly. The second attempt was recognised as a duplicate file and did not add plan rows. See `Week2_Evidence/` for the execution and database evidence.
