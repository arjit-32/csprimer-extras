# What Happens When a Worker Crashes?

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#57)
- **Why it matters:** Acknowledgements are how a queue knows work finished, and they are why jobs can run more than once.

## Overview
Brokers hand a message to a consumer but keep it until it is acknowledged. That is why a crashed worker's job comes back, and why jobs can run more than once.

## Diagram
```text
 Broker --deliver--> Worker --success--> ack --> message removed
   ^                   |
   |                no ack (crash or timeout)
   +------ redelivered to another worker
```
*No ack means the broker assumes failure and delivers the message again.*

## How It Works
- Brokers like RabbitMQ and SQS keep the message as unacknowledged until it is acked (or deleted).
- If the worker crashes, or exceeds the visibility timeout, the message is redelivered.
- Ack too early and a crash loses the job. Ack after the work and a crash causes a retry, so handlers must be idempotent.

## Example
```js
channel.consume('emails', async (msg) => {
  try {
    await sendEmail(JSON.parse(msg.content));
    channel.ack(msg);                // ack AFTER success
  } catch {
    channel.nack(msg, false, true);  // requeue
  }
});
```

## Watch Out
- Ack too early loses jobs; crash after the work but before the ack duplicates them.
- Poison messages that fail forever need a dead-letter queue.

## Key Takeaways
- No ack means redelivery.
- Ack after success, not before.
- Redelivery means handlers must be idempotent.

## Remember
Ack after success, and make handlers idempotent because redelivery is the design.
