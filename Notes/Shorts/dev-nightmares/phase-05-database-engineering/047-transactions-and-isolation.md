# The Transaction Didn't Protect Us

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#47)
- **Why it matters:** Wrapping code in BEGIN/COMMIT gives atomicity, but not automatic protection from concurrent races.

## Overview
A transaction makes a group of statements all-or-nothing, but that is not protection from concurrent requests. Isolation depends on the level.

## Diagram
```text
 Tx1: BEGIN; read balance = 100 ........ write 50; COMMIT
 Tx2: BEGIN; read balance = 100 ........ write 50; COMMIT
 READ COMMITTED, no lock: both read 100, balance is 50 instead of 0
```
*Atomic does not mean isolated from the other transaction's read.*

## How It Works
- Postgres defaults to READ COMMITTED: each statement sees data committed by others, so a read-then-write can still lose updates.
- Fixes: lock the row with `SELECT ... FOR UPDATE`, use an atomic UPDATE, or use SERIALIZABLE and retry on failures.
- Defaults differ by database (MySQL InnoDB defaults to REPEATABLE READ).

## Example
```sql
BEGIN;
SELECT balance FROM accounts WHERE id = 1 FOR UPDATE; -- locks the row
UPDATE accounts SET balance = balance - 50 WHERE id = 1;
COMMIT;
```
- A second transaction waits at FOR UPDATE, then sees the new balance.

## Watch Out
- Overdrafts and oversells can happen even when everything ran "in a transaction".
- SERIALIZABLE needs retry logic.

## Key Takeaways
- A transaction gives atomicity, not automatic isolation.
- Lock the row or update atomically.
- Know your database's default isolation level.

## Remember
Transactions give atomicity; concurrency safety needs locks or a strict isolation level.
