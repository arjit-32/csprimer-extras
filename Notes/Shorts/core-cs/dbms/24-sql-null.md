# SQL NULL — NULL Isn't Zero: Understanding SQL NULL

- **Series:** Core CS → DBMS (#24)
- **Why it matters:** Avoid common SQL mistakes.

## Overview
`NULL` means "unknown or missing value". It is not zero, not an empty string, and not false. It lets a column say "no data here" without inventing a fake value.

## How It Works
- SQL uses three-valued logic: a comparison with NULL yields UNKNOWN, not true or false.
- `NULL = NULL` and `NULL = 5` are both UNKNOWN. `WHERE` keeps only TRUE rows, so these vanish; use `IS NULL` / `IS NOT NULL`.
- Arithmetic with NULL gives NULL (`5 + NULL` is NULL).
- `SUM`, `AVG`, `COUNT(col)` skip NULLs; `COUNT(*)` counts all rows.
- `NOT IN (...)` with a NULL in the list returns no rows; prefer `NOT EXISTS`.

## Example
```sql
SELECT * FROM users WHERE deleted_at = NULL;   -- always 0 rows
SELECT * FROM users WHERE deleted_at IS NULL;  -- correct
SELECT COALESCE(nickname, name) FROM users;
```
`deleted_at` is NULL for active users, so `deleted_at != '2026-01-01'` also excludes them. The pg driver returns NULL as JavaScript `null`.

## Watch Out
- Empty string and 0 are real values; NULL is absence. Oracle treats empty string as NULL, but PostgreSQL and MySQL do not.
- NULL causes silently missing rows and wrong averages.
- `COALESCE(col, default)` replaces NULL with a fallback.

## Remember
NULL means unknown, so comparisons with it are UNKNOWN: use IS NULL.

## Script Overview
- **Hook:** "WHERE x = NULL returns nothing, every time. Why?"
  - Show: Face-to-camera, then a terminal running the query with 0 rows.
- **Point 1:** "NULL means unknown, not zero or empty string."
  - Show: Text overlay: NULL, 0 and '' with not-equal signs.
- **Point 2:** "Comparing with NULL gives UNKNOWN, and WHERE drops those rows."
  - Show: Text overlay: NULL = NULL gives UNKNOWN.
- **Point 3:** "Aggregates skip NULLs, and NOT IN with a NULL returns nothing."
  - Show: Terminal: COUNT(*) vs COUNT(col) on a small table.
- **Example:** "Active users have NULL deleted_at, so use IS NULL and COALESCE."
  - Show: SQL block from the Example in the editor.
- **Takeaway:** "NULL is unknown. Use IS NULL, never equals."
  - Show: Face-to-camera with the Remember line as text overlay.
