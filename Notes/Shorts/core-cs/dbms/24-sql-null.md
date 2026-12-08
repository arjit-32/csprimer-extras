# SQL NULL — NULL Isn't Zero: Understanding SQL NULL

- **Series:** Core CS → DBMS (#24)
- **Why it matters:** Avoid common SQL mistakes.

## Overview
`NULL` means "unknown or missing value". It is not zero, not an empty string, and not false. It lets a column say "no data here" without inventing a fake value.

## How It Works
- SQL uses three-valued logic: a comparison with NULL yields UNKNOWN, not true or false.
- `NULL = NULL` and `NULL = 5` are both UNKNOWN. `WHERE` keeps only TRUE rows, so use `IS NULL` / `IS NOT NULL`.
- Arithmetic with NULL gives NULL (`5 + NULL` is NULL).
- `SUM`, `AVG` and `COUNT(col)` skip NULLs. `COUNT(*)` counts all rows.
- `NOT IN (...)` with a NULL in the list returns no rows. Prefer `NOT EXISTS`.

## Example
```sql
SELECT * FROM users WHERE deleted_at = NULL;   -- always 0 rows
SELECT * FROM users WHERE deleted_at IS NULL;  -- correct
SELECT COALESCE(nickname, name) FROM users;    -- fallback
```
`deleted_at != '2026-01-01'` also excludes active users, since their `deleted_at` is NULL.

## Watch Out
- Empty string and 0 are real values. Oracle treats empty string as NULL, but PostgreSQL and MySQL don't.
- NULL causes silently missing rows and wrong averages.

## Key Takeaways
- NULL means unknown, not zero or empty.
- Comparisons with NULL are UNKNOWN, so rows vanish from `WHERE`.
- Use `IS NULL` and `COALESCE`.

## Remember
NULL means unknown, so comparisons with it are UNKNOWN: use IS NULL.
