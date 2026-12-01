# Indexing & EXPLAIN

## 1. Index basics
- An index (B-tree) lets MySQL jump to rows instead of scanning the table. Cost: slower writes, more disk.
- Already indexed: `PRIMARY KEY`, `UNIQUE`, and foreign-key columns.
```sql
CREATE INDEX idx_users_country ON users (country);
CREATE INDEX idx_orders_user_status ON orders (user_id, status);   -- composite
DROP INDEX idx_users_country ON users;
```
- Index columns you use in `WHERE`, `JOIN ON`, `ORDER BY`. Skip low-cardinality columns (e.g. a boolean).

## 2. Composite: leftmost prefix
- `(user_id, status)` helps `WHERE user_id = ?` and `WHERE user_id = ? AND status = ?`, **not** `WHERE status = ?`.
- Put equality columns first, the range column last.

## 3. Read EXPLAIN
```sql
EXPLAIN SELECT * FROM users WHERE country = 'IN';
EXPLAIN ANALYZE SELECT ...;     -- 8.0.18+: runs the query, shows real time
```
| Column | Look for |
|---|---|
| `type` | `const` / `eq_ref` / `ref` / `range` good; `index` meh; `ALL` = full scan |
| `key` | index chosen (`NULL` = none) |
| `rows` | estimated rows read (lower is better) |
| `Extra` | `Using filesort`, `Using temporary` = extra work |

## 4. Query performance habits
- Select only needed columns; avoid `SELECT *`.
- Paginate with keyset, not big `OFFSET`.
- Avoid N+1: one query with a `JOIN` / `IN` instead of a query per row.
- Turn on the slow query log to find real offenders.

## Gotchas
- Function on an indexed column (`LOWER(email) = ...`, `YEAR(created_at) = ...`) disables the index; rewrite as a range.
- `LIKE '%x'` (leading wildcard) cannot use the index.
- Implicit type conversion (comparing a string column to a number) can skip the index.
- A tiny table may show `ALL` even with an index: the optimizer judges a scan cheaper.
