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
- **Misconception:** A lock in my code protects the resource from concurrent access.
- **Reality:** A variable or mutex is local to one process; a distributed lock needs shared storage, for example Redis `SET key value NX PX ttl`.
- NX sets only if the key is absent, PX expires the lock so a crashed holder can't lock forever, and the unique value lets release verify ownership.
- If the holder pauses past the TTL, two holders can overlap, so critical work should also use fencing tokens or database constraints.

## Example
```js
// acquire: only sets if absent, auto-expires in 10s
const ok = await redis.set('lock:report', myId, { NX: true, PX: 10000 });
if (!ok) return;            // someone else holds it
try { await generateReport(); }
finally { /* release only if value === myId (use a Lua script) */ }
```
If generateReport outlives 10s, the lock expires and another instance can enter.

## Watch Out
- Release only if you still own the lock, atomically (for example with a Lua script).
- Locks give mutual exclusion on a best-effort basis, not a guarantee.
- Symptoms are duplicate cron runs across instances, double-processing and corrupted shared state.

## Remember
A local lock locks one process; shared locks need a shared store, an expiry and ownership checks.

## Script Overview
- **Hook:** "We added a lock, and the job still ran twice."
  - Show: Face to camera, overlay: 'Lock acquired x2'.
- **Point 1:** "An in-memory lock only exists inside one process."
  - Show: Diagram: top half, Instance A and B with separate locks.
- **Point 2:** "Use shared storage, like Redis SET with NX and an expiry."
  - Show: Diagram: bottom half, A gets OK and B gets nil.
- **Point 3:** "Release only if you own it, and expect expiry races."
  - Show: Highlight the release comment in the Example code block.
- **Example:** "Redis SET NX PX around generateReport."
  - Show: The Example code block, NX and PX highlighted.
- **Takeaway:** "Local locks lock one process. Shared locks need a store, expiry and ownership."
  - Show: Remember line as text overlay.
