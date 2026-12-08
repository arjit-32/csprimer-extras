# Why Redis Exists

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#51)
- **Why it matters:** Caching removes repeated expensive work, but it adds a second copy of the data to keep correct.

## Overview
Redis is an in-memory key-value store, so reads are very fast. Caching hot data in it cuts latency and database load for data that is read often and changes rarely.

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
- Cache-aside: check the cache, on a miss read the database, then store the result with an expiry.
- A hit returns from memory without touching the database.
- Trade-off: cached data can be stale, and you now run one more system.

## Example
```js
const cached = await redis.get(`product:${id}`);
if (cached) return JSON.parse(cached);           // hit
const row = await db.getProduct(id);              // miss
await redis.set(`product:${id}`, JSON.stringify(row), { EX: 300 });
return row;
```

## Watch Out
- Stale data is the price of speed.
- Cache data that is read often and changes rarely.

## Key Takeaways
- Cache-aside: check, miss, load, store.
- Faster reads and fewer queries.
- The cost is possible staleness.

## Remember
Cache data that is read often and changes rarely, and accept that it can be stale.
