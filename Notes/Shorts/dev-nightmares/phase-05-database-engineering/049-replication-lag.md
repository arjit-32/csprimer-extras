# The Read Replica Lied to Me

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#49)
- **Why it matters:** Read replicas are eventually consistent, so reading right after writing may return stale data.

## Overview
Read replicas are usually updated asynchronously. Reading from a replica right after writing to the primary may return stale data.

## Diagram
```text
 App --write--> Primary --async stream--> Replica
  |                                          ^
  +--------- read right after write ---------+
            (replica may be behind: stale data)
```
*The replica read can race ahead of replication and miss your own write.*

## How It Works
- The primary commits, then streams changes to replicas, which can lag by milliseconds to seconds or more under load.
- A replica read right after a write may not show your own write.
- Mitigations: read from the primary after a write, pin a user to the primary for a short window, or use replicas only for lag-tolerant reads.

## Example
```js
await primary.query('UPDATE users SET name=$1 WHERE id=$2', [name, id]);
const { rows } = await replica.query('SELECT name FROM users WHERE id=$1', [id]);
// rows[0].name may still be the OLD name
```

## Watch Out
- Symptoms: saving a profile and seeing the old value, or "record not found" right after creation.
- It is flaky and often only appears in production.

## Key Takeaways
- Replicas are eventually consistent.
- A read right after a write can be stale.
- Send read-your-own-writes to the primary.

## Remember
Replicas are eventually consistent, so read your own writes from the primary.
