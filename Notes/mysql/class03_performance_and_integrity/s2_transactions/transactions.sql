-- MySQL (InnoDB). Not executed here. Money transfer: both updates or neither.
CREATE DATABASE IF NOT EXISTS notes_scratch; USE notes_scratch;
DROP TABLE IF EXISTS acct;
CREATE TABLE acct (id INT PRIMARY KEY, owner VARCHAR(20), balance DECIMAL(10,2)) ENGINE=InnoDB;
INSERT INTO acct VALUES (1,'Asha',100), (2,'Ben',50);

-- Commit: both changes become visible together
START TRANSACTION;
UPDATE acct SET balance = balance - 30 WHERE id = 1;
UPDATE acct SET balance = balance + 30 WHERE id = 2;
COMMIT;
SELECT owner, balance FROM acct ORDER BY id;     -- Asha 70.00 | Ben 80.00

-- Rollback: undo everything since START TRANSACTION
START TRANSACTION;
UPDATE acct SET balance = 0 WHERE id = 1;
ROLLBACK;
SELECT balance FROM acct WHERE id = 1;           -- 70.00

-- Savepoint: undo only part
START TRANSACTION;
UPDATE acct SET balance = balance - 10 WHERE id = 1;
SAVEPOINT s1;
UPDATE acct SET balance = balance - 10 WHERE id = 1;
ROLLBACK TO SAVEPOINT s1;
COMMIT;
SELECT balance FROM acct WHERE id = 1;           -- 60.00

-- Row lock: read-then-write safely (lock lasts until COMMIT, so it needs a transaction)
START TRANSACTION;
SELECT balance FROM acct WHERE id = 1 FOR UPDATE;   -- other sessions block on this row
UPDATE acct SET balance = balance - 5 WHERE id = 1;
COMMIT;

-- Isolation level (affects the NEXT transaction only, unless SESSION is used)
SET SESSION TRANSACTION ISOLATION LEVEL READ COMMITTED;
SELECT @@transaction_isolation;                  -- READ-COMMITTED

-- Two-session experiment (default REPEATABLE READ):
--   A: START TRANSACTION; SELECT balance FROM acct WHERE id=1;   -- 55.00
--   B: UPDATE acct SET balance = 0 WHERE id=1;  COMMIT;
--   A: SELECT balance FROM acct WHERE id=1;                      -- still 55.00 (snapshot)
--   A: COMMIT; SELECT ...                                        -- now 0.00
DROP DATABASE notes_scratch;
