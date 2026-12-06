# The Cache Returned Yesterday's Data

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#52)
- **Why it matters:** Cached data goes stale when the source changes and nothing tells the cache.

## Overview
The cache is a copy, and when the database changes the copy doesn't know. Without invalidation, users see stale data.

## How It Works
- **Misconception:** Once data is cached, it stays correct.
- **Reality:** Options are a short TTL (accept staleness), delete or update the key on every write, or publish invalidation events.
- Deleting on write is the common choice, but every code path that changes the data must do it.
- A concurrent read can still repopulate the cache with an old value.

## Example
```js
async function updateProduct(id, data) {
  await db.updateProduct(id, data);
  await redis.del(`product:${id}`);   // next read repopulates fresh
}
```
Update the database first, then delete the key so the next read reloads fresh data.

## Watch Out
- Every writer (admin tool, jobs, other services) must invalidate, or the cache goes stale.
- A TTL is still a good safety net.
- "It works after I clear Redis" is the classic symptom.

## Remember
Every write path must invalidate the cache, and a TTL is the backstop.

## Script Overview
- **Hook:** "Users saw yesterday's prices. Clearing Redis fixed it."
  - Show: Overlay: old price struck through, new price shown.
- **Point 1:** "The cache is a copy that doesn't know the source changed."
  - Show: Text overlay: 'DB: $20, Cache: $15'.
- **Point 2:** "Delete the key on every write, from every code path."
  - Show: Overlay listing admin tool, jobs, other services.
- **Point 3:** "Keep a TTL as a backstop."
  - Show: Text overlay: 'TTL = safety net'.
- **Example:** "Update the database, then delete the cache key."
  - Show: The updateProduct function in the Example block.
- **Takeaway:** "Every write path invalidates, and TTL is the backstop."
  - Show: Remember line as text overlay.
