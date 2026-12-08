# Promise.all Created a Traffic Spike

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#35)
- **Why it matters:** Mapping a big array into promises fires everything at once and can exhaust sockets, memory, rate limits and downstream services.

## Overview
`Promise.all` waits for parallel work but does not limit it. Mapping a large array into promises starts every call immediately and can flood your own dependencies.

## How It Works
- **Misconception:** Promise.all is the fast, correct way to process a list in parallel.
- **Reality:** `ids.map(fetchOne)` starts every call immediately; with 10,000 items you open 10,000 requests at once.
- The result is pool exhaustion, 429s, memory growth and a flood against the dependency.
- Limit concurrency by processing in batches or using a limiter such as `p-limit`, which queues calls and keeps a fixed number running.

## Example
```js
// 10,000 requests at once
await Promise.all(ids.map(id => fetchUser(id)));

// At most 10 in flight
import pLimit from 'p-limit';
const limit = pLimit(10);
await Promise.all(ids.map(id => limit(() => fetchUser(id))));
```
Both wait for all results, but the second throttles the work.

## Watch Out
- Rate-limit errors and database connection pool exhaustion are typical symptoms.
- It can act as a DDoS against your own downstream service.
- Thousands of open requests also cause memory spikes.

## Remember
Promise.all waits for parallel work, it does not limit it, so cap concurrency yourself.

## Script Overview
- **Hook:** "One line of Promise.all took down our own service."
  - Show: Face to camera, overlay of the one-line Promise.all.
- **Point 1:** "map starts every promise immediately, not one at a time."
  - Show: Highlight ids.map in the first Example snippet.
- **Point 2:** "Ten thousand items means ten thousand requests, exhausted pools and 429s."
  - Show: Text overlay: '10,000 at once'.
- **Point 3:** "Cap concurrency with batches or a limiter like p-limit."
  - Show: Second Example snippet with pLimit(10) highlighted.
- **Example:** "Unlimited Promise.all versus pLimit(10)."
  - Show: The two snippets from the Example block, stacked.
- **Takeaway:** "Promise.all waits, it doesn't limit. Cap concurrency yourself."
  - Show: Remember line as text overlay.
