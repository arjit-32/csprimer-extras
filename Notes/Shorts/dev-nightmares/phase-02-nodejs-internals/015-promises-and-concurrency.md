# Promises Don't Create Threads

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#15)
- **Why it matters:** Believing promises run in parallel leads to blocked servers and wrong performance expectations.

## Overview
A promise is only a container for a future result; it does not run work in the background. Blocking code inside a promise still blocks Node.

## How It Works
- The executor passed to `new Promise` runs synchronously on the main thread.
- `.then` callbacks are microtasks on the same thread.
- Concurrency comes from the underlying async I/O (network, thread pool), not from the promise.

## Example
```js
console.log("start");
new Promise((resolve) => {
  for (let i = 0; i < 3e9; i++) {}   // blocks the main thread
  resolve();
}).then(() => console.log("done"));
console.log("end");   // prints only after the loop
```
- Nothing ran in parallel: the loop finishes first, then `end`, then `done`.

## Watch Out
- Wrapping CPU-heavy functions in `async` or `Promise` does not keep the server responsive; every request waits.
- For real parallelism, use `worker_threads` or another process.

## Key Takeaways
- A promise manages timing, not threads.
- The executor runs synchronously.
- Use workers for CPU-heavy work.

## Remember
A promise manages timing, not threads, so blocking code inside it still blocks Node.
