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
- **Misconception:** If a call fails, retrying immediately gives the best chance of success.
- **Reality:** Every client hammering the dependency at once turns a brief slowdown into an outage.
- Use exponential backoff (1s, 2s, 4s, 8s...) with random jitter so clients don't retry in sync.
- Cap the number of attempts and the delay, and retry only transient errors.
- A circuit breaker stops hitting a failing dependency at all.

## Example
```js
async function withBackoff(fn, max = 5) {
  for (let i = 0; i < max; i++) {
    try { return await fn(); }
    catch (e) {
      if (i === max - 1) throw e;
      const delay = Math.random() * Math.min(10000, 1000 * 2 ** i); // full jitter
      await new Promise(r => setTimeout(r, delay));
    }
  }
}
```
The delay ceiling doubles each attempt (capped at 10s), jitter spreads clients out, and after max attempts the error surfaces.

## Watch Out
- Backoff without jitter still synchronises clients.
- Retrying non-transient errors only adds load.
- Retried operations must be safe to repeat.

## Remember
Retry with exponential backoff, jitter, a cap, and only for transient errors.

## Script Overview
- **Hook:** "Our retries took down a service that was only slow."
  - Show: Overlay of request graph climbing after failures.
- **Point 1:** "Instant retries multiply the load on a struggling service."
  - Show: Text overlay: '1,000 clients x 5 retries'.
- **Point 2:** "Use exponential backoff plus random jitter."
  - Show: The Diagram: the growing wait ceilings.
- **Point 3:** "Cap attempts, and retry only transient errors."
  - Show: Text overlay: 'max 5, cap 10s'.
- **Example:** "withBackoff doubling the delay with full jitter."
  - Show: The Example code block, delay line highlighted.
- **Takeaway:** "Backoff, jitter, cap, and only transient errors."
  - Show: Remember line as text overlay.
