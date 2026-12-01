# Data Types

## 1. Pick the right one
| Need | Type | Note |
|---|---|---|
| ids, counts | `INT` / `BIGINT` (`UNSIGNED`) | `BIGINT` for big tables |
| money | `DECIMAL(10,2)` | exact; never `FLOAT`/`DOUBLE` |
| measurements | `DOUBLE` | approximate |
| short text | `VARCHAR(n)` | length-limited, indexable |
| long text | `TEXT` | hard to index fully |
| flag | `BOOLEAN` | alias of `TINYINT(1)` |
| fixed set | `ENUM('a','b')` | changing values needs `ALTER` |
| date / time | `DATE`, `DATETIME`, `TIMESTAMP` | see below |
| semi-structured | `JSON` | `col->>'$.key'` |
| UUID | `BINARY(16)` | `UUID_TO_BIN()` / `BIN_TO_UUID()` |

## 2. DATETIME vs TIMESTAMP
- `DATETIME`: stores what you give it, range to year 9999.
- `TIMESTAMP`: stored as UTC, converted to the session time zone, **ends in 2038**.

## 3. Strict mode
- Bad values (too long, out of range) raise an error instead of being silently cut.

## Gotchas
- `0.1e0 + 0.2e0` (DOUBLE) is `0.30000000000000004`; `DECIMAL` stays exact.
- `VARCHAR(255)` is not "free": pick a real limit.
- `INT(11)` display width is meaningless (deprecated); the range is fixed.
