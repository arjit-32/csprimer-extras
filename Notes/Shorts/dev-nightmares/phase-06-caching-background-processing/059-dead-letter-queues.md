# The Dead-Letter Queue Saved the Investigation

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#59)
- **Why it matters:** Without a DLQ, a message that always fails either blocks the queue forever or silently disappears.

## Overview
Some messages can never succeed because of a bad payload, a bug or a deleted record. A dead-letter queue (DLQ) parks them after a maximum number of attempts so you can inspect and replay them.

## Diagram
```text
 Queue --> Worker --fail--> retry with backoff (attempts 1..5)
                                |
                           still failing
                                v
                 Dead-letter queue (payload + error kept)
                                |
                  alert --> fix the bug --> replay
```
*Poison messages leave the main queue instead of blocking it.*

## How It Works
- **Misconception:** Failed messages should just keep being retried until they work.
- **Reality:** Poison messages loop forever, wasting workers and delaying everything behind them.
- Each job gets limited attempts with backoff; after the last failure it is parked instead of retried.
- The parked message keeps its payload and error for debugging.
- SQS, RabbitMQ and others support DLQs natively.

## Example
```js
// BullMQ-style: limit attempts, then the job stays in the failed set
await queue.add('send', data, { attempts: 5, backoff: { type: 'exponential', delay: 1000 } });
// SQS/RabbitMQ: configure maxReceiveCount / dead-letter exchange
// so exhausted messages move to a DLQ for inspection
```
Attempts are limited, then the message is parked for inspection.

## Watch Out
- Without a DLQ, poison messages block consumers, or failed messages are silently dropped and nobody knows data was lost.
- Alert on DLQ depth.
- Replay messages after fixing the bug.

## Remember
Limit retries, park failures in a DLQ, alert on it, and replay after the fix.

## Script Overview
- **Hook:** "One bad message blocked the queue for days."
  - Show: Overlay of a queue with one red message at the front.
- **Point 1:** "Poison messages can never succeed, so they loop forever."
  - Show: Text overlay: 'Retry forever = stuck'.
- **Point 2:** "After max attempts, move them to a dead-letter queue."
  - Show: The Diagram: the arrow into the DLQ.
- **Point 3:** "Alert on the DLQ, and replay after the fix."
  - Show: Diagram: the bottom alert and replay line.
- **Example:** "Five attempts with exponential backoff, then parked."
  - Show: The Example code block, attempts: 5 highlighted.
- **Takeaway:** "Limit retries, and park failures."
  - Show: Remember line as text overlay.
