# The TTL Mistake Everyone Makes

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#53)
- **Why it matters:** Identical TTLs make many keys expire together, and no TTL lets the cache grow forever.

## Overview
Giving every cached item the same TTL makes keys warmed together expire together, sending a wave of misses to the database. The opposite mistake, no TTL, lets the cache fill up.

## Diagram
```text
 Same TTL:    |||||||||||  all keys expire at t=300 -> DB spike
 With jitter: | | || |  ||  expiries spread over 300-360s -> smooth
```
*Jitter spreads expirations so misses arrive gradually.*

## How It Works
- Keys warmed at the same moment with the same TTL expire at the same moment.
- Add random jitter to spread expirations over a window.
- With no TTL, stale and unused keys pile up until memory is full.
- Choose TTLs by how stale the data is allowed to be.

## Example
```js
const base = 300;                              // 5 minutes
const jitter = Math.floor(Math.random() * 60); // 0-59s
await redis.set(key, value, { EX: base + jitter });
```

## Watch Out
- Database spikes exactly every TTL interval point to synchronized expiry.
- Redis running out of memory can mean nothing expires.

## Key Takeaways
- Same TTL means same expiry moment.
- Add jitter to spread misses out.
- Always set a TTL.

## Remember
Always set a TTL, and add jitter so keys don't expire together.
