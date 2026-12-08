# Replication Lag — Why Did Your Database Just Lie to You?

- **Series:** Core CS → DBMS (#21)
- **Why it matters:** Understand eventual consistency and stale reads.

## Overview
With asynchronous replication, a replica applies changes slightly after the primary commits them. That delay is replication lag: milliseconds normally, seconds or more under load. The system is eventually consistent: replicas catch up if writes stop.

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
- Lag grows with heavy write load, slow networks, or long-running queries on the replica.

## Example
- `POST /profile` writes to the primary, then redirects to `GET /profile`, which reads a replica that has not received the update. The user sees old data.
- Fixes: read-your-own-writes (read from the primary briefly after a user writes), route critical reads to the primary, or return the written data in the write response.
- Monitor lag: PostgreSQL `pg_stat_replication`, or `now() - pg_last_xact_replay_timestamp()` on the replica.

## Watch Out
- The query is fast and the database is not broken; the replica is just behind.
- Cache staleness has the same symptom but a different cause.
- Classic bug: a user saves something, refreshes, and their change is missing.

## Remember
Replicas can be behind, so a read right after a write may be stale.

## Script Overview
- **Hook:** "You saved your profile, refreshed, and the change vanished."
  - Show: Face-to-camera, then a screen recording of a profile page showing the old name.
- **Point 1:** "Async replicas apply changes slightly after the primary commits."
  - Show: Diagram: the Primary line, then the replica-applies marker.
- **Point 2:** "A read in that gap hits the replica and returns stale data."
  - Show: Diagram: highlight the STALE read and the lag bracket.
- **Point 3:** "Fix it with read-your-own-writes or route critical reads to the primary."
  - Show: Text overlay listing the three fixes from the Example.
- **Example:** "POST writes to the primary, the redirect GET reads a lagging replica."
  - Show: Diagram plus the two request names POST and GET as text overlay.
- **Takeaway:** "Replicas can be behind, so a read right after a write may be stale."
  - Show: Face-to-camera with the Remember line as text overlay.
