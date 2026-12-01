-- MySQL-only. In MySQL, DATABASE and SCHEMA are the same thing.
CREATE DATABASE IF NOT EXISTS notes_scratch
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_0900_ai_ci;      -- 8.0 default; ai = accent-insensitive, ci = case-insensitive

SHOW CREATE DATABASE notes_scratch;   -- shows the charset/collation actually applied
USE notes_scratch;

CREATE TABLE a (id INT PRIMARY KEY);

-- Cross-database reference without USE
CREATE DATABASE IF NOT EXISTS notes_other;
CREATE TABLE notes_other.b (id INT PRIMARY KEY);
SELECT COUNT(*) FROM notes_other.b;   -- 0

-- Inspect
SELECT table_schema, table_name
FROM information_schema.tables
WHERE table_schema IN ('notes_scratch', 'notes_other')
ORDER BY 1, 2;                        -- notes_other b | notes_scratch a

-- Cleanup (irreversible, drops all tables in it)
DROP DATABASE notes_other;
DROP DATABASE notes_scratch;
