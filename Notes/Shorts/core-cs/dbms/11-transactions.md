# Transactions — How Do Databases Prevent Half-Finished Work?

- **Series:** Core CS → DBMS (#11)
- **Why it matters:** Understand consistency and transaction management.

## Overview
A transaction groups several SQL statements into one unit that either fully happens or doesn't happen at all. Without it, a crash between two related writes leaves data half-updated, such as money debited but never credited.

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
- Changes stay invisible to others until commit (under default isolation levels).
- `COMMIT` makes everything permanent together. `ROLLBACK` (or a crash before commit) discards it all.
- Without `BEGIN`, each statement is its own implicit transaction (autocommit).

## Example
`POST /transfer` debits A and credits B. With `pg`, use one client from `pool.connect()`, because two `pool.query` calls may use different connections.

```js
const c = await pool.connect();
try {
  await c.query('BEGIN');
  await c.query('UPDATE acct SET bal = bal - 50 WHERE id = 1');
  await c.query('UPDATE acct SET bal = bal + 50 WHERE id = 2');
  await c.query('COMMIT');
} catch (e) { await c.query('ROLLBACK'); throw e; } finally { c.release(); }
```

## Watch Out
- One `UPDATE` is already atomic. You need a transaction when one business operation takes several statements.
- Always `ROLLBACK` on error and release the client.

## Key Takeaways
- A transaction is all committed or all discarded.
- Use one connection for every statement in it.
- Roll back on error, release in `finally`.

## Remember
A transaction is a group of statements that commit together or vanish together.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [AlgoMaster: what is a transaction (commit vs rollback outcomes)](https://algomaster.io/learn/sql-interview/what-is-a-transaction) · credit: AlgoMaster
- [Varsity Tutors: SQL transactions lesson (BEGIN, COMMIT, ROLLBACK flow)](https://www.varsitytutors.com/practice/subjects/sql/lessons/transactions) · credit: Varsity Tutors
