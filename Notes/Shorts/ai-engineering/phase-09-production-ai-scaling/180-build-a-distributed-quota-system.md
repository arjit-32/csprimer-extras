# Build a Distributed Quota System

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#180)
- **Why it matters:** With several app instances, per-process counters are wrong; limits need shared state.

## Overview
Each replica has its own memory, so a user limited to 100 requests per minute could get 100 on every replica. A distributed limiter keeps one shared count so the limit holds regardless of which instance serves the request.

## Diagram
```text
 User A --> Replica 1 --+
 User A --> Replica 2 --+--> +------------------------+
 User A --> Replica 3 --+    | Redis                  |
                             | key rl:A:<minute>      |
                             | INCR (atomic), EXPIRE  |
                             +------------------------+
                                 count <= 100 ? allow
                                 else          reject
```
*All replicas increment one shared counter, so the limit holds globally.*

## How It Works
- Store counters in a shared fast store such as Redis, keyed by user or tenant and time window.
- Use atomic operations (increment, or a small server-side script) so concurrent requests cannot both read the old value and exceed the limit.
- Set an expiry on the key so windows reset automatically.
- For token quotas, reserve estimated tokens before the call and reconcile with actual usage after, since output length is unknown beforehand.
- Decide failure behaviour if the store is down: fail open (allow) or fail closed (deny), based on risk.

## Example
```python
key = f"rl:{user}:{int(time.time()//60)}"
n = r.incr(key)
if n == 1:
    r.expire(key, 60)
allowed = n <= 100
```
Fixed-window counter with redis-py. `incr` is atomic, so two instances cannot get the same number, and the key expires so the next minute starts fresh. Fixed windows allow bursts at the boundary; sliding windows or token buckets are smoother.

## Watch Out
- The limiter is on the hot path of every request: keep it fast and local to the region.
- Read-then-write in application code is a race; rely on atomic operations.
- Have a failure plan for the limiter store.
- Also enforce a global cap to stay under the provider's own limit.

## Remember
Keep one shared, atomic counter, because per-replica counters let users exceed the limit.

## Script Overview
- **Hook:** "Your 100-per-minute limit just became 100 per replica."
  - Show: face-to-camera with a text overlay: 3 replicas x 100 = 300
- **Point 1:** "Local counters fail because each replica has its own memory."
  - Show: the diagram with the Redis box covered, showing three separate counters
- **Point 2:** "Use a shared store like Redis, with atomic increments and key expiry."
  - Show: the diagram fully revealed
- **Point 3:** "Reserve then reconcile token usage, and decide fail open or fail closed."
  - Show: text overlay: reserve, call, reconcile; open or closed
- **Example:** "An incr on a per-user, per-minute key, expiring after sixty seconds."
  - Show: the redis-py code block
- **Takeaway:** "One shared atomic counter, not one per replica."
  - Show: face-to-camera with the Remember line as text overlay
