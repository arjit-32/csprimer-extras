-- MySQL-only. Not executed here. "Know it exists": split ONE big table into parts.
CREATE DATABASE IF NOT EXISTS notes_scratch; USE notes_scratch;
DROP TABLE IF EXISTS logs;

CREATE TABLE logs (
  id         BIGINT NOT NULL AUTO_INCREMENT,
  created_at DATE   NOT NULL,
  msg        VARCHAR(100),
  PRIMARY KEY (id, created_at)          -- PK must include the partition column
) ENGINE=InnoDB
PARTITION BY RANGE (YEAR(created_at)) (
  PARTITION p2024 VALUES LESS THAN (2025),
  PARTITION p2025 VALUES LESS THAN (2026),
  PARTITION pmax  VALUES LESS THAN MAXVALUE      -- catch-all, else 2026+ inserts fail
);

INSERT INTO logs (created_at, msg) VALUES ('2024-05-01','a'), ('2025-06-01','b');

-- Partition pruning: only p2025 is read
EXPLAIN SELECT * FROM logs WHERE created_at = '2025-06-01';   -- partitions: p2025

-- The real win: drop old data instantly instead of a huge DELETE
ALTER TABLE logs DROP PARTITION p2024;
SELECT COUNT(*) FROM logs;                                    -- 1
DROP DATABASE notes_scratch;
