# The Event Loop Finally Explained

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#13)
- **Why it matters:** The event loop decides the order your callbacks run, which determines latency and blocking behavior.

## Overview
The event loop is a loop on the main thread that runs one ready callback at a time. It decides callback order, and so latency and blocking behaviour.

## Diagram
```text
 sync code runs until the stack is empty
        |
        v
 +--> timers --> pending --> poll (I/O) --> check --> close --+
 |    (setTimeout)           (waits for     (setImmediate)     |
 |                            ready I/O)                        |
 +--------------------------------------------------------------+
   microtasks (promises, nextTick) run between callbacks
```
*One loop, one callback at a time, phases in a fixed order.*

## How It Works
- It runs the current synchronous code until the stack is empty, then picks the next ready callback.
- Phases: timers, pending callbacks, poll (I/O), check (`setImmediate`), close callbacks.
- Microtasks run between callbacks.
- `setTimeout(..., 0)` means after the current code finishes, not immediately.

## Example
```js
console.log("A");
setTimeout(() => console.log("B"), 0);
console.log("C");
// A C B
```
- `A` and `C` are synchronous; `B` waits for the timers phase.

## Watch Out
- A long synchronous task delays every timer and every I/O callback.
- Timers are a minimum delay, not a guarantee.

## Key Takeaways
- The loop runs one callback at a time, in fixed phases.
- Nothing runs in parallel on the main thread.
- Never keep the loop busy.

## Remember
The event loop runs one callback at a time, so keep it free.
