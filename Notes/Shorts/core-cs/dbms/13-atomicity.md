# Atomicity — All or Nothing: The Atomicity Rule

- **Series:** Core CS → DBMS (#13)
- **Why it matters:** Understand the all-or-nothing transaction guarantee.

## Overview
Atomicity means a transaction is indivisible: every change is applied, or none are. Errors, crashes and power loss happen, and without atomicity partial changes would remain.

## Diagram
```text
BEGIN
  INSERT order 1            ok
  INSERT item A             ok
  INSERT item NULL          FAIL (constraint)
    |
    v
ROLLBACK  -->  order 1 and item A undone

Result: no order, no items. Never "order with 1 item".
```
*A failure partway through undoes every earlier statement in the transaction.*

## How It Works
- The database records enough to undo changes (an undo log, or in PostgreSQL, old row versions that stay invisible).
- `COMMIT` makes all changes visible together. `ROLLBACK`, an error, or a crash before commit undoes or ignores them.
- After a crash, recovery uses the write-ahead log (WAL) to redo committed work and discard unfinished work.
- In PostgreSQL, an error aborts the whole transaction until you roll back (or use a `SAVEPOINT`).

## Example
`POST /orders` inserts an order, then items. One item violates a constraint. Without a transaction you keep a half-built order. With one, `ROLLBACK` removes everything.

```sql
BEGIN;
INSERT INTO orders (id, user_id) VALUES (1, 5);
INSERT INTO order_items (order_id, sku) VALUES (1, 'A'), (1, NULL); -- fails
ROLLBACK;  -- order 1 does not exist
```

## Watch Out
- Atomicity is whether a transaction happens fully. Durability is whether a committed one survives a crash.
- Error handling becomes "roll back and retry", not manual cleanup of half-written rows.

## Key Takeaways
- A failed transaction leaves no trace.
- Logs let the database undo or finish work after errors and crashes.
- Handle failure by rolling back and retrying.

## Remember
Atomicity means a failed transaction leaves no trace.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [AWS: what is atomicity in a database](https://aws.amazon.com/what-is/atomicity-in-a-database/) · credit: Amazon Web Services
