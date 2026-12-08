# Replication Lag — Why Did Your Database Just Lie to You?

- **Series:** Core CS → DBMS (#21)
- **Why it matters:** Understand eventual consistency and stale reads.

## Overview
With asynchronous replication, a replica applies changes slightly after the primary commits them. That delay is replication lag: milliseconds normally, seconds or more under load. Replicas are eventually consistent: they catch up if writes stop.

## Diagram
```text
time -->
Primary : [write commits]
              |
              |  ...shipping log...      [replica applies change]
              v                                   ^
Replica :  old data  old data  old data  |  new data
                ^
          user reads here = STALE
          |<----- replication lag ----->|
```
*A read that lands on the replica during the lag window returns stale data.*

## How It Works
- You write to the primary, which commits and returns success.
- The change is shipped to the replica and applied asynchronously.
- A read that hits the replica before the change arrives returns stale data.
- Lag grows with heavy writes, slow networks, or long queries on the replica.

## Example
- `POST /profile` writes to the primary, then redirects to `GET /profile`, which reads a lagging replica. The user sees old data.
- Fixes: read from the primary briefly after a user writes, route critical reads to the primary, or return the written data in the write response.
- Monitor with `pg_stat_replication` or `now() - pg_last_xact_replay_timestamp()` on the replica.

## Watch Out
- The database isn't broken, the replica is just behind. Cache staleness has the same symptom but a different cause.
- Classic bug: a user saves, refreshes, and their change is missing.

## Key Takeaways
- Async replicas apply changes after the primary commits.
- A read right after a write may be stale.
- Read your own writes from the primary.

## Remember
Replicas can be behind, so a read right after a write may be stale.
