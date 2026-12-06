# Our Queue Consumer Fell Six Hours Behind

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#60)
- **Why it matters:** If producers outpace consumers, the backlog grows and users see delayed results long after the burst ends.

## Overview
A queue hides overload instead of removing it. When messages arrive faster than they are processed, the backlog and message age grow.

## How It Works
- **Misconception:** If the queue is working, the system is keeping up.
- **Reality:** Monitor queue depth and the age of the oldest message.
- Fix by adding consumers (scale horizontally), raising per-worker concurrency, speeding up the handler, or shedding load.
- Limits: ordering guarantees, downstream capacity, and Kafka-style partitions cap parallelism at the partition count.

## Example
```js
// more concurrency per worker (BullMQ)
new Worker('emails', handler, { concurrency: 20 });
// or run more worker processes/containers
// monitor: queue depth and age of oldest message
```
Concurrency lets one worker process 20 jobs at once; more instances raise total throughput.

## Watch Out
- Check that the database or API the workers call can handle the added load.
- Alert on message age, since depth alone can mislead.
- Symptoms are delayed emails, stale notifications and analytics, and backlogs that take hours to drain.

## Remember
Watch queue age, not just success, and scale consumers before the backlog snowballs.

## Script Overview
- **Hook:** "The queue worked fine, yet the emails were six hours late."
  - Show: Overlay of an email timestamp six hours old.
- **Point 1:** "A queue hides overload; the backlog just keeps growing."
  - Show: Text overlay: 'in > out = backlog'.
- **Point 2:** "Monitor queue depth and the age of the oldest message."
  - Show: Overlay of two gauges: depth and age.
- **Point 3:** "Scale consumers or concurrency, within downstream limits."
  - Show: Text overlay: 'Mind the database'.
- **Example:** "A BullMQ worker with concurrency 20."
  - Show: The Example code block.
- **Takeaway:** "Watch queue age, and scale before it snowballs."
  - Show: Remember line as text overlay.
