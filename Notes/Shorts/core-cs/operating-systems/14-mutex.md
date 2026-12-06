# Mutex: Why Do Threads Need Locks?

- **Series:** Core CS → Operating Systems (#14)
- **Why it matters:** Understand mutual exclusion and synchronization.

## Overview
A mutex (mutual exclusion lock) ensures only one thread at a time runs a critical section, the code that touches shared data. It exists to prevent race conditions.

## How It Works
- A thread calls `lock()` before touching shared data; if the mutex is free, it takes it and continues.
- If another thread holds it, the caller blocks until it is released.
- When done, the owner calls `unlock()` and one waiting thread proceeds.
- Only the locking thread should unlock, and every path, including errors, must unlock.

## Example
```js
const { Mutex } = require('async-mutex');
const m = new Mutex();
app.post('/pay', async (req, res) => {
  await m.runExclusive(async () => { /* read, check, write */ });
  res.sendStatus(200);
});
```
Serializes an async critical section within one process. Across processes or servers an in-memory mutex doesn't help; use a database lock (`SELECT ... FOR UPDATE`) or a distributed lock (e.g. Redis-based).

## Watch Out
- Mutex vs semaphore: a mutex has an owner and guards one resource; a semaphore is an ownerless counter allowing up to N holders.
- Synchronous JS can't be preempted, but async code interleaves at each `await`.
- With `SharedArrayBuffer` and `worker_threads`, shared memory needs `Atomics`.
- Locks add contention, and wrong use leads to deadlocks.

## Remember
A mutex is a single key to a room: whoever holds it works alone; everyone else waits.

## Script Overview
- **Hook:** "Why do threads need locks?"
  - Show: Face-to-camera holding up a single key.
- **Point 1:** "A mutex lets only one thread at a time into a critical section."
  - Show: Hand-drawn sketch: one door, one thread inside, others queued.
- **Point 2:** "Others block until the owner unlocks, so always unlock on every path."
  - Show: Text overlay: lock, work, unlock, even on error.
- **Point 3:** "An in-memory mutex only works inside one process."
  - Show: Text overlay: multiple servers need a DB or distributed lock.
- **Example:** "An async-mutex wrapping a payment handler."
  - Show: The async-mutex code block in the Example section.
- **Takeaway:** "A mutex is a single key to a room: whoever holds it works alone; everyone else waits."
  - Show: Face-to-camera with the Remember line as text overlay.
