-- JOIN demo. Run class00_sample_data/schema.sql first.
USE notes_shop;

-- INNER: only users that have orders
SELECT u.name, o.id AS order_id, o.total
FROM users u JOIN orders o ON o.user_id = u.id
ORDER BY o.id;
-- 6 rows, Eli is missing

-- LEFT: keep every user; NULLs where no match
SELECT u.name, COUNT(o.id) AS orders
FROM users u LEFT JOIN orders o ON o.user_id = u.id
GROUP BY u.id, u.name ORDER BY u.id;
-- Asha 2 | Ben 2 | Chen 1 | Dina 1 | Eli 0

-- Anti-join: users with NO orders
SELECT u.name FROM users u
LEFT JOIN orders o ON o.user_id = u.id
WHERE o.id IS NULL;            -- Eli

-- Multi-table: what did each order contain?
SELECT o.id, p.name, i.qty
FROM orders o
JOIN order_items i ON i.order_id = o.id
JOIN products p    ON p.id = i.product_id
WHERE o.id = 1;                -- Keyboard 1 | Mouse 2

-- Self join: employee -> manager (LEFT keeps the top boss)
SELECT e.name AS employee, m.name AS manager
FROM employees e LEFT JOIN employees m ON m.id = e.manager_id
ORDER BY e.id;
-- Root NULL | Ann Root | Bob Root | Cy Ann | Di Bob | Ed Bob

-- FULL OUTER JOIN does not exist in MySQL: LEFT UNION RIGHT
SELECT u.name, o.id FROM users u LEFT  JOIN orders o ON o.user_id = u.id
UNION
SELECT u.name, o.id FROM users u RIGHT JOIN orders o ON o.user_id = u.id;
-- 7 rows: every user and every order, Eli paired with NULL
