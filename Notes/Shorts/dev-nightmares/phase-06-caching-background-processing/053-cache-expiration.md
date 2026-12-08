# The TTL Mistake Everyone Makes

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#53)
- **Why it matters:** Identical TTLs make many keys expire together, and no TTL lets the cache grow forever.

## Overview
Giving every cached item the same TTL makes keys warmed together expire together, sending a wave of misses to the database. The opposite mistake, no TTL, lets the cache fill up.

## How It Works
- **Misconception:** Give every cached item the same TTL and it will be fine.
- **Reality:** Keys warmed at the same moment with the same TTL expire at the same moment.
- Add random jitter to spread expirations over a window.
- With no TTL, stale and unused keys pile up until memory is full.
- Choose TTLs based on how stale the data is allowed to be.

## Example
```js
const base = 300;                              // 5 minutes
const jitter = Math.floor(Math.random() * 60); // 0-59s
await redis.set(key, value, { EX: base + jitter });
```
Base TTL is the freshness you want; jitter keeps keys from expiring in the same second.

## Watch Out
- Periodic database spikes exactly every TTL interval point to synchronized expiry.
- Redis running out of memory can mean nothing expires.
- Always set a TTL.

## Remember
Always set a TTL, and add jitter so keys don't expire together.

## Script Overview
- **Hook:** "Our database spiked every five minutes, exactly."
  - Show: Overlay of a load graph with regular spikes.
- **Point 1:** "Same TTL on keys warmed together means they expire together."
  - Show: Text overlay: 'All keys die at 12:05:00'.
- **Point 2:** "Add random jitter to spread out the expiry."
  - Show: Highlight Math.random in the Example code block.
- **Point 3:** "No TTL at all means memory fills up."
  - Show: Overlay: 'Redis: out of memory'.
- **Example:** "300 seconds plus up to 59 seconds of jitter."
  - Show: The three-line Example code block.
- **Takeaway:** "Always set a TTL, and add jitter."
  - Show: Remember line as text overlay.
