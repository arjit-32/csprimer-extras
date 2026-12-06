# CPU Scheduling: Who Gets the CPU Next?

- **Series:** Core CS → Operating Systems (#5)
- **Why it matters:** Understand how multiple applications share CPU time.

## Overview
CPU scheduling is the OS deciding which runnable thread gets a core, and for how long. There are far more threads than cores, so the scheduler shares CPU time to keep the system responsive and fair.

## Diagram
```text
                  dispatch
   +-------+  ------------->  +---------+
   | READY |                  | RUNNING |
   | queue |  <-------------  |  (core) |
   +-------+   time slice up  +---------+
       ^         (preempt)          |
       |                            | waits for I/O
       |    I/O done          +-----v----+
       +--------------------- | BLOCKED  |
                              +----------+
```
*Thread states: the scheduler picks from the ready queue.*

## How It Works
- Threads are running, ready (waiting for a core) or blocked (waiting for I/O).
- The scheduler picks from the ready queue using a policy: round robin, priority-based, or fair-share like Linux's CFS/EEVDF.
- Preemptive scheduling: a timer interrupt takes the CPU away when a time slice ends; the thread needn't cooperate.
- Threads that block on I/O give up the CPU and rejoin the ready queue when the I/O completes.

## Example
- Your Node process competes for cores with the database, NGINX, a log shipper.
- Under high CPU load the event-loop thread waits in the ready queue, so even fast handlers show higher latency.
- Container CPU limits (e.g. Kubernetes) make the scheduler throttle your process, causing tail-latency jumps.
- `nice -n 10 node batch.js` makes a batch job yield to the web server.

## Watch Out
- Scheduling vs context switching: scheduling decides who runs next; a context switch is the mechanism that carries it out.
- CPU-bound work slows other tasks even when your code is fast.
- Exact policies vary by OS and kernel version.

## Remember
The scheduler decides who runs; your thread only gets the CPU for a slice, then waits its turn.

## Script Overview
- **Hook:** "Why does your fast handler suddenly get slow under load?"
  - Show: Face-to-camera, then a latency graph sketch rising under load.
- **Point 1:** "Threads are running, ready or blocked, and the scheduler picks from the ready queue."
  - Show: The Diagram: trace the three states.
- **Point 2:** "Preemption: a timer interrupt takes the CPU back when the slice ends."
  - Show: Diagram: highlight the time-slice arrow.
- **Point 3:** "Scheduling is the decision; context switching is the mechanism."
  - Show: Text overlay: decision vs mechanism.
- **Example:** "A busy host or container CPU limit makes the event loop wait; nice demotes batch jobs."
  - Show: Terminal running nice -n 10 node batch.js next to top.
- **Takeaway:** "The scheduler decides who runs; your thread only gets the CPU for a slice, then waits its turn."
  - Show: Text overlay of the Remember line.
