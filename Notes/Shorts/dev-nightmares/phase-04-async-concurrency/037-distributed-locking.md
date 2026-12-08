# The Lock Didn't Actually Lock

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#37)
- **Why it matters:** An in-process lock only protects one process. Multiple instances need a shared lock, and even that has failure modes.

## Overview
An in-memory lock exists only inside one Node process. With several instances or containers, each has its own lock, so nothing is actually excluded.

## Diagram
```text
 In-memory lock (one copy per process):
   Instance A [own lock] --> runs job
   Instance B [own lock] --> runs job      (nothing is excluded)

 Shared lock in Redis:
   Instance A --SET lock NX PX 10000--> Redis: OK  --> runs job
   Instance B --SET lock NX PX 10000--> Redis: nil --> skips
```
*Only a lock in shared storage can exclude other instances.*

## How It Works
- A distributed lock needs shared storage, for example Redis `SET key value NX PX ttl`.
- NX sets only if absent, PX expires the lock so a crashed holder can't lock forever, and a unique value lets release verify ownership.
- If the holder pauses past the TTL, two holders can overlap, so critical work also needs fencing tokens or database constraints.

## Example
```js
const ok = await redis.set('lock:report', myId, { NX: true, PX: 10000 });
if (!ok) return;                 // someone else holds it
try { await generateReport(); }
finally { /* release only if value === myId (Lua script) */ }
```
- If `generateReport` outlives 10s, the lock expires and another instance can enter.

## Watch Out
- Release atomically and only if you still own the lock, for example with a Lua script. A plain `DEL` can remove someone else's lock.
- Redis locks are best-effort mutual exclusion, not a guarantee.

## Key Takeaways
- A local lock only locks one process.
- Shared locks need a shared store, an expiry and an ownership check.
- Back critical work with constraints, not just a lock.

## Remember
A local lock locks one process; shared locks need a shared store, an expiry and ownership checks.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Redis docs: Distributed Locks with Redis](https://redis.io/docs/latest/develop/clients/patterns/distributed-locks/) · credit: Redis
