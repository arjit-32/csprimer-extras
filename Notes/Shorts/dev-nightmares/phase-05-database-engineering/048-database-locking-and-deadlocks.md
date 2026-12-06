# Two Transactions Deadlocked at 2AM

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#48)
- **Why it matters:** Row locks taken in different orders create deadlocks that the database resolves by killing a transaction.

## Overview
Waiting on a lock is fine until two transactions each hold a lock the other needs. The database detects the cycle and aborts one transaction with an error.

## How It Works
- **Misconception:** If two queries conflict, one just waits for the other.
- **Reality:** With a cycle, neither can proceed; the database aborts one (Postgres code 40P01).
- Prevent by locking rows in a consistent order and keeping transactions short.
- Deadlocks can still happen, so catch the error and retry the transaction.

## Example
```sql
-- Tx1: UPDATE accounts SET ... WHERE id = 1;  then id = 2
-- Tx2: UPDATE accounts SET ... WHERE id = 2;  then id = 1
-- each waits for the other -> deadlock, one is rolled back

-- Fix: always update the lower id first
```
With a consistent lock order, no cycle can form.

## Watch Out
- Failures appear randomly under load, typically in transfers or batch updates.
- They are hard to reproduce locally.
- Retry the aborted transaction in app code.

## Remember
Lock in a consistent order, keep transactions short, and retry on deadlock errors.

## Script Overview
- **Hook:** "At 2AM, two transactions killed each other."
  - Show: Terminal showing a deadlock detected error.
- **Point 1:** "Each transaction holds a row lock the other needs."
  - Show: Example comments: Tx1 and Tx2 updating ids 1 and 2.
- **Point 2:** "The database detects the cycle and aborts one transaction."
  - Show: Overlay: 'Postgres error 40P01'.
- **Point 3:** "Lock in a consistent order and keep transactions short."
  - Show: Text overlay: 'Always lower id first'.
- **Example:** "Two transfers updating ids 1 and 2 in opposite order."
  - Show: The Example SQL comments on screen.
- **Takeaway:** "Consistent order, short transactions, retry on deadlock."
  - Show: Remember line as text overlay.
