# Two Transactions Deadlocked at 2AM

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#48)
- **Why it matters:** Row locks taken in different orders create deadlocks that the database resolves by killing a transaction.

## Overview
Waiting on a lock is fine until two transactions each hold a lock the other needs. The database detects the cycle and aborts one transaction with an error.

## Diagram
```text
 Tx1: lock row 1 --> wants row 2 --+
                                   +--> cycle: DB aborts one
 Tx2: lock row 2 --> wants row 1 --+
```
*Opposite lock order makes a circular wait.*

## How It Works
- With a cycle, neither transaction can proceed, so the database aborts one (Postgres error 40P01).
- Prevent it by locking rows in a consistent order and keeping transactions short.
- Deadlocks can still happen, so catch the error and retry the transaction.

## Example
```sql
-- Tx1: UPDATE accounts ... WHERE id = 1;  then id = 2
-- Tx2: UPDATE accounts ... WHERE id = 2;  then id = 1
-- each waits for the other -> one is rolled back

-- Fix: always update the lower id first
```

## Watch Out
- Failures appear randomly under load, often in transfers or batch updates, and are hard to reproduce locally.
- The aborted transaction is rolled back, so the app must retry it.

## Key Takeaways
- Opposite lock order creates deadlocks.
- Lock consistently and keep transactions short.
- Retry the transaction the database aborts.

## Remember
Lock in a consistent order, keep transactions short, and retry on deadlock.
