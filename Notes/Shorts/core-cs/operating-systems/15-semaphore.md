# Semaphore: A Lock Isn't Always Enough

- **Series:** Core CS → Operating Systems (#15)
- **Why it matters:** Understand controlling access to shared resources.

## Overview
A semaphore is a synchronization primitive built around a counter. It allows up to N concurrent users of a resource and blocks the rest. It exists for resources with limited capacity, and for signaling between threads.

## How It Works
- The counter starts at N, the number of available permits.
- `wait()` (P, acquire) decrements it; if it would go below zero, the caller blocks.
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
If 200 requests hit an API that tolerates 5 concurrent calls, 5 run and the rest queue. A database connection pool is a semaphore in disguise.

## Watch Out
- Semaphore vs mutex: a mutex is one key unlocked by its owner; a counting semaphore limits how many enter and is not owned.
- Good fit for limited pools: connections, workers, API rate limits.

## Remember
A mutex is one key; a semaphore is a pile of N keys.

## Script Overview
- **Hook:** "A lock isn't always enough."
  - Show: Face-to-camera, then a text overlay: 200 requests, 5 allowed.
- **Point 1:** "A semaphore is a counter of N permits."
  - Show: Text overlay: counter = 5.
- **Point 2:** "Wait decrements and blocks at zero; signal increments and wakes a waiter."
  - Show: Hand-drawn sketch: counter going 5, 4, 3 ... 0.
- **Point 3:** "Unlike a mutex, a semaphore has no owner."
  - Show: Text overlay: mutex vs semaphore.
- **Example:** "p-limit allows 5 concurrent API calls and queues the rest."
  - Show: The p-limit code block in the Example section.
- **Takeaway:** "A mutex is one key; a semaphore is a pile of N keys."
  - Show: Face-to-camera with the Remember line as text overlay.
