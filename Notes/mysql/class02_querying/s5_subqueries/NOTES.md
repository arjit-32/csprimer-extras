# Subqueries

## 1. Kinds
| Kind | Returns | Example use |
|---|---|---|
| Scalar | one value | `salary > (SELECT AVG(salary) ...)` |
| `IN` | one column | `id IN (SELECT user_id ...)` |
| `EXISTS` | true/false | `NOT EXISTS (SELECT 1 ... WHERE o.user_id = u.id)` |
| Correlated | re-evaluated per outer row | latest/biggest per user |
| Derived table | a table in `FROM` | `FROM (SELECT ...) AS t` |

## 2. Subquery or JOIN?
- Need columns from both tables: `JOIN`.
- Only checking existence: `EXISTS` (stops at first match, no duplicates).
- Readability first; MySQL 8 turns many `IN`/`EXISTS` into semi-joins automatically.

## Gotchas
- **`NOT IN` + a NULL in the list returns nothing.** Use `NOT EXISTS` or filter NULLs.
- Derived tables **must have an alias** in MySQL.
- Error 1093: you cannot `UPDATE`/`DELETE` a table while selecting from it in a subquery; wrap the subquery in a derived table.
- No `LIMIT` inside an `IN (...)` subquery.
