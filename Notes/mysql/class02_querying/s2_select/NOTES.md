# SELECT

## 1. Clause order
Written: `SELECT ... FROM ... WHERE ... GROUP BY ... HAVING ... ORDER BY ... LIMIT`.
Evaluated: `FROM` -> `WHERE` -> `GROUP BY` -> `HAVING` -> `SELECT` -> `ORDER BY` -> `LIMIT`.
So `WHERE` cannot see a `SELECT` alias; `ORDER BY` can.

## 2. Filters
```sql
WHERE age BETWEEN 25 AND 35 AND country IN ('IN','CN') AND name LIKE 'A%'
WHERE manager_id IS NULL        -- never "= NULL"
```
- `LIKE 'abc%'` can use an index; `LIKE '%abc'` cannot.

## 3. CASE and DISTINCT
```sql
SELECT DISTINCT country FROM users;
SELECT CASE WHEN age >= 40 THEN 'senior' ELSE 'junior' END AS band FROM users;
```

## 4. Pagination
| Style | Query | Use |
|---|---|---|
| Offset | `ORDER BY id LIMIT 20 OFFSET 40` | small tables; slows down with depth |
| Keyset | `WHERE id > :last_seen ORDER BY id LIMIT 20` | big tables, infinite scroll |

## Gotchas
- `LIMIT` without `ORDER BY` returns arbitrary rows.
- Any comparison with `NULL` is unknown: use `IS NULL`, `COALESCE(x, 0)`.
