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
- **Misconception:** Node handles everything concurrently, so a slow endpoint only affects its own callers.
- **Reality:** I/O-bound work mostly waits, and Node overlaps that waiting.
- CPU-bound work (heavy loops, big JSON parsing, hashing, image resizing) keeps the main thread busy.
- The event loop is stuck, so other requests wait in the queue.
- Fix: move CPU work to `worker_threads`, a child process, or a job queue.

## Example
```js
app.get("/fib", (req, res) => res.json(fib(45)));  // seconds of CPU
app.get("/ping", (req, res) => res.send("pong"));
// /ping hangs while /fib is computing
```
A request to `/ping` waits behind the long computation.

## Watch Out
- Latency spikes for all users, failed health checks, and containers restarted by the orchestrator mid-request.
- Heavy work in a request handler is a common production outage cause.

## Remember
Node is great at I/O, but CPU work blocks everyone, so offload it.

## Script Overview
- **Hook:** "One slow endpoint just froze your health check. How?"
  - Show: Terminal: `/ping` hanging while `/fib` computes.
- **Point 1:** "I/O work mostly waits, and Node overlaps all that waiting."
  - Show: The Diagram, top half.
- **Point 2:** "CPU work keeps the single main thread busy, so everything queues."
  - Show: The Diagram, bottom half, `/ping` stuck behind `/fib`.
- **Point 3:** "Offload it to `worker_threads`, a child process or a job queue."
  - Show: Text overlay listing the three options.
- **Example:** "`/ping` hangs until the long computation ends."
  - Show: The Example code block and the terminal timing.
- **Takeaway:** "Node is great at I/O, but CPU work blocks everyone, so offload it."
  - Show: Face-to-camera with the Remember line as text.
