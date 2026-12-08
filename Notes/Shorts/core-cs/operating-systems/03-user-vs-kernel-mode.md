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
- `fs.readFile` crosses into kernel mode to read the disk.
- `JSON.stringify` is pure JS and stays in user mode.

## Watch Out
- Root is an OS permission (who may ask); kernel mode is a CPU privilege level (what code can execute). A root process still runs in user mode.
- A user-space bug crashes one process; a kernel bug can crash the machine.

## Key Takeaways
- User mode is restricted; kernel mode is fully privileged.
- Apps reach the kernel only through system calls.
- Crossing the boundary costs time, which is part of why I/O is slower than computation.

## Remember
User mode asks, kernel mode does.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Delta College OER: dual mode execution (user to kernel transition figure, CC BY-SA per the page)](https://eng.libretexts.org/Courses/Delta_College/Introduction_to_Operating_Systems/08%3A_Processes/8.09%3A_Execution_within_the_Operating_System/8.9.01%3A_Execution_within_the_Operating_System_-_Dual_Mode) · credit: Delta College / LibreTexts
- [GeeksforGeeks: user mode and kernel mode switching](https://www.geeksforgeeks.org/?p=500619) · credit: GeeksforGeeks
