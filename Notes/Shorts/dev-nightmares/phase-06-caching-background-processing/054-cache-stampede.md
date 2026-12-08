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
- Every concurrent request sees the miss and recomputes the value.
- Coalesce so only one request recomputes while the others wait on its result.
- Alternatives: a short lock, or refreshing before expiry.

## Example
```js
const inflight = new Map();
function getCached(key, load) {
  if (inflight.has(key)) return inflight.get(key);  // share the promise
  const p = load().finally(() => inflight.delete(key));
  inflight.set(key, p);
  return p;
}
```

## Watch Out
- This coalesces per process only. Across many instances use a Redis lock or early refresh.
- The danger is database overload when the hottest key expires, causing timeouts and cascading failure.

## Key Takeaways
- A hot-key miss multiplies into many identical queries.
- Let one request rebuild and the rest wait.
- Across instances, use a lock or refresh early.

## Remember
Make only one request rebuild a hot key, and let the others wait.
