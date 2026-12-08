# Mutex: Why Do Threads Need Locks?

- **Series:** Core CS → Operating Systems (#14)
- **Why it matters:** Understand mutual exclusion and synchronization.

## Overview
A mutex (mutual exclusion lock) ensures only one thread at a time runs a critical section, the code that touches shared data. It exists to prevent race conditions.

## Diagram
```text
   Thread A: lock() -> [ critical section ] -> unlock()
   Thread B:    lock() ... blocked ...........-> runs next
```
*Only the holder runs the critical section; others wait.*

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
- This serializes an async critical section within one process only.
- Across processes or servers, use a database lock (`SELECT ... FOR UPDATE`) or a distributed lock.

## Watch Out
- A mutex has an owner and guards one resource; a semaphore is an ownerless counter allowing up to N holders.
- Locks add contention, and wrong use leads to deadlocks.

## Key Takeaways
- A mutex lets one thread at a time into the critical section.
- Always unlock, even on errors.
- An in-memory mutex doesn't protect across processes.

## Remember
A mutex is a single key to a room: whoever holds it works alone; everyone else waits.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Wikipedia: Critical section](https://wikipedia.com/wiki/Critical_section) · credit: Wikipedia contributors
- [Michigan Tech: Locks, basic concept (threads queued at a lock)](https://pages.mtu.edu/~shene/NSF-3/e-Book/MUTEX/locks.html) · credit: C.-K. Shene, Michigan Technological University
