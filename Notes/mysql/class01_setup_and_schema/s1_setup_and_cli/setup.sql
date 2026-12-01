-- MySQL-only. Run:  mysql -u root -p < setup.sql   (or paste into the mysql> prompt)
-- Server facts
SELECT VERSION();                     -- e.g. 8.4.x
SELECT CURRENT_USER(), DATABASE();    -- root@localhost | NULL (no USE yet)
SHOW DATABASES;                       -- information_schema, mysql, performance_schema, sys, ...

-- Settings worth knowing
SHOW VARIABLES LIKE 'autocommit';     -- ON: each statement commits by itself
SELECT @@sql_mode;                    -- includes ONLY_FULL_GROUP_BY, STRICT_TRANS_TABLES
SELECT @@transaction_isolation;       -- REPEATABLE-READ
SHOW VARIABLES LIKE 'character_set_server';   -- utf8mb4 (8.0 default)

-- A first throwaway database
CREATE DATABASE IF NOT EXISTS notes_scratch;
USE notes_scratch;
CREATE TABLE hello (id INT AUTO_INCREMENT PRIMARY KEY, msg VARCHAR(20));
INSERT INTO hello (msg) VALUES ('hi');
SELECT * FROM hello;                  -- 1 | hi
SHOW TABLES;                          -- hello
DESCRIBE hello;                       -- columns, types, keys
DROP DATABASE notes_scratch;

-- mysql client shortcuts (not SQL): \s status, \q quit, \G vertical output:
--   SELECT * FROM hello\G
