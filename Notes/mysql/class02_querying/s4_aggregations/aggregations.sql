-- Aggregation demo. Run class00_sample_data/schema.sql first.
USE notes_shop;

SELECT COUNT(*) AS n, SUM(total) AS revenue, AVG(total) AS avg_total,
       MIN(total) AS lo, MAX(total) AS hi
FROM orders;
-- 6 | 405.00 | 67.500000 | 5.00 | 200.00

-- COUNT(*) counts rows; COUNT(col) skips NULLs
SELECT COUNT(*) AS all_rows, COUNT(manager_id) AS with_manager FROM employees;  -- 6 | 5

-- GROUP BY (every non-aggregated column must be grouped: ONLY_FULL_GROUP_BY)
SELECT status, COUNT(*) AS n, SUM(total) AS sum_total
FROM orders GROUP BY status ORDER BY status;
-- cancelled 1 50 | paid 3 330 | pending 1 5 | shipped 1 20

-- WHERE filters rows BEFORE grouping; HAVING filters groups AFTER
SELECT user_id, SUM(total) AS spent
FROM orders
WHERE status <> 'cancelled'
GROUP BY user_id
HAVING SUM(total) > 50
ORDER BY spent DESC;
-- user 2: 240 | user 1: 110

-- Revenue per product
SELECT p.name, SUM(i.qty * i.unit_price) AS revenue
FROM order_items i JOIN products p ON p.id = i.product_id
GROUP BY p.id, p.name ORDER BY revenue DESC;
-- Monitor 200 | Keyboard 100 | Mouse 80 | Cable 25
