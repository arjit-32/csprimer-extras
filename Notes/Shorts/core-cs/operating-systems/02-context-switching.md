# Context Switching: Why Switching Threads Costs Time

- **Series:** Core CS → Operating Systems (#2)
- **Why it matters:** Understand CPU overhead and performance.

## Overview
A context switch is the OS saving the state of one running thread or process and loading another's, so many tasks can share limited cores. Without it, one task would hold a core until it finished.

## Diagram
```text
   Thread A running        Kernel / scheduler        Thread B running
   +--------------+     +----------------------+    +--------------+
   | executing    |     | 1. save A: regs, PC, |    |              |
   |              | --> |    stack pointer     |    |              |
   |              |     | 2. pick next thread  | -->| resumes from |
   |              |     | 3. restore B's state |    | saved state  |
   +--------------+     +----------------------+    +--------------+
                   (timer interrupt or blocking I/O)
```
*A context switch saves one thread's state and restores another's.*

## How It Works
- A timer interrupt, a blocking call (like I/O), or a higher-priority task makes the kernel pause the running thread.
- The kernel saves its context (registers, program counter, stack pointer) into a per-thread structure.
- The scheduler picks the next thread and restores its saved context.
- Switching between processes also changes the address space, which can flush TLB entries and cool CPU caches, so it costs more than switching threads in one process.

## Example
A thread-per-request server with thousands of busy threads pays heavy switching costs. Node handles many connections on one thread via the event loop, so moving between requests is just calling the next callback in user space. Size workers to cores:

```js
const cluster = require('cluster');
const n = require('os').availableParallelism();
if (cluster.isPrimary) for (let i = 0; i < n; i++) cluster.fork();
```

## Watch Out
- Not a function call: a call stays in one thread and costs nanoseconds; a context switch involves the kernel, scheduler and cache effects. Direct cost is typically microseconds, and cache misses afterward add more.
- More `cluster` workers or `worker_threads` than cores compete for cores and add switching overhead.
- The visible cost is not just the switch itself but the cold caches afterward.

## Remember
Context switching is not free: more runnable threads than cores means paying to save and restore state.

## Script Overview
- **Hook:** "A CPU runs only as many things as it has cores, so how do hundreds of threads run?"
  - Show: Face-to-camera, then a terminal listing many threads with top -H.
- **Point 1:** "The kernel pauses a thread, saves its registers, and loads another thread's."
  - Show: The Diagram: walk through steps 1 to 3.
- **Point 2:** "The direct cost is microseconds, but cold caches and the TLB make it worse."
  - Show: Text overlay: ns for a call vs microseconds for a switch.
- **Point 3:** "Switching processes costs more than threads because the address space changes."
  - Show: Diagram with a text overlay: different address space means TLB flush.
- **Example:** "Node serves many connections on one thread, so cluster workers should match core count."
  - Show: The cluster code block in the Example section.
- **Takeaway:** "Context switching is not free: more runnable threads than cores means paying to save and restore state."
  - Show: Text overlay of the Remember line.
