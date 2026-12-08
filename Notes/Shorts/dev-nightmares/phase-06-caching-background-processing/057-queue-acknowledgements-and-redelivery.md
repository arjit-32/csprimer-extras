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
- **Misconception:** Once a worker takes a message, it's gone from the queue for good.
- **Reality:** Brokers like RabbitMQ and SQS keep the message as unacknowledged until it is acked (or deleted).
- If the worker crashes before acking, or doesn't finish within the visibility timeout, the message is redelivered to another worker.
- Ack too early and a crash loses the job; ack after the work and a crash causes a retry, so handlers must be idempotent.

## Example
```js
channel.consume('emails', async (msg) => {
  try {
    await sendEmail(JSON.parse(msg.content));
    channel.ack(msg);            // ack AFTER success
  } catch {
    channel.nack(msg, false, true); // requeue
  }
});
```
Ack after success so a crash means redelivery instead of loss; nack with requeue on failure.

## Watch Out
- Lost jobs if you ack too early; duplicated jobs if you crash after the work but before the ack.
- Poison messages that fail forever need a dead-letter queue.

## Remember
Ack after success, and make handlers idempotent because redelivery is the design.

## Script Overview
- **Hook:** "The worker crashed mid-job. Where did the message go?"
  - Show: Face to camera, overlay of a crashed process.
- **Point 1:** "The broker keeps messages until they are acknowledged."
  - Show: Diagram: the ack path to 'message removed'.
- **Point 2:** "No ack in time means redelivery to another worker."
  - Show: Diagram: the redelivery arrow.
- **Point 3:** "Ack after success, and make handlers idempotent."
  - Show: Highlight channel.ack in the Example code block.
- **Example:** "Consume, send the email, ack; nack and requeue on error."
  - Show: The Example code block.
- **Takeaway:** "Redelivery is the design, so be idempotent."
  - Show: Remember line as text overlay.
