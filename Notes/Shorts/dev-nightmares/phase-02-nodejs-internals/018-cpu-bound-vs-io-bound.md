# Why CPU Tasks Kill Node.js

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#18)
- **Why it matters:** One CPU-heavy request freezes every other request on that Node process.

## Overview
Node overlaps I/O waiting, but CPU-heavy work occupies the single main thread. While it runs, nothing else is served, not even a health check.

## Diagram
```text
 I/O-bound:  A [start]....wait....[finish]
             B    [start]....wait....[finish]    waits overlap

 CPU-bound:  /fib  [######## computing, loop stuck ########]
             /ping  queued ..............................  [pong]
             health check: queued too ...  timeout -> restart
```
*CPU work holds the one thread, so even /ping and health checks wait.*

## How It Works
- I/O-bound work mostly waits, and Node overlaps that waiting.
- CPU-bound work (heavy loops, big JSON parsing, hashing, image resizing) keeps the main thread busy.
- The event loop is stuck, so other requests wait in the queue.
- Fix: move CPU work to `worker_threads`, a child process, or a job queue.

## Example
```js
app.get("/fib", (req, res) => res.json(fib(45)));  // seconds of CPU
app.get("/ping", (req, res) => res.send("pong"));
// /ping hangs while /fib is computing
```

## Watch Out
- Latency spikes for all users, failed health checks, and containers restarted by the orchestrator mid-request.
- Heavy work in a request handler is a common cause of production outages.

## Key Takeaways
- I/O waits overlap; CPU work does not.
- One CPU-heavy request stalls every other request.
- Offload CPU work.

## Remember
Node is great at I/O, but CPU work blocks everyone, so offload it.

## Visuals to Pull Up
- [Node.js event loop vs Worker Pool: why long CPU work in a callback blocks every other request](https://nodejs.org/en/learn/asynchronous-work/dont-block-the-event-loop) · credit: Node.js docs
