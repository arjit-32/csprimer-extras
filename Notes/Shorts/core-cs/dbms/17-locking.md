# Locking — How Do Databases Stop Two Writes Colliding?

- **Series:** Core CS → DBMS (#17)
- **Why it matters:** Understand database concurrency control.

## Overview
A lock is a marker the database places on data (a row, page or table) so conflicting operations must wait. It stops two transactions changing the same data in ways that corrupt it, such as a lost update.

## How It Works
- **Shared lock:** many readers hold it at once; it blocks writers.
- **Exclusive lock:** one writer holds it; it blocks other writers (and, in lock-based schemes, readers).
- A transaction needing a locked resource waits until the holder commits or rolls back, which releases the locks.
- **Row-level** locks are fine-grained and allow more concurrency; **table-level** locks are coarse.
- **Pessimistic** locking (`SELECT ... FOR UPDATE`) locks up front. **Optimistic** locking uses a version column and retries on conflict.

## Example
```sql
BEGIN;
SELECT stock FROM products WHERE id = 7 FOR UPDATE;
UPDATE products SET stock = stock - 1 WHERE id = 7;
COMMIT;
```
Two requests buy the last item; the row lock makes the second wait.

## Watch Out
- Isolation is the guarantee; locking is one mechanism for it. MVCC is another: readers use snapshots and usually do not block writers.
- Slow requests are often just waiting on a lock held by a long transaction.
- Keep transactions short.

## Remember
Locks make conflicting writers take turns, so keep transactions short.

## Script Overview
- **Hook:** "Two requests buy the last item at the same time. Who wins?"
  - Show: Face-to-camera, then two terminal windows racing the same UPDATE.
- **Point 1:** "A lock makes conflicting operations wait their turn."
  - Show: Text overlay: Tx A holds lock, Tx B waiting.
- **Point 2:** "Shared locks allow many readers. Exclusive locks allow one writer."
  - Show: Text overlay: two labelled boxes, shared and exclusive.
- **Point 3:** "Pessimistic locks first. Optimistic uses a version column and retries."
  - Show: Text overlay: FOR UPDATE next to a version column.
- **Example:** "FOR UPDATE on the product row makes the second buyer wait."
  - Show: Code block from the Example, run in two terminals.
- **Takeaway:** "Locks make writers take turns, so keep transactions short."
  - Show: Face-to-camera with the Remember line as text overlay.
