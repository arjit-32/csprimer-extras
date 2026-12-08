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
- While a transaction runs, the database records enough to undo its changes (an undo log, or in PostgreSQL, old row versions that simply stay invisible).
- `COMMIT` marks it finished, and its changes become visible together.
- `ROLLBACK`, an error, or a crash before commit means the changes are undone or ignored.
- After a crash, recovery uses the write-ahead log (WAL) to finish committed work and discard unfinished work.
- In PostgreSQL, an error aborts the whole transaction until you roll back (or use a `SAVEPOINT`).

## Example
`POST /orders` inserts an order, then 3 items. The third violates a constraint. Without a transaction you keep an order with 2 items. With one, `ROLLBACK` removes everything.

```sql
BEGIN;
INSERT INTO orders (id, user_id) VALUES (1, 5);
INSERT INTO order_items (order_id, sku) VALUES (1, 'A'), (1, NULL); -- fails
ROLLBACK;  -- order 1 does not exist
```

## Watch Out
- Atomicity is about whether a transaction happens fully. Durability is about whether a committed one stays after a crash.
- It lets error handling be "roll back and retry" instead of manual cleanup of half-written rows.

## Remember
Atomicity means a failed transaction leaves no trace.

## Script Overview
- **Hook:** "An order is saved but its items aren't. How did that happen?"
  - Show: face-to-camera, an order row with zero items on screen
- **Point 1:** "Atomicity: every change in a transaction applies, or none do."
  - Show: the rollback diagram
- **Point 2:** "The database keeps undo information, and the WAL drives crash recovery."
  - Show: text overlay: undo log, WAL
- **Point 3:** "Don't confuse it with durability, which is about surviving a crash after commit."
  - Show: two-column text: atomicity vs durability
- **Example:** "The third item fails, and ROLLBACK removes the whole order."
  - Show: the BEGIN ... ROLLBACK code block
- **Takeaway:** "A failed transaction leaves no trace."
  - Show: text overlay of the Remember line
