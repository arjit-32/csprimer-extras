# My Mutex Deadlocked the Application

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#38)
- **Why it matters:** Waiting on locks in inconsistent order, or never releasing them, freezes work without crashing the process.

## Overview
A deadlock happens when tasks each hold a resource the other needs and wait forever. The process stays alive, but the affected requests hang.

## Diagram
```text
   +----------+  holds   +--------+
   |  Path 1  |--------->| Lock A |
   +----------+          +--------+
        |                     ^
      wants                 wants
        v                     |
   +--------+  holds   +----------+
   | Lock B |<---------|  Path 2  |
   +--------+          +----------+
```
*Circular wait: each path holds one lock and wants the other, so neither moves.*

## How It Works
- Node has no built-in mutex, but async mutexes from libraries deadlock just the same.
- Typical causes: lock A then B in one path and B then A in another, or never releasing on an error path.
- Fixes: acquire locks in one global order, use timeouts, and release in `finally`.

## Example
```js
// Path 1: A then B      Path 2: B then A
await a.acquire(); await b.acquire();
await b.acquire(); await a.acquire();   // each waits on the other

// always release, even on error
await a.acquire();
try { await work(); } finally { a.release(); }
```

## Watch Out
- The app looks alive but requests hang, with no errors and no CPU use. Often only a restart clears it.
- Forgetting to release on an error path has the same effect.

## Key Takeaways
- Inconsistent lock order creates circular waits.
- Deadlocks hang quietly, they do not crash.
- One global order, timeouts, release in `finally`.

## Remember
Same lock order, release in finally, and use timeouts.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [UW CSE 451 lecture: deadlock (two threads, two locks)](https://courses.cs.washington.edu/courses/cse451/15sp/lectures/06-deadlock.pdf) · credit: University of Washington CSE 451
- [Devopedia: Deadlock](https://devopedia.org/deadlock) · credit: Devopedia
