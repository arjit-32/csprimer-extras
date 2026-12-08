# Semaphore: A Lock Isn't Always Enough

- **Series:** Core CS → Operating Systems (#15)
- **Why it matters:** Understand controlling access to shared resources.

## Overview
A semaphore is a synchronization primitive built around a counter. It allows up to N concurrent users of a resource and blocks the rest. It exists for resources with limited capacity, and for signaling between threads.

## Diagram
```text
   permits = 3
   wait() -> 2   wait() -> 1   wait() -> 0   wait() -> BLOCKS
   signal() -> 1 (wakes a waiter)
```
*Each wait takes a permit; each signal returns one.*

## How It Works
- The counter starts at N, the number of available permits.
- `wait()` (P, acquire) decrements it; if none are left, the caller blocks.
- `signal()` (V, release) increments it and wakes a waiter.
- A binary semaphore (N = 1) acts like a lock but has no owner, so any thread can release it, which allows signaling.

## Example
```js
const pLimit = require('p-limit');
const limit = pLimit(5);
app.get('/report', async (req, res) => {
  res.json(await limit(() => callSlowApi()));
});
```
- If 200 requests hit an API that tolerates 5 concurrent calls, 5 run and the rest queue.
- A database connection pool is a semaphore in disguise.

## Watch Out
- A mutex is one key unlocked by its owner; a counting semaphore limits how many enter and isn't owned.
- Good fit for limited pools: connections, workers, API rate limits.

## Key Takeaways
- A semaphore is a counter of permits.
- It caps concurrency at N instead of exactly one.
- Pools and rate limits are semaphores in practice.

## Remember
A mutex is one key; a semaphore is a pile of N keys.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Wikipedia: Semaphore (programming)](https://en.wikipedia.org/wiki/Semaphore_(programming)) · credit: Wikipedia contributors
- [Baeldung: binary vs counting semaphores](https://www.baeldung.com/cs/binary-counting-semaphores) · credit: Baeldung
