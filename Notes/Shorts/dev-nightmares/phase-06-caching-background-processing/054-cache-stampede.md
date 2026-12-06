# 10,000 Requests Missed the Cache

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#54)
- **Why it matters:** When a hot key expires, every concurrent request goes to the database at once.

## Overview
For a popular key, thousands of requests can arrive while it is missing. Each sees a miss and recomputes, sending identical queries to the database. This is a stampede, or thundering herd.

## Diagram
```text
 Hot key expires:
   10,000 requests --> all miss --> 10,000 identical DB queries
 With coalescing:
   10,000 requests --> 1 rebuild --> the rest share its promise
```
*Only one request rebuilds the key; everyone else waits on the same result.*

## How It Works
- **Misconception:** A cache miss just costs one database query.
- **Reality:** Every concurrent request sees the miss and recomputes the value.
- Coalesce so only one request recomputes while the others wait on its result.
- Alternatives: a short lock, or refreshing before expiry.

## Example
```js
const inflight = new Map();
function getCached(key, load) {
  if (inflight.has(key)) return inflight.get(key);   // share the promise
  const p = load().finally(() => inflight.delete(key));
  inflight.set(key, p);
  return p;
}
```
The first request starts the load; others share its promise, so one query serves all.

## Watch Out
- This coalesces per process only; across many instances use a Redis lock or early refresh.
- The danger is database overload at the moment the hottest key expires, causing timeouts and cascading failure.

## Remember
Make only one request rebuild a hot key, and let the others wait.

## Script Overview
- **Hook:** "The hot key expired, and ten thousand requests hit the database."
  - Show: Overlay of a DB load graph spiking.
- **Point 1:** "Every concurrent request sees the miss and recomputes."
  - Show: Diagram: the first block, ten thousand queries.
- **Point 2:** "Let one request rebuild while the rest share its result."
  - Show: Diagram: the coalescing block.
- **Point 3:** "Across instances, use a Redis lock or early refresh."
  - Show: Text overlay: 'Per process only'.
- **Example:** "An in-flight map that shares one promise per key."
  - Show: The getCached function in the Example block.
- **Takeaway:** "One rebuild, and everyone else waits."
  - Show: Remember line as text overlay.
