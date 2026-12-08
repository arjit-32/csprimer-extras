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
- **Misconception:** Locks make code safe, so more locks means more safety.
- **Reality:** Node has no built-in mutex, but async ones (or libraries) can deadlock just the same.
- Typical causes: acquire A then B in one path and B then A in another, or forget to release on an error path.
- Fixes: acquire locks in one global order, use timeouts, and release in `finally`.

## Example
```js
// Path 1: lock(A) -> lock(B)
// Path 2: lock(B) -> lock(A)
await a.acquire(); await b.acquire();   // path 1 holds A, wants B
await b.acquire(); await a.acquire();   // path 2 holds B, wants A
// both wait forever

try { await work(); } finally { lock.release(); } // always release
```
Circular wait: each path holds one lock and waits for the other.

## Watch Out
- Symptoms are hung requests with no errors and no CPU use, an app that looks alive but stops responding.
- Often only restarts clear it.
- Forgetting to release on an error path has the same effect.

## Remember
Always take locks in the same order, always release in finally, and use timeouts.

## Script Overview
- **Hook:** "The app was up, CPU idle, and nothing responded."
  - Show: Terminal showing idle CPU, then a hanging request.
- **Point 1:** "Deadlock means each task holds what the other needs."
  - Show: The Diagram: Path 1 and Path 2 with Lock A and Lock B.
- **Point 2:** "Inconsistent lock order or a missed release causes it."
  - Show: Example code block: path 1 versus path 2 order.
- **Point 3:** "Fix it with one global order, timeouts, and release in finally."
  - Show: Text overlay of the three fixes.
- **Example:** "Path 1 locks A then B while path 2 locks B then A."
  - Show: The Example code block, comments highlighted.
- **Takeaway:** "Same order, release in finally, use timeouts."
  - Show: Remember line as text overlay.
