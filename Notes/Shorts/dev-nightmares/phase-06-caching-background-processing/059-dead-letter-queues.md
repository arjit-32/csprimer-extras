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
- Poison messages retried forever waste workers and delay everything behind them.
- Each job gets limited attempts with backoff, then is parked instead of retried.
- The parked message keeps its payload and error for debugging.
- SQS, RabbitMQ and others support DLQs natively.

## Example
```js
// BullMQ: limit attempts; exhausted jobs stay in the failed set
await queue.add('send', data, { attempts: 5, backoff: { type: 'exponential', delay: 1000 } });
// SQS: set maxReceiveCount on the redrive policy
// RabbitMQ: configure a dead-letter exchange
```

## Watch Out
- Without a DLQ, poison messages block consumers, or failures vanish silently.
- Alert on DLQ depth, and replay after fixing the bug.

## Key Takeaways
- Failing messages need a limit, not endless retries.
- Park them with their error, don't drop them.
- Alert, fix, then replay.

## Remember
Limit retries, park failures in a DLQ, alert on it, and replay after the fix.
