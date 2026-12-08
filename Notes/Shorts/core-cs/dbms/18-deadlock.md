# Deadlock — When Two Database Transactions Wait Forever

- **Series:** Core CS → DBMS (#18)
- **Why it matters:** Understand database-specific deadlocks.

## Overview
A database deadlock happens when two or more transactions each hold a lock the other needs, so none can proceed. It is a natural side effect of locking, not a database bug.

## Diagram
```text
   Tx A                              Tx B
+---------+                       +---------+
| holds   |                       | holds   |
| row 1   |                       | row 2   |
+----+----+                       +----+----+
     |   wants row 2                   |
     +-------------------------------->|   (A waits for B)
     |<--------------------------------+   (B waits for A)
         wants row 1

  cycle detected --> DB aborts one victim --> the other proceeds
```
*Each transaction holds a lock the other needs: a cycle, so the database kills one.*

## How It Works
- Tx A locks row 1; Tx B locks row 2.
- A requests row 2 and B requests row 1. Each waits for the other.
- The database detects the cycle (PostgreSQL checks after `deadlock_timeout`, 1 second by default; InnoDB detects it right away).
- It aborts one victim so the other finishes. PostgreSQL: SQLSTATE `40P01`. MySQL: error 1213.

## Example
```sql
-- Tx A: UPDATE accounts ... WHERE id = 1;  then id = 2
-- Tx B: UPDATE accounts ... WHERE id = 2;  then id = 1  -- deadlock
```
Fix: update rows in a consistent order (lowest id first), and catch the deadlock error and retry.

## Watch Out
- A long lock wait without a cycle is just blocking, not a deadlock.
- They show up under load. The fix is in your code: consistent lock order, plus retry.

## Key Takeaways
- A deadlock is a lock cycle between transactions.
- The database kills one victim.
- Lock in a consistent order and retry.

## Remember
Deadlock is a lock cycle: the database kills one transaction, and you retry and lock in a consistent order.
