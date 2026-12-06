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
- Pipes: a one-way byte stream between processes (`ls | grep x`); named pipes (FIFOs) work between unrelated processes.
- Sockets: bidirectional streams; Unix domain sockets on one machine, TCP sockets across machines.
- Shared memory: processes map the same physical memory. Fastest, but needs synchronization (mutex, semaphore).
- Others: signals (`SIGTERM`), message queues and files.

## Example
```js
// parent
const child = fork('./worker.js');
child.send({ job: 42 });
child.on('message', (m) => console.log(m));
```
`cluster` and `child_process.fork` give an IPC channel (`process.send`, `process.on('message')`), a pipe or Unix domain socket carrying serialized messages.

## Watch Out
- Threads share memory directly; processes must copy data through the kernel or explicitly share memory.
- Cluster workers share the listening port but not memory, so an in-memory cache or session in one worker isn't visible to others. Use Redis or similar.
- HTTP or gRPC between services is IPC across machines.

## Remember
Processes can't share variables, so they send messages through the kernel or share a memory region on purpose.

## Script Overview
- **Hook:** "Processes are isolated, so how do they talk?"
  - Show: Face-to-camera, then the Diagram appears.
- **Point 1:** "The OS offers pipes, sockets, shared memory and signals."
  - Show: The Diagram: highlight each channel.
- **Point 2:** "Pipes and sockets copy data through the kernel; shared memory is fastest but needs locks."
  - Show: Diagram: highlight shared memory box.
- **Point 3:** "Threads share memory directly; processes don't."
  - Show: Text overlay: threads vs processes.
- **Example:** "Fork a worker and exchange messages with send and on message."
  - Show: The fork code block in the Example section.
- **Takeaway:** "Processes can't share variables, so they send messages through the kernel or share a memory region on purpose."
  - Show: Text overlay of the Remember line.
