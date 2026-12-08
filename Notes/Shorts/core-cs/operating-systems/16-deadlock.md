# Deadlock: When Everything Waits Forever

- **Series:** Core CS → Operating Systems (#16)
- **Why it matters:** Understand concurrency failures.

## Overview
A deadlock is a state where two or more threads (or processes) each hold a resource and wait for one held by another, so none can proceed. It is a side effect of using locks to avoid race conditions.

## Diagram
```text
   Thread A                       Thread B
   +-----------+                  +-----------+
   | holds  R1 |                  | holds  R2 |
   +-----+-----+                  +-----+-----+
         |  wants R2                    |  wants R1
         |                              |
         +----------> R2 held by B      |
         R1 held by A <-----------------+
              circular wait: nobody proceeds
```
*Circular wait between two threads and two resources.*

## How It Works
- Thread A locks resource 1, then tries to lock resource 2.
- Thread B locks resource 2, then tries to lock resource 1.
- Each waits forever; nothing crashes, the work simply stops.
- Deadlock needs all four Coffman conditions: mutual exclusion, hold and wait, no preemption, circular wait. Break any one and it can't happen.

## Example
- Transaction 1 updates row A then row B; transaction 2 updates row B then row A.
- The database detects the cycle and aborts one with a deadlock error (e.g. Postgres `40P01`).
- Fix: lock or update in a consistent order, keep transactions short, retry on deadlock errors.
- A connection pool can self-deadlock: handlers each hold one connection and wait for a second while the pool is exhausted.

## Watch Out
- Deadlock vs race vs livelock: a race gives wrong results; a deadlock gives no progress with threads blocked; in livelock threads keep reacting but still make no progress.
- Pure single-threaded JS rarely deadlocks, but awaiting a promise that never resolves causes a similar hang.
- Deadlocks hang production without errors and are hard to reproduce.

## Remember
Deadlock is a circle of waiting: everyone holds something and wants what the next one holds.

## Script Overview
- **Hook:** "Nothing crashed, nothing errored, but everything stopped."
  - Show: Face-to-camera, then the Diagram appears.
- **Point 1:** "Each thread holds one resource and waits for the other's."
  - Show: The Diagram: trace both arrows.
- **Point 2:** "Deadlock needs all four Coffman conditions; break one to prevent it."
  - Show: Text overlay listing the four conditions.
- **Point 3:** "Lock in a consistent order, keep transactions short, and retry."
  - Show: Text overlay: consistent lock order.
- **Example:** "Two transactions update rows A and B in opposite order."
  - Show: Code editor with two SQL transactions side by side.
- **Takeaway:** "Deadlock is a circle of waiting: everyone holds something and wants what the next one holds."
  - Show: Text overlay of the Remember line.
