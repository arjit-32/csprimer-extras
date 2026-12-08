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
- Timers, I/O, and `setImmediate` are macrotasks; `.then` and code after `await` are microtasks.
- After each macrotask Node drains the `process.nextTick` queue, then promise microtasks.
- In an ES module the tick/promise order can differ, because module code itself runs inside a promise job.

## Example
```js
setTimeout(() => console.log("timeout"), 0);
Promise.resolve().then(() => console.log("promise"));
process.nextTick(() => console.log("tick"));
console.log("sync");
// sync, tick, promise, timeout  (CommonJS)
```

## Watch Out
- A microtask that keeps scheduling more microtasks never lets the loop reach timers or I/O; the server looks frozen.
- Recursive `nextTick` does the same.

## Key Takeaways
- Microtasks run before the next macrotask.
- Order is sync, nextTick, promises, then timers.
- Endless microtasks starve the loop.

## Remember
Microtasks run before the next macrotask, and overusing them starves the loop.
