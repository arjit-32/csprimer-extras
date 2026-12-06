# User vs Kernel Mode: Your Application Has Two Worlds

- **Series:** Core CS → Operating Systems (#3)
- **Why it matters:** Understand OS protection and privileged operations.

## Overview
The CPU runs code at different privilege levels. User mode is restricted: no direct hardware access and no touching other processes' memory. Kernel mode is fully privileged. This stops a buggy or malicious app from crashing the machine or reading other apps' data.

## Diagram
```text
   +-------------------------------+
   |  USER MODE (restricted)       |
   |  Node, V8, npm packages       |
   +---------------+---------------+
          syscall  |   ^  return
                   v   |
   +---------------+---------------+
   |  KERNEL MODE (privileged)     |
   |  validates, then touches      |
   |  disk, network card, memory   |
   +-------------------------------+
```
*Apps cross into the kernel only through system calls.*

## How It Works
- Your code (Node, V8, npm packages) runs in user mode.
- Privileged instructions (disk, network card, memory mapping) fault if attempted in user mode.
- To do something privileged, the app makes a system call; the CPU switches to kernel mode at a fixed kernel entry point.
- The kernel validates the request, does the work, then returns to user mode.

## Example
- `app.listen(3000)` asks the kernel to create a socket, bind and listen.
- Each request: the kernel handles the network card and TCP, then Node reads the data via a syscall.
- `fs.readFile` crosses into kernel mode to read the disk.
- `JSON.stringify` is pure JS and stays in user mode.

## Watch Out
- Root vs kernel mode: root is an OS permission (who may ask); kernel mode is a CPU privilege level (what code can execute). A root process still runs in user mode.
- A user-space bug crashes one process; a kernel bug can crash the machine.
- Crossing into the kernel is part of why I/O is costlier than pure computation.

## Remember
User mode asks, kernel mode does.

## Script Overview
- **Hook:** "Your Express server can't read a single byte from the network on its own."
  - Show: Face-to-camera, then the Diagram appears.
- **Point 1:** "The CPU has a restricted user mode and a fully privileged kernel mode."
  - Show: The Diagram: highlight the two boxes.
- **Point 2:** "Apps ask the kernel through system calls; the CPU switches up and back."
  - Show: Diagram: trace the syscall and return arrows.
- **Point 3:** "Root is an OS permission, not kernel mode; a root process still runs in user mode."
  - Show: Text overlay: root vs kernel mode.
- **Example:** "listen and readFile enter the kernel, while JSON.stringify stays in user mode."
  - Show: Code editor with those three calls, each labelled user or kernel.
- **Takeaway:** "User mode asks, kernel mode does."
  - Show: Text overlay of the Remember line.
