-- Constraints demo (portable apart from AUTO_INCREMENT/ENGINE).
CREATE DATABASE IF NOT EXISTS notes_scratch; USE notes_scratch;
DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (
  id       INT AUTO_INCREMENT PRIMARY KEY,
  email    VARCHAR(100) NOT NULL UNIQUE,
  nickname VARCHAR(30),                             -- nullable
  balance  DECIMAL(10,2) NOT NULL DEFAULT 0,
  age      INT,
  CONSTRAINT chk_balance CHECK (balance >= 0),      -- enforced from 8.0.16
  CONSTRAINT chk_age     CHECK (age IS NULL OR age >= 18)
) ENGINE=InnoDB;

INSERT INTO accounts (email, age) VALUES ('a@x.com', 30);
SELECT id, email, balance FROM accounts;     -- 1 | a@x.com | 0.00   (DEFAULT used)

-- Each of these fails (uncomment one at a time):
-- INSERT INTO accounts (email) VALUES ('a@x.com');            -- UNIQUE:  ERROR 1062 Duplicate entry
-- INSERT INTO accounts (email) VALUES (NULL);                 -- NOT NULL: ERROR 1048
-- INSERT INTO accounts (email, age) VALUES ('b@x.com', 10);   -- CHECK:    ERROR 3819

-- Evolve the table
ALTER TABLE accounts ADD COLUMN created_at DATETIME DEFAULT CURRENT_TIMESTAMP;
ALTER TABLE accounts RENAME TO members;      -- RENAME TO works in MySQL and SQLite
SELECT COUNT(*) FROM members;                -- 1
DROP TABLE members;
