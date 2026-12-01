# CTEs (MySQL 8.0+)

## 1. Plain CTE
```sql
WITH spend AS (SELECT user_id, SUM(total) AS spent FROM orders GROUP BY user_id)
SELECT u.name, s.spent FROM spend s JOIN users u ON u.id = s.user_id;
```
- A named subquery you can reference several times; chain with `WITH a AS (...), b AS (...)`.
- Same speed as a derived table; the gain is readability.

## 2. Recursive CTE
```sql
WITH RECURSIVE chain AS (
  SELECT id, 0 AS depth FROM employees WHERE manager_id IS NULL   -- anchor
  UNION ALL
  SELECT e.id, c.depth + 1 FROM employees e JOIN chain c ON e.manager_id = c.id
) SELECT * FROM chain;
```
- Use for trees (org charts, categories) and number/date series.

## Gotchas
- Missing stop condition: MySQL aborts at `cte_max_recursion_depth` (default 1000).
- A CTE only lives for one statement; for reuse, make a view.
- Column types come from the anchor part: cast there if later rows are wider.
