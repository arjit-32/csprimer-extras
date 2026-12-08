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
- The kernel saves its registers, program counter and stack pointer, then the scheduler restores the next thread's.
- Switching between processes also changes the address space, which can flush TLB entries and cool CPU caches, so it costs more than switching threads in one process.

## Example
A thread-per-request server with thousands of busy threads pays heavy switching costs. Node serves many connections on one thread with an event loop, so moving between requests is just calling the next callback. Size workers to cores:

```js
const cluster = require('cluster');
const n = require('os').availableParallelism();
if (cluster.isPrimary) for (let i = 0; i < n; i++) cluster.fork();
```

## Watch Out
- A context switch is not a function call: it involves the kernel and scheduler, typically costs microseconds, and cold caches afterward add more.
- More workers or threads than cores compete for cores and add switching overhead.

## Key Takeaways
- A context switch saves one thread's state and restores another's.
- The hidden cost is the cold cache and TLB afterward.
- More runnable threads than cores means paying that cost constantly.

## Remember
Context switching is not free: more runnable threads than cores means paying to save and restore state.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [TechTarget: What is a context switch? (save to PCB, load from PCB flow)](https://www.techtarget.com/whatis/definition/context-switch) · credit: TechTarget
- [Wikipedia: Context switch](https://www.wikipedia.com/wiki/Thread_switch) · credit: Wikipedia contributors
