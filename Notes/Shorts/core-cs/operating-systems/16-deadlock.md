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
- The database detects the cycle and aborts one with a deadlock error (Postgres `40P01`).
- Fix: lock in a consistent order, keep transactions short, retry on deadlock errors.

## Watch Out
- A race gives wrong results; a deadlock gives no progress; in livelock threads keep reacting but still make no progress.
- Deadlocks hang production without errors and are hard to reproduce.

## Key Takeaways
- Deadlock is a cycle of threads each waiting on the next.
- It needs all four Coffman conditions; remove one to prevent it.
- Lock in a consistent order.

## Remember
Deadlock is a circle of waiting: everyone holds something and wants what the next one holds.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [UIC OS course notes: Deadlocks (resource-allocation graphs, Silberschatz figures)](https://www.cs.uic.edu/~jbell/CourseNotes/OperatingSystems/7_Deadlocks) · credit: Dr. John T. Bell, University of Illinois Chicago
- [Duke CPS 110: resource graphs slide](https://courses.cs.duke.edu/spring01/cps110/slides/deadlock/tsld011.htm) · credit: Duke University
