# CRUD

## 1. The four verbs
| Verb | SQL | Rule |
|---|---|---|
| Create | `INSERT INTO t (cols) VALUES (...)` | name the columns; batch rows in one statement |
| Read | `SELECT ... FROM t WHERE ...` | list columns, avoid `SELECT *` in app code |
| Update | `UPDATE t SET c = v WHERE ...` | no `WHERE` = every row |
| Delete | `DELETE FROM t WHERE ...` | run the same `WHERE` as a `SELECT` first |

## 2. Upsert (MySQL)
```sql
INSERT INTO users (id, name, email, country) VALUES (1,'Asha','a@x.com','IN') AS new
ON DUPLICATE KEY UPDATE name = new.name;
```
- Triggers on any `PRIMARY`/`UNIQUE` key clash.
- Row alias `AS new` needs 8.0.19+; the old `VALUES(col)` form is deprecated since 8.0.20.

## 3. Soft delete
- Add a flag (`is_active` / `deleted_at`) and filter on it; keeps history and FKs intact.
- Every read must remember the filter (a view helps).

## Gotchas
- `LAST_INSERT_ID()` after a multi-row insert returns the **first** new id.
- Big deletes: delete in batches (`LIMIT 1000`) and repeat until 0 rows affected.
- `autocommit` is on: each statement commits immediately unless you open a transaction.
