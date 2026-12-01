-- CTE demo (MySQL 8.0+). Run class00_sample_data/schema.sql first.
USE notes_shop;

-- Plain CTE: a named, readable subquery
WITH spend AS (
  SELECT user_id, SUM(total) AS spent
  FROM orders WHERE status <> 'cancelled' GROUP BY user_id
)
SELECT u.name, s.spent
FROM spend s JOIN users u ON u.id = s.user_id
ORDER BY s.spent DESC;
-- Ben 240 | Asha 110 | Dina 5

-- Several CTEs can build on each other
WITH paid AS (SELECT * FROM orders WHERE status = 'paid'),
     big  AS (SELECT * FROM paid WHERE total >= 90)
SELECT id, total FROM big;        -- 1: 90 | 3: 200

-- Recursive CTE: walk the org chart from the top
WITH RECURSIVE chain AS (
  SELECT id, name, 0 AS depth FROM employees WHERE manager_id IS NULL   -- anchor
  UNION ALL
  SELECT e.id, e.name, c.depth + 1
  FROM employees e JOIN chain c ON e.manager_id = c.id                  -- recurse
)
SELECT name, depth FROM chain ORDER BY depth, name;
-- Root 0 | Ann 1 | Bob 1 | Cy 2 | Di 2 | Ed 2

-- Counting series; MySQL stops at cte_max_recursion_depth (default 1000)
WITH RECURSIVE n AS (SELECT 1 AS i UNION ALL SELECT i + 1 FROM n WHERE i < 5)
SELECT SUM(i) FROM n;             -- 15
