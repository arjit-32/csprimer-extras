# Microtasks vs Macrotasks

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#14)
- **Why it matters:** Queue priority decides execution order, and a misused microtask loop can starve I/O.

## Overview
Promise callbacks and timers do not share a queue. Microtasks drain after every macrotask, so they run first, and a runaway microtask loop can starve timers and I/O.

## Diagram
```text
 macrotask finishes (timer, I/O, setImmediate)
        |
        v
 +---------------------------+
 | 1. process.nextTick queue |  drained completely
 | 2. promise microtasks     |  drained completely
 +---------------------------+
        |
        v
 next macrotask  (only now do timers or I/O get a turn)
```
*Microtasks always drain before the next macrotask starts.*

## How It Works
- **Misconception:** promises and `setTimeout` callbacks go in the same queue.
- **Reality:** timers, I/O, and `setImmediate` are macrotasks; `.then` and code after `await` are microtasks.
- After each macrotask Node drains all microtasks, including the `process.nextTick` queue.
- `nextTick` runs before promise microtasks.
- In an ES module the tick/promise order can differ, because module code itself runs inside a promise job.

## Example
```js
setTimeout(() => console.log("timeout"), 0);
Promise.resolve().then(() => console.log("promise"));
process.nextTick(() => console.log("tick"));
console.log("sync");
// sync, tick, promise, timeout  (CommonJS)
```
Order is sync, then the nextTick queue, then promise microtasks, then the timer macrotask.

## Watch Out
- A microtask that keeps scheduling more microtasks never lets the loop reach timers or I/O; the server looks frozen.
- Recursive `nextTick` does the same.

## Remember
Microtasks run before the next macrotask, and overusing them starves the loop.

## Script Overview
- **Hook:** "A promise and a timeout both fire now. Which one goes first?"
  - Show: Terminal output: sync, tick, promise, timeout.
- **Point 1:** "Timers and I/O are macrotasks; `.then` and `await` are microtasks."
  - Show: Text overlay with two columns, macrotasks and microtasks.
- **Point 2:** "After every macrotask, Node drains all microtasks first."
  - Show: The Diagram, tracing the arrow down through both queues.
- **Point 3:** "A microtask that keeps scheduling microtasks starves timers and I/O."
  - Show: Code: a recursive `nextTick` and a frozen server.
- **Example:** "Order is sync, then tick, then promise, then timeout."
  - Show: The Example code block and its output.
- **Takeaway:** "Microtasks run before the next macrotask, and overusing them starves the loop."
  - Show: Face-to-camera with the Remember line as text.
