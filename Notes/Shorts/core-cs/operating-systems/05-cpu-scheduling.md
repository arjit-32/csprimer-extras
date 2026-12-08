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
- Preemptive scheduling: a timer interrupt takes the CPU away when the time slice ends; the thread needn't cooperate.
- Threads that block on I/O give up the CPU and rejoin the ready queue when it completes.

## Example
- Your Node process competes for cores with the database, NGINX and a log shipper.
- Under high CPU load the event-loop thread waits in the ready queue, so even fast handlers show higher latency.
- `nice -n 10 node batch.js` makes a batch job yield to the web server.

## Watch Out
- Scheduling decides who runs next; a context switch is the mechanism that carries it out.
- Container CPU limits make the scheduler throttle your process, causing tail-latency jumps.

## Key Takeaways
- Far more threads than cores, so the scheduler rations CPU time.
- Ready threads wait in a queue; blocked threads wait for I/O.
- A busy CPU adds latency even when your code is fast.

## Remember
The scheduler decides who runs; your thread only gets the CPU for a slice, then waits its turn.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Wikipedia: Process state (ready queue and state transitions)](https://www.wikipedia.org/wiki/Ready_queue) · credit: Wikipedia contributors
- [Colorado State CS370: scheduling lecture slides (ready, running, waiting transitions)](https://www.cs.colostate.edu/~cs370/Fall25/lectures/5SchedulingL8.pdf) · credit: Colorado State University
