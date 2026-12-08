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
*The four SQL isolation levels: moving right prevents more anomalies but costs concurrency.*

## How It Works
- **Read Uncommitted:** may see uncommitted data (dirty reads). PostgreSQL does not implement it; it behaves as Read Committed.
- **Read Committed:** each statement sees only data committed before it started. Default in PostgreSQL.
- **Repeatable Read:** a consistent snapshot for the whole transaction. Default in MySQL InnoDB. In PostgreSQL it also prevents phantoms.
- **Serializable:** results as if transactions ran one after another. May abort with a serialization error you must retry.

## Example
```sql
BEGIN ISOLATION LEVEL SERIALIZABLE;
SELECT balance FROM accounts WHERE id = 1;
UPDATE accounts SET balance = balance - 50 WHERE id = 1;
COMMIT;  -- may fail with SQLSTATE 40001: retry
```
Set the level per transaction and retry on serialization failure.

## Watch Out
- Levels are the settings; anomalies (dirty, non-repeatable, phantom reads) are what each level does or does not allow. Exact behavior varies by database.
- The default is rarely "safe for everything". Money, inventory and booking logic often need a higher level or explicit locking.
- Do not raise everything to Serializable; use it for the few operations that need it.

## Remember
Higher isolation means fewer anomalies and less concurrency, so know your database's default.

## Script Overview
- **Hook:** "Your database has a safety dial for concurrent transactions. Most people never touch it."
  - Show: Face-to-camera, then the diagram appearing.
- **Point 1:** "Four levels, from Read Uncommitted up to Serializable."
  - Show: Diagram: highlight each box left to right.
- **Point 2:** "Postgres defaults to Read Committed, MySQL to Repeatable Read."
  - Show: Diagram: circle the PG and MySQL default labels.
- **Point 3:** "Each step up costs more locking or retries."
  - Show: Diagram: the bottom arrow, concurrency vs anomalies.
- **Example:** "A Serializable transfer can fail with 40001, so you retry."
  - Show: Code block from the Example, with the 40001 comment highlighted.
- **Takeaway:** "Higher isolation means fewer anomalies and less concurrency. Know your default."
  - Show: Face-to-camera with the Remember line as text overlay.
