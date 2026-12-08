# Build a Distributed Quota System

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#180)
- **Why it matters:** With several app instances, per-process counters are wrong; limits need shared state.

## Overview
Each replica has its own memory, so a user limited to 100 requests per minute could get 100 on every replica. A distributed limiter keeps one shared count so the limit holds whichever instance serves the request.

## Diagram
```text
 User A --> Replica 1 --+
 User A --> Replica 2 --+--> Redis  key rl:A:<minute>
 User A --> Replica 3 --+          INCR (atomic) + expiry
                                   count <= 100 ? allow : reject
```
*All replicas increment one shared counter.*

## How It Works
- Keep counters in a shared fast store such as Redis, keyed by user or tenant and time window.
- Use atomic operations so two requests cannot both read the old value and exceed the limit.
- Expire keys so windows reset themselves.
- For token quotas, reserve estimated tokens before the call and reconcile with actual usage after.

## Example
```python
key = f"rl:{user}:{int(time.time()//60)}"
pipe = r.pipeline()          # INCR + EXPIRE sent together
pipe.incr(key)
pipe.expire(key, 60, nx=True)
n, _ = pipe.execute()
allowed = n <= 100
```
- Sending both in one transaction avoids a key that never expires if the process dies between them. `nx` needs Redis 7.

## Watch Out
- Fixed windows allow bursts at the boundary. Sliding windows or token buckets are smoother.
- Decide what happens if Redis is down: fail open or fail closed, based on risk.

## Key Takeaways
- Shared atomic counters make limits hold across replicas.
- Always expire keys, and keep the limiter fast.
- Plan for limiter failure.

## Remember
One shared atomic counter, or users exceed the limit.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Redis tutorial: building rate limiters (fixed window, sliding window, token bucket)](https://redis.io/tutorials/howtos/ratelimiting/) · credit: Redis
