# The Event Arrived Before the Data

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#40)
- **Why it matters:** Events from webhooks, queues and replicas can arrive out of order or before the data they refer to is visible.

## Overview
Distributed systems rarely guarantee global ordering. An event can arrive before the data it refers to is visible, or an old event can arrive after a newer one.

## Diagram
```text
 Order service:  BEGIN -- write order -- COMMIT
 Event/webhook:                    ^ may arrive before the commit
 Handler, for each event:
   row missing?                --> throw, queue retries later
   evt.version <= row.version  --> ignore (stale or duplicate)
   otherwise                   --> apply the event
```
*The handler tolerates early, duplicate and out-of-order events.*

## How It Works
- **Misconception:** Events arrive in the order they were sent, after the data is saved.
- **Reality:** A webhook can arrive before your own transaction commits, a queue with several consumers can process messages out of order, and a replica may not have the row yet.
- Publish events only after commit.
- Include a version or timestamp so stale events are ignored.
- Retry or defer when the referenced data is missing.

## Example
```js
async function onEvent(evt) {
  const row = await db.getOrder(evt.orderId);
  if (!row) throw new Error('not yet'); // let the queue retry later
  if (evt.version <= row.version) return; // stale or duplicate event
  await db.applyEvent(row, evt);
}
```
A missing row triggers a retry, a non-newer version is ignored, otherwise the event is applied.

## Watch Out
- Webhooks can fail with "order not found".
- An old status can overwrite a new one (shipped reverted to pending).
- State can become inconsistent across services.

## Remember
Never assume event order: version your events, publish after commit, and tolerate missing data.

## Script Overview
- **Hook:** "The event arrived, but the order didn't exist yet."
  - Show: Terminal or overlay with 'order not found' error.
- **Point 1:** "Distributed systems rarely guarantee ordering or visibility."
  - Show: Diagram: event arrow landing before COMMIT.
- **Point 2:** "Publish after commit, and version your events."
  - Show: Text overlay: 'after commit' and 'version'.
- **Point 3:** "Retry when data is missing; ignore stale events."
  - Show: Diagram: the handler decision list.
- **Example:** "The handler throws if the row is missing and skips old versions."
  - Show: The onEvent function in the Example code block.
- **Takeaway:** "Never assume event order."
  - Show: Remember line as text overlay.
