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
- **Misconception:** A replica always has the same data as the primary.
- **Reality:** The primary commits, then streams changes to replicas, which may lag by milliseconds to seconds or more under load.
- A write followed by an immediate replica read may not show your own write.
- Mitigations: read from the primary after a write, pin a user to the primary for a short window, or use replicas only for lag-tolerant reads.

## Example
```js
await primary.query('UPDATE users SET name=$1 WHERE id=$2', [name, id]);
const { rows } = await replica.query('SELECT name FROM users WHERE id=$1', [id]);
// rows[0].name may still be the OLD name

// after a write, read from primary for critical reads
```
The write commits on the primary, the replica hasn't caught up, so the read returns old data.

## Watch Out
- Symptoms are users saving a profile and seeing the old value, and "record not found" right after creation.
- Flaky behaviour that shows up only in production.
- Route read-your-own-writes to the primary.

## Remember
Replicas are eventually consistent, so read your own writes from the primary.

## Script Overview
- **Hook:** "I saved my profile, and the old name came back."
  - Show: Face to camera, overlay of a form showing the old name.
- **Point 1:** "Replication is usually asynchronous, so replicas lag behind."
  - Show: Diagram: the async stream arrow.
- **Point 2:** "A read right after a write can hit stale data."
  - Show: Diagram: the read-after-write arrow.
- **Point 3:** "Read your own writes from the primary."
  - Show: Text overlay: 'Critical reads go to primary'.
- **Example:** "Update on the primary, select on the replica, old name returned."
  - Show: The Example code block with the stale-read comment highlighted.
- **Takeaway:** "Replicas are eventually consistent, so read your own writes from the primary."
  - Show: Remember line as text overlay.
