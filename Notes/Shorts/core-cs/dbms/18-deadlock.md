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
- A then requests row 2 and waits for B; B requests row 1 and waits for A.
- The database detects the cycle (PostgreSQL checks after `deadlock_timeout`, 1 second by default; MySQL InnoDB detects it right away).
- It aborts one transaction (the victim), releasing its locks so the other finishes. PostgreSQL: SQLSTATE `40P01`. MySQL: error 1213.

## Example
```sql
-- Tx A: UPDATE accounts ... WHERE id = 1;  then id = 2
-- Tx B: UPDATE accounts ... WHERE id = 2;  then id = 1  -- deadlock
```
Fix: update rows in a consistent order (lowest id first), and catch error 40P01 and retry the transaction.

## Watch Out
- Same concept as OS deadlock, but databases detect and resolve it by killing a transaction.
- A long lock wait without a cycle is just blocking, not a deadlock.
- They appear in production under load, and the fix is in your code: retry and lock in a consistent order.

## Remember
Deadlock is a lock cycle: the database kills one transaction, and you retry and lock in a consistent order.

## Script Overview
- **Hook:** "Two transactions, each waiting for the other, forever. Almost."
  - Show: Face-to-camera, then the diagram appearing.
- **Point 1:** "Each holds a lock the other needs, forming a cycle."
  - Show: Diagram: trace the two waiting arrows.
- **Point 2:** "The database spots the cycle and aborts one victim."
  - Show: Diagram: highlight the bottom line, then show error 40P01 text.
- **Point 3:** "It is not a bug. Lock in a consistent order and retry."
  - Show: Text overlay: 'lowest id first' plus 'catch 40P01, retry'.
- **Example:** "Transfers 1 to 2 and 2 to 1 update rows in opposite order."
  - Show: Code block from the Example, with both orders highlighted.
- **Takeaway:** "Deadlock is a lock cycle. Retry, and lock in a consistent order."
  - Show: Face-to-camera with the Remember line as text overlay.
