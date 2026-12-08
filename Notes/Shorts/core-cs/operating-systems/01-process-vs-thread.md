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
- Processes can't touch each other's memory, so a crash in one usually doesn't take down another.

## Example
A Node app runs JavaScript on one main thread. A CPU-heavy route blocks it, so other requests wait. Offload the work to a worker thread:

```js
const { Worker } = require('worker_threads');
app.get('/hash', (req, res) => {
  const w = new Worker('./hash-worker.js');
  w.on('message', (h) => res.send(h));
});
```

## Watch Out
- Async/await is not threading: it interleaves tasks on one thread (concurrency), while threads can run in parallel on multiple cores.
- If one thread crashes the process, all its threads die.

## Key Takeaways
- A process is isolated; threads inside it share memory.
- Sharing is fast but risky; isolation is safe but needs IPC.
- Async on one thread is concurrency, not parallelism.

## Remember
A process is a house with its own walls; threads are the people inside sharing the same rooms.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [OpenCSF: processes vs threads, concurrency with multithreading](https://w3.cs.jmu.edu/kirkpams/OpenCSF/Books/csf/html/ProcVThreads.html) · credit: OpenCSF (James Madison University)
- [Rutgers CS 416 threads notes (thread vs process memory)](https://people.cs.rutgers.edu/pxk/416/notes/05-threads.html) · credit: Paul Krzyzanowski, Rutgers
