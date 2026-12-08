# IPC: How Processes Talk to Each Other

- **Series:** Core CS → Operating Systems (#17)
- **Why it matters:** Understand communication between independent processes.

## Overview
Inter-Process Communication (IPC) is the set of mechanisms the OS provides so isolated processes can exchange data and signals. Processes have separate address spaces, so they can't just read each other's variables.

## Diagram
```text
   Process A                                Process B
   +--------+   pipe / socket (via kernel)  +--------+
   |  data  | ----------------------------> |  copy  |
   +--------+   signals, message queues     +--------+
        \                                     /
         \    +-----------------------+      /
          +-->|    shared memory      |<----+
              | (fast, needs locks)   |
              +-----------------------+
```
*Processes exchange messages through the kernel or share memory.*

## How It Works
- Pipes: a one-way byte stream (`ls | grep x`); named pipes (FIFOs) work between unrelated processes.
- Sockets: bidirectional streams; Unix domain sockets on one machine, TCP across machines.
- Shared memory: processes map the same physical memory. Fastest, but needs synchronization (mutex, semaphore).
- Others: signals (`SIGTERM`), message queues and files.

## Example
```js
const { fork } = require('child_process');
const child = fork('./worker.js');
child.send({ job: 42 });
child.on('message', (m) => console.log(m));
```
- `fork` and `cluster` give an IPC channel (`process.send`, `process.on('message')`) carrying serialized messages.

## Watch Out
- Cluster workers share the listening port but not memory, so an in-memory cache or session in one worker isn't visible to others. Use Redis or similar.
- HTTP or gRPC between services is IPC across machines.

## Key Takeaways
- Isolated processes need the kernel's help to communicate.
- Pipes and sockets copy messages; shared memory is fastest but needs locks.
- Don't keep shared state in one worker's memory.

## Remember
Processes can't share variables, so they send messages through the kernel or share a memory region on purpose.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [ByteByteGo: How do processes talk to each other on Linux?](https://bytebytego.com/guides/how-do-processes-talk-to-each-other-on-linux/) · credit: ByteByteGo
- [UCLA CS 111: Inter-Process Communication reading](https://web.cs.ucla.edu/classes/spring23/cs111/readings/ipc.html) · credit: UCLA CS 111
