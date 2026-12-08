# The Cache Returned Yesterday's Data

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#52)
- **Why it matters:** Cached data goes stale when the source changes and nothing tells the cache.

## Overview
The cache is a copy, and when the database changes the copy doesn't know. Without invalidation, users see stale data.

## Diagram
```text
 write --> DB updated --> cache still holds OLD value --> stale reads
 write --> DB updated --> DEL key --> next read reloads fresh
```
*Invalidate on write, or the cache keeps serving the old copy.*

## How It Works
- Options: a short TTL (accept staleness), delete or update the key on every write, or publish invalidation events.
- Deleting on write is the common choice, but every code path that changes the data must do it.
- A concurrent read can still repopulate the cache with an old value.

## Example
```js
async function updateProduct(id, data) {
  await db.updateProduct(id, data);
  await redis.del(`product:${id}`);   // next read repopulates fresh
}
```
- Update the database first, then delete the key.

## Watch Out
- Every writer (admin tool, jobs, other services) must invalidate.
- Keep a TTL as a safety net. "It works after I clear Redis" is the classic symptom.

## Key Takeaways
- A cache does not know when the source changes.
- Invalidate on every write path.
- A TTL is the backstop.

## Remember
Every write path must invalidate the cache, and a TTL is the backstop.
