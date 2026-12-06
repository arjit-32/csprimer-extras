# Why Redis Exists

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#51)
- **Why it matters:** Caching removes repeated expensive work, but it adds a second copy of the data to keep correct.

## Overview
Databases do disk-backed, general-purpose work. Redis is an in-memory key-value store, so reads are very fast, which cuts latency and database load for data that is read often and changes rarely.

## Diagram
```text
 Request --> Redis cache --hit--> return
                |
               miss
                v
            Database --> store in cache (EX 300) --> return
```
*Cache-aside: hits skip the database, misses fill the cache.*

## How It Works
- **Misconception:** The database is fast enough, so I don't need a cache.
- **Reality:** The usual pattern is cache-aside: check the cache, on a miss read the database, then store the result with an expiry.
- A hit returns immediately without touching the database; later requests are served from memory.
- Trade-off: cached data can be stale.

## Example
```js
async function getProduct(id) {
  const cached = await redis.get(`product:${id}`);
  if (cached) return JSON.parse(cached);          // hit
  const row = await db.getProduct(id);             // miss
  await redis.set(`product:${id}`, JSON.stringify(row), { EX: 300 });
  return row;
}
```
On a miss the row is loaded from the database and stored with a 300 second expiry.

## Watch Out
- Benefits are lower response times, fewer queries and absorbing traffic spikes.
- The price is stale data and extra moving parts.
- Cache data that is read often and changes rarely.

## Remember
Cache data that is read often and changes rarely, and accept that it can be stale.

## Script Overview
- **Hook:** "The database was fine, until traffic doubled."
  - Show: Face to camera, overlay of a rising load graph.
- **Point 1:** "Redis is an in-memory key-value store, so reads are very fast."
  - Show: Text overlay: 'Memory vs disk'.
- **Point 2:** "Cache-aside: check the cache, on a miss load and store with expiry."
  - Show: The Diagram: hit and miss paths.
- **Point 3:** "The trade-off is that cached data can be stale."
  - Show: Overlay: 'Fast but maybe old'.
- **Example:** "getProduct with a 300 second expiry."
  - Show: The Example code block, EX: 300 highlighted.
- **Takeaway:** "Cache data that is read often and changes rarely, and accept staleness."
  - Show: Remember line as text overlay.
