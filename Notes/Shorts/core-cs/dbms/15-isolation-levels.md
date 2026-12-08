# Isolation Levels — How Much Should Transactions See?

- **Series:** Core CS → DBMS (#15)
- **Why it matters:** Understand database isolation guarantees.

## Overview
The SQL standard defines four isolation levels, each a trade-off between correctness and concurrency. Stronger levels prevent more anomalies but reduce throughput.

## Diagram
```text
 weaker                                                      stronger
+------------+   +-----------+   +------------+   +--------------+
| Read       |-->| Read      |-->| Repeatable |-->| Serializable |
| Uncommitted|   | Committed |   | Read       |   |              |
+------------+   +-----------+   +------------+   +--------------+
 dirty reads      PG default      MySQL default    one-at-a-time
                                                   results, retries
 more concurrency  <------------------------>  fewer anomalies
```
*Moving right prevents more anomalies but costs concurrency.*

## How It Works
- **Read Uncommitted:** may see uncommitted data. PostgreSQL treats it as Read Committed.
- **Read Committed:** each statement sees only data committed before it started. PostgreSQL default.
- **Repeatable Read:** one consistent snapshot per transaction. MySQL InnoDB default. In PostgreSQL it also prevents phantoms.
- **Serializable:** results as if transactions ran one after another. May abort with a serialization error you must retry.

## Example
```sql
BEGIN ISOLATION LEVEL SERIALIZABLE;
SELECT balance FROM accounts WHERE id = 1;
UPDATE accounts SET balance = balance - 50 WHERE id = 1;
COMMIT;  -- may fail with SQLSTATE 40001: retry
```

## Watch Out
- Exact behavior varies by database. The levels are settings, and anomalies are what each level allows.
- Defaults are rarely safe for everything. Use Serializable (or explicit locking) for the few operations that need it, not everywhere.

## Key Takeaways
- Higher isolation means fewer anomalies and less concurrency.
- Know your database's default level.
- Retry on serialization failure.

## Remember
Higher isolation means fewer anomalies and less concurrency, so know your database's default.
