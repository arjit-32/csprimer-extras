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
- A webhook can beat your own commit, parallel consumers can reorder messages, and a replica may not have the row yet.
- Publish events only after commit.
- Include a version or sequence number so stale events are ignored.
- Retry or defer when the referenced data is missing.

## Example
```js
const row = await db.getOrder(evt.orderId);
if (!row) throw new Error('not yet');   // queue retries later
if (evt.version <= row.version) return; // stale or duplicate
await db.applyEvent(row, evt);
```

## Watch Out
- An old status can overwrite a new one (shipped reverted to pending).
- Prefer sequence numbers over timestamps, which suffer clock drift.

## Key Takeaways
- Never assume events arrive in order or after the data.
- Publish after commit and version every event.
- Retry when data is missing, ignore stale events.

## Remember
Never assume event order: version your events and tolerate missing data.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Hookdeck: webhook ordering, why it's hard and how to handle it](https://hookdeck.com/webhooks/guides/webhook-ordering-why-its-hard-and-how-to-handle-it) · credit: Hookdeck
- [Wise docs: event ordering](https://docs.wise.com/guides/developer/webhooks/event-ordering) · credit: Wise
