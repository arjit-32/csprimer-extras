# Race Condition: Two Threads Just Corrupted Your Data

- **Series:** Core CS → Operating Systems (#13)
- **Why it matters:** Understand concurrency bugs.

## Overview
A race condition is a bug where the result depends on the timing or interleaving of concurrent operations on shared state. It exists because read, change, write is not one atomic step, so two actors can overwrite each other's work.

## Diagram
```text
   Request 1                DB (balance)             Request 2
      |                      [ 100 ]                    |
      |---- read 100 ------->   |   <---- read 100 -----|
      |  compute 100-30 = 70    |    compute 100-30 = 70|
      |---- write 70 ------->   |                       |
      |                      [  70 ]  <---- write 70 ---|
                    expected 40, got 70: one update lost
```
*Interleaved read-modify-write loses an update.*

## How It Works
- Two threads (or requests) both read a shared value, e.g. `balance = 100`.
- Each computes a new value locally: both calculate `100 - 30`.
- Both write back `70`; one withdrawal is lost (the correct result was 40).
- The bug is non-deterministic, often only under load, so it is hard to reproduce.

## Example
```js
const { balance } = await db.get(id);   // both read 100
await db.set(id, balance - 30);         // both write 70
```
Node's JS is single-threaded, but races still happen across `await` points, multiple processes and the database. Fix by making it atomic: `UPDATE accounts SET balance = balance - 30 WHERE id = 1 AND balance >= 30`, or a transaction with row locking.

## Watch Out
- Race vs deadlock: a race gives wrong results from unsafe interleaving; a deadlock freezes. Locks fix races but can cause deadlocks.
- Races cause silent corruption: lost updates, double-spends, duplicate records.

## Remember
If two things can read-then-write the same data at once, one update can vanish.

## Script Overview
- **Hook:** "Two requests just corrupted your data, and nothing crashed."
  - Show: Face-to-camera, then the Diagram appears.
- **Point 1:** "Read, change, write is not atomic, so interleavings lose updates."
  - Show: The Diagram: trace both requests step by step.
- **Point 2:** "Even single-threaded Node races across await points."
  - Show: Code editor highlighting the await between read and write.
- **Point 3:** "Fix it with atomic database updates, transactions or locks."
  - Show: Text overlay of the UPDATE ... WHERE balance >= 30 query.
- **Example:** "Two withdrawals both read 100 and both write 70."
  - Show: The Diagram final line: expected 40, got 70.
- **Takeaway:** "If two things can read-then-write the same data at once, one update can vanish."
  - Show: Text overlay of the Remember line.
