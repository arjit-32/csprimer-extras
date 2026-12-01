-- CRUD demo. Run class00_sample_data/schema.sql first (resets data).
USE notes_shop;

-- CREATE: always name the columns; multi-row insert is one round trip
INSERT INTO users (name, email, country, age)
VALUES ('Fay', 'fay@x.com', 'IN', 29),
       ('Gus', 'gus@x.com', 'US', 51);
SELECT LAST_INSERT_ID();          -- 6 (the FIRST id of a multi-row insert)

-- READ
SELECT id, name FROM users WHERE country = 'IN' ORDER BY id;
-- 1 Asha | 4 Dina | 6 Fay

-- UPDATE: always WHERE (safe-updates mode refuses it otherwise)
UPDATE users SET age = age + 1 WHERE id = 1;
SELECT age FROM users WHERE id = 1;   -- 29

-- UPSERT (MySQL-only syntax; row alias needs 8.0.19+)
INSERT INTO users (id, name, email, country, age)
VALUES (1, 'Asha', 'asha@x.com', 'IN', 40) AS new
ON DUPLICATE KEY UPDATE age = new.age;
SELECT age FROM users WHERE id = 1;   -- 40

-- DELETE: preview with SELECT first, same WHERE
SELECT COUNT(*) FROM users WHERE age > 50;   -- 1
DELETE FROM users WHERE age > 50;

-- Soft delete: flag instead of removing (is_active is in the sample schema)
UPDATE users SET is_active = FALSE WHERE id = 5;
SELECT name FROM users WHERE is_active = TRUE ORDER BY id;
-- Asha | Ben | Chen | Fay
