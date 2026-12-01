-- MySQL-only (ENUM, JSON, UUID_TO_BIN, ON UPDATE). Not executed here.
CREATE DATABASE IF NOT EXISTS notes_scratch; USE notes_scratch;
DROP TABLE IF EXISTS typed;

CREATE TABLE typed (
  id         BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
  qty        INT NOT NULL,                  -- whole numbers (-2.1B..2.1B)
  price      DECIMAL(10,2) NOT NULL,        -- money: exact
  ratio      DOUBLE,                        -- approximate
  name       VARCHAR(50) NOT NULL,          -- short text, length-limited
  bio        TEXT,                          -- long text
  is_active  BOOLEAN NOT NULL DEFAULT TRUE, -- alias for TINYINT(1)
  status     ENUM('new','paid','shipped') NOT NULL DEFAULT 'new',
  born       DATE,
  created_at DATETIME  NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  meta       JSON,
  uid        BINARY(16)                     -- compact UUID
);

INSERT INTO typed (qty, price, ratio, name, meta, uid)
VALUES (2, 19.99, 0.1, 'demo', '{"tags": ["a","b"], "vip": true}', UUID_TO_BIN(UUID()));

-- Exact vs approximate
SELECT 0.1 + 0.2;                 -- 0.3                  (DECIMAL literals)
SELECT 0.1e0 + 0.2e0;             -- 0.30000000000000004  (DOUBLE)

-- JSON
SELECT meta->>'$.tags[0]' AS first_tag, meta->'$.vip' AS vip FROM typed;  -- a | true

-- UUID round trip
SELECT BIN_TO_UUID(uid) IS NOT NULL AS ok FROM typed;   -- 1

-- Strict mode rejects out-of-range / bad values instead of truncating:
-- INSERT INTO typed (qty, price, name) VALUES (1, 99999999999, 'x');  -- ERROR 1264
DROP DATABASE notes_scratch;
