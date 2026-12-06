# Promises Don't Create Threads

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#15)
- **Why it matters:** Believing promises run in parallel leads to blocked servers and wrong performance expectations.

## Overview
A promise is only a container for a future result; it does not run work in the background. Blocking code inside a promise still blocks Node.

## How It Works
- **Misconception:** wrapping work in a Promise runs it in the background.
- **Reality:** the executor passed to `new Promise` runs synchronously on the main thread.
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
The busy loop blocks first; only then do `end` and `done` print. Nothing ran in parallel.

## Watch Out
- Developers wrap CPU-heavy functions in `async` or `Promise` and expect responsiveness; every request waits.
- For real parallelism, use `worker_threads` or another process.

## Remember
A promise manages timing, not threads, so blocking code inside it still blocks Node.

## Script Overview
- **Hook:** "You wrapped slow code in a Promise. Why is the whole server still frozen?"
  - Show: Terminal: a second request hanging while the loop runs.
- **Point 1:** "The function you pass to `new Promise` runs synchronously, right away."
  - Show: Code: the `new Promise` executor with the busy loop.
- **Point 2:** "`.then` callbacks are microtasks on that same single thread."
  - Show: Text overlay: same thread, different timing.
- **Point 3:** "Real concurrency comes from async I/O, not from promises."
  - Show: Text overlay: promise = timing, `worker_threads` = parallelism.
- **Example:** "The busy loop blocks first, then end and done print."
  - Show: The Example code block run in a terminal.
- **Takeaway:** "A promise manages timing, not threads, so blocking code still blocks Node."
  - Show: Face-to-camera with the Remember line as text.
