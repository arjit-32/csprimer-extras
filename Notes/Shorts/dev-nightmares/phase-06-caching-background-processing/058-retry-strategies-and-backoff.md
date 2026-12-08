# A Retry Storm Took Down the Service

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#58)
- **Why it matters:** Instant, unlimited retries from many clients turn a small outage into a bigger one.

## Overview
When a service is struggling, immediate retries multiply its load and make recovery harder. This is a retry storm.

## Diagram
```text
 fail 1 --wait 0-1s--> fail 2 --wait 0-2s--> fail 3 --wait 0-4s-->
 fail 4 --wait 0-8s--> fail 5 --> give up, surface the error
 Ceiling doubles (capped at 10s); jitter picks a random point in it.
```
*Growing, randomised waits give the struggling service room to recover.*

## How It Works
- Every client hammering the dependency at once turns a slowdown into an outage.
- Use exponential backoff (1s, 2s, 4s, 8s...) with random jitter so clients don't retry in sync.
- Cap attempts and delay, and retry only transient errors.
- A circuit breaker stops calling a failing dependency altogether.

## Example
```js
for (let i = 0; i < max; i++) {
  try { return await fn(); }
  catch (e) {
    if (i === max - 1) throw e;
    const delay = Math.random() * Math.min(10000, 1000 * 2 ** i); // full jitter
    await new Promise(r => setTimeout(r, delay));
  }
}
```

## Watch Out
- Backoff without jitter still synchronises clients.
- Retried operations must be safe to repeat.

## Key Takeaways
- Instant retries amplify an outage.
- Back off exponentially, with jitter and a cap.
- Retry only transient errors.

## Remember
Retry with exponential backoff, jitter, a cap, and only for transient errors.
