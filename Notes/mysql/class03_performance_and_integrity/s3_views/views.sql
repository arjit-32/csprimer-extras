-- View demo (portable). Run class00_sample_data/schema.sql first.
USE notes_shop;

-- A saved query that behaves like a table
CREATE VIEW user_spend AS
SELECT u.id, u.name, COUNT(o.id) AS orders, COALESCE(SUM(o.total), 0) AS spent
FROM users u LEFT JOIN orders o ON o.user_id = u.id AND o.status <> 'cancelled'
GROUP BY u.id, u.name;

SELECT * FROM user_spend WHERE spent > 0 ORDER BY spent DESC;
-- 2 Ben 2 240 | 1 Asha 2 110 | 4 Dina 1 5

-- Views are live: change base data, the view follows
UPDATE orders SET total = 100 WHERE id = 6;
SELECT spent FROM user_spend WHERE id = 4;       -- 100

-- Replace a definition without dropping (MySQL; SQLite lacks OR REPLACE, so not run there)
-- CREATE OR REPLACE VIEW user_spend AS SELECT ...;

-- Hide columns: expose only what a role should see
CREATE VIEW public_users AS SELECT id, name, country FROM users;
SELECT * FROM public_users WHERE id = 1;         -- 1 Asha IN

DROP VIEW public_users;
DROP VIEW user_spend;
