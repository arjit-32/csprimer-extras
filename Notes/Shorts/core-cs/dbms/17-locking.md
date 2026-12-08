# Locking — How Do Databases Stop Two Writes Colliding?

- **Series:** Core CS → DBMS (#17)
- **Why it matters:** Understand database concurrency control.

## Overview
A lock is a marker the database places on data (a row, page or table) so conflicting operations must wait. It stops two transactions changing the same data in ways that corrupt it, such as a lost update.

## How It Works
- **Shared lock:** many readers at once; blocks writers.
- **Exclusive lock:** one writer; blocks other writers.
- A transaction needing a locked resource waits until the holder commits or rolls back.
- **Row-level** locks allow more concurrency than **table-level** locks.
- **Pessimistic** locking (`SELECT ... FOR UPDATE`) locks up front. **Optimistic** locking uses a version column and retries on conflict.

## Example
Two requests buy the last item. The row lock makes the second wait.

```sql
BEGIN;
SELECT stock FROM products WHERE id = 7 FOR UPDATE;
UPDATE products SET stock = stock - 1 WHERE id = 7;
COMMIT;
```

## Watch Out
- Isolation is the guarantee, locking is one mechanism. MVCC is another: readers use snapshots and usually don't block writers.
- Slow requests are often waiting on a lock held by a long transaction. Keep transactions short.

## Key Takeaways
- Locks make conflicting writers take turns.
- `FOR UPDATE` locks rows up front.
- Short transactions mean short waits.

## Remember
Locks make conflicting writers take turns, so keep transactions short.
