# Transactions — How Do Databases Prevent Half-Finished Work?

- **Series:** Core CS → DBMS (#11)
- **Why it matters:** Understand consistency and transaction management.

## Overview
A transaction groups several SQL statements into one unit that either fully happens or doesn't happen at all. Without it, a crash or error between two related writes leaves data half-updated, such as money debited but never credited.

## Diagram
```text
          BEGIN
            |
            v
     +--------------+
     |  in progress |  (changes not visible to others)
     +------+-------+
            |
     +------+-----------+
     |                  |
 COMMIT              ROLLBACK / error / crash
     |                  |
     v                  v
+-----------+     +-------------+
| permanent |     | all undone  |
+-----------+     +-------------+
```
*A transaction ends in exactly one of two states: all committed or all discarded.*

## How It Works
- `BEGIN` starts the transaction.
- Statements run, and their changes are not visible to others until commit (under default isolation levels).
- `COMMIT` makes all changes permanent together.
- `ROLLBACK` (or a crash before commit) discards them all.
- Most databases wrap each single statement in an implicit transaction (autocommit).

## Example
`POST /transfer` debits A and credits B. With `pg`, use one client from `pool.connect()` for all statements, because two `pool.query` calls may use different connections.

```js
const c = await pool.connect();
try {
  await c.query('BEGIN');
  await c.query('UPDATE acct SET bal = bal - 50 WHERE id = 1');
  await c.query('UPDATE acct SET bal = bal + 50 WHERE id = 2');
  await c.query('COMMIT');
} catch (e) { await c.query('ROLLBACK'); throw e; }
finally { c.release(); }
```

## Watch Out
- One `UPDATE` is already atomic. You need a transaction when a business operation takes several statements.
- Calling `pool.query` twice does not put both in one transaction.
- Always `ROLLBACK` on error and release the client.

## Remember
A transaction is a group of statements that commit together or vanish together.

## Script Overview
- **Hook:** "What if the server crashes between debiting one account and crediting another?"
  - Show: face-to-camera, two account balances on screen
- **Point 1:** "A transaction makes several statements succeed or fail together."
  - Show: the state diagram
- **Point 2:** "BEGIN, then COMMIT to keep it or ROLLBACK to discard it."
  - Show: trace both branches on the diagram
- **Point 3:** "In Node, use one pooled client for the whole transaction."
  - Show: the JS code block, pool.connect() highlighted
- **Example:** "A transfer debits one account and credits another between BEGIN and COMMIT."
  - Show: the JS code block running in a terminal
- **Takeaway:** "A transaction commits together or vanishes together."
  - Show: text overlay of the Remember line
