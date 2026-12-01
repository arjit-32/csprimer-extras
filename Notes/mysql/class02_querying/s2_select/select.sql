-- SELECT demo. Run class00_sample_data/schema.sql first.
USE notes_shop;

SELECT name, age FROM users WHERE age BETWEEN 25 AND 35 ORDER BY age DESC;
-- Ben 35 | Eli 31 | Asha 28

SELECT name FROM users WHERE country IN ('IN','CN') AND is_active = TRUE;
-- Asha | Chen

SELECT name FROM users WHERE name LIKE 'A%';       -- Asha (trailing % can use an index)
SELECT DISTINCT country FROM users ORDER BY country;  -- CN | IN | US

-- NULL needs IS NULL, never = NULL
SELECT name FROM employees WHERE manager_id IS NULL;  -- Root

-- Alias + expression + CASE
SELECT name,
       CASE WHEN age >= 40 THEN 'senior'
            WHEN age >= 30 THEN 'mid'
            ELSE 'junior' END AS band
FROM users ORDER BY id;
-- Asha junior | Ben mid | Chen senior | Dina junior | Eli mid

-- Pagination: OFFSET gets slow on big pages; keyset ("seek") stays fast
SELECT id, name FROM users ORDER BY id LIMIT 2 OFFSET 2;    -- 3 Chen | 4 Dina
SELECT id, name FROM users WHERE id > 2 ORDER BY id LIMIT 2; -- same rows, 2 = last seen id
