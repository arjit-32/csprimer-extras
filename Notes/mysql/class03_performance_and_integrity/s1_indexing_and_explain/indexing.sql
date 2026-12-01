-- MySQL-only (EXPLAIN output differs per server; not executed here).
-- Run class00_sample_data/schema.sql first.  The sample tables are tiny, so the
-- optimizer may choose a scan anyway; the point is reading the columns.
USE notes_shop;

-- 1. Which indexes exist? (PRIMARY, email UNIQUE, and the FK index on orders.user_id)
SHOW INDEX FROM orders;

-- 2. Lookup by indexed column
EXPLAIN SELECT * FROM users WHERE email = 'ben@x.com';
-- type=const, key=email, rows=1          <- UNIQUE index

-- 3. Unindexed column: full scan
EXPLAIN SELECT * FROM users WHERE country = 'IN';
-- type=ALL, key=NULL, rows=all           <- scans every row

-- 4. Add an index, ask again
CREATE INDEX idx_users_country ON users (country);
EXPLAIN SELECT * FROM users WHERE country = 'IN';
-- type=ref, key=idx_users_country

-- 5. Composite index: leftmost-prefix rule
CREATE INDEX idx_orders_user_status ON orders (user_id, status);
EXPLAIN SELECT * FROM orders WHERE user_id = 1 AND status = 'paid';  -- uses it
EXPLAIN SELECT * FROM orders WHERE status = 'paid';                  -- cannot use it (skips user_id)

-- 6. Things that defeat an index
EXPLAIN SELECT * FROM users WHERE LOWER(email) = 'ben@x.com';  -- function on column: scan
EXPLAIN SELECT * FROM users WHERE name LIKE '%en';              -- leading wildcard: scan

-- 7. Real timings, not estimates (8.0.18+)
EXPLAIN ANALYZE SELECT * FROM orders WHERE user_id = 1;
-- shows actual time=... rows=... loops=...

DROP INDEX idx_users_country ON users;
DROP INDEX idx_orders_user_status ON orders;
