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
- Node's JS is single-threaded, but races still happen across `await` points, multiple processes and the database.
- Fix: make it atomic with `UPDATE accounts SET balance = balance - 30 WHERE id = 1 AND balance >= 30`, or a transaction with row locking.

## Watch Out
- A race gives wrong results; a deadlock freezes. Locks fix races but can cause deadlocks.
- Races corrupt silently: lost updates, double-spends, duplicate records.

## Key Takeaways
- Read-modify-write is not atomic.
- Interleaving makes one update vanish, often only under load.
- Fix it by making the whole step atomic.

## Remember
If two things can read-then-write the same data at once, one update can vanish.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Race Conditions and Data Races: race condition diagram section](https://alivedise.github.io/backend-engineering-essentials/concurrency/race-conditions-and-data-races) · credit: Backend Engineering Essentials (alivedise)
- [Race conditions: READ/MODIFY/WRITE timeline](https://sungchullee.github.io/python_book_writing/ch15/concepts/race_conditions/) · credit: Sung Chul Lee
