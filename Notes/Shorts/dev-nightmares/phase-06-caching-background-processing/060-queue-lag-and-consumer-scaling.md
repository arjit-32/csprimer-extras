# Our Queue Consumer Fell Six Hours Behind

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#60)
- **Why it matters:** If producers outpace consumers, the backlog grows and users see delayed results long after the burst ends.

## Overview
A queue hides overload instead of removing it. When messages arrive faster than they are processed, the backlog and message age grow.

## Diagram
```text
 Producers: 100 msg/s --> [ queue grows ... ] --> Consumers: 60 msg/s
 Backlog grows by 40 msg/s; the oldest message gets older every second.
```
*Depth and message age rise whenever input exceeds throughput.*

## How It Works
- Monitor queue depth and the age of the oldest message.
- Fix by adding consumers, raising per-worker concurrency, speeding up the handler, or shedding load.
- Limits: ordering guarantees, downstream capacity, and Kafka-style partitions cap parallelism at the partition count.

## Example
```js
// more concurrency per worker (BullMQ)
new Worker('emails', handler, { concurrency: 20 });
// or run more worker processes or containers
```

## Watch Out
- Check the database or API the workers call can handle the added load.
- Alert on message age, since depth alone can mislead.

## Key Takeaways
- A queue hides overload until the backlog explodes.
- Watch message age, not just success.
- Scale consumers, within downstream limits.

## Remember
Watch queue age, not just success, and scale consumers before the backlog snowballs.
