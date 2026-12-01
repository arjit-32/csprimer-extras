-- Subquery demo. Run class00_sample_data/schema.sql first.
USE notes_shop;

-- Scalar: one value
SELECT name, salary FROM employees
WHERE salary > (SELECT AVG(salary) FROM employees);   -- Root 200 | Ann 120  (avg 115)

-- IN: set of values
SELECT name FROM users
WHERE id IN (SELECT user_id FROM orders WHERE status = 'paid');  -- Asha | Ben

-- EXISTS / NOT EXISTS: NULL-safe, stops at first match
SELECT name FROM users u
WHERE NOT EXISTS (SELECT 1 FROM orders o WHERE o.user_id = u.id);  -- Eli

-- NOT IN trap: one NULL in the list makes the result empty
SELECT COUNT(*) FROM employees
WHERE id NOT IN (SELECT manager_id FROM employees);   -- 0 (Root's NULL manager)
SELECT COUNT(*) FROM employees
WHERE id NOT IN (SELECT manager_id FROM employees WHERE manager_id IS NOT NULL);  -- 3 (Cy, Di, Ed)

-- Correlated: runs per outer row (each user's biggest order)
SELECT u.name,
       (SELECT MAX(o.total) FROM orders o WHERE o.user_id = u.id) AS biggest
FROM users u ORDER BY u.id;
-- Asha 90 | Ben 200 | Chen 50 | Dina 5 | Eli NULL

-- Derived table: MySQL REQUIRES the alias
SELECT t.country, t.n
FROM (SELECT country, COUNT(*) AS n FROM users GROUP BY country) AS t
WHERE t.n > 1;                                         -- IN 2 | US 2

-- MySQL-only gotcha (error 1093), not run here:
--   DELETE FROM employees WHERE salary < (SELECT AVG(salary) FROM employees);
-- Fix: wrap in a derived table:  (SELECT avg_s FROM (SELECT AVG(salary) avg_s FROM employees) x)
