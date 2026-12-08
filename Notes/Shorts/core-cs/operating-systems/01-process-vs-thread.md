# Process vs Thread: What's the Real Difference?

- **Series:** Core CS → Operating Systems (#1)
- **Why it matters:** Understand how applications execute and handle concurrency.

## Overview
A process is a running program with its own isolated address space, file descriptors and resources. A thread is a unit of execution inside a process. Processes give isolation; threads give cheap concurrency within one program.

## Diagram
```text
        PROCESS A (own address space)       PROCESS B
   +--------------------------------+   +----------------+
   | code | heap | open files       |   | code | heap    |
   |  (shared by all threads)       |   | (isolated)     |
   |  +----------+  +----------+    |   +----------------+
   |  | Thread 1 |  | Thread 2 |    |        ^
   |  | stack    |  | stack    |    |        |
   |  | regs     |  | regs     |    |      IPC needed
   |  +----------+  +----------+    |--------+
   +--------------------------------+
```
*Threads share their process's memory; processes talk only through IPC.*

## How It Works
- The OS creates a process with its own virtual address space and at least one thread.
- Threads in the same process share heap, code and open files, but each has its own stack and registers.
- Shared memory makes thread communication easy, but threads can corrupt each other's data.
- Processes can't touch each other's memory and need IPC, so a crash in one usually doesn't take down another.

## Example
An Express app is one process. JavaScript runs on one main thread; libuv has a small thread pool (default 4) for file I/O and crypto. A CPU-heavy route blocks the main thread, so other requests wait. Offload it to a worker:

```js
const { Worker } = require('worker_threads');
app.get('/hash', (req, res) => {
  const w = new Worker('./hash-worker.js');
  w.on('message', (h) => res.send(h));
});
```

## Watch Out
- Thread vs async/await: threads are OS-scheduled and can run in parallel on multiple cores. Async in Node is one thread interleaving tasks via the event loop: concurrency, not parallelism.
- Alternative fix for CPU-bound routes: `cluster` or PM2 to run one process per core.
- If one thread crashes the process, all its threads die.

## Remember
A process is a house with its own walls; threads are the people inside sharing the same rooms.

## Script Overview
- **Hook:** "Your Node server is one process, so why does it have threads?"
  - Show: Face-to-camera, then a terminal showing thread count for a node process.
- **Point 1:** "A process owns private memory; threads inside it share that memory."
  - Show: The Diagram: highlight the shared heap, then each thread's own stack.
- **Point 2:** "Processes are isolated and need IPC; threads are cheaper but can corrupt shared data."
  - Show: Diagram: point to the IPC arrow between Process A and B.
- **Point 3:** "Node runs JavaScript on one main thread, with a libuv pool behind it."
  - Show: Text overlay: main thread + libuv pool (4 by default).
- **Example:** "A CPU-heavy route blocks every request until you move it to a worker."
  - Show: The worker_threads code block in the Example section.
- **Takeaway:** "A process is a house with its own walls; threads are the people inside sharing the same rooms."
  - Show: Text overlay of the Remember line over the Diagram.
