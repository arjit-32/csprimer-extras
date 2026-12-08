# Page Fault: What Happens When Your Data Isn't in RAM?

- **Series:** Core CS → Operating Systems (#8)
- **Why it matters:** Understand memory performance.

## Overview
A page fault is a CPU exception raised when a program accesses a virtual page with no valid mapping to physical RAM right now. It is how the OS implements lazy allocation, memory-mapped files and swapping. Most page faults are normal, not errors.

## Diagram
```text
   CPU accesses page
        |
   MMU: entry "not present" --> trap to kernel
        |
   legal access? --no--> SIGSEGV (segfault)
        |yes
   get a frame: zero-fill (first touch)
                or read from disk (swap / file)   <-- major fault
        |
   update page table
        |
   CPU retries the same instruction
```
*Handling a page fault, from trap to retry.*

## How It Works
- The MMU finds the page table entry marked "not present" (or with wrong permissions) and traps into the kernel.
- The kernel checks whether the access is legal; if not, the process gets a segmentation fault (SIGSEGV).
- If legal, the kernel gets a frame: a zeroed page (first touch), or reads data from disk (swap or file-backed page).
- It updates the page table and the CPU retries the same instruction.

## Example
- Node starts and faults in heap pages as it first touches them: minor faults.
- Memory-mapped file access, or an app swapped out under pressure, triggers major faults; latency jumps with no CPU change.
- A container near its memory limit can start swapping or reclaiming pages, so latency rises before the OOM kill.
- On Linux, `/usr/bin/time -v node app.js` shows minor and major fault counts.

## Watch Out
- Page fault vs segfault: a segfault is an illegal access that kills the process; it is what you get when the fault handler decides the access is invalid.
- Minor faults (no disk) cost around a microsecond or less; major faults (disk read) cost far more.
- Heavy swapping (thrashing) can make a server crawl.

## Remember
A page fault is the OS saying "hold on", fetching the page, then retrying your instruction.

## Script Overview
- **Hook:** "Your data isn't in RAM, so what happens when you touch it?"
  - Show: Face-to-camera, then the Diagram appears.
- **Point 1:** "The MMU finds the page unmapped and traps into the kernel."
  - Show: The Diagram: highlight the top trap step.
- **Point 2:** "If the access is legal, the kernel supplies a frame and the CPU retries."
  - Show: Diagram: trace the yes branch.
- **Point 3:** "Illegal access becomes a segfault; minor faults are cheap, major faults hit disk."
  - Show: Diagram: highlight SIGSEGV and the major fault note.
- **Example:** "Near a container memory limit, swapping causes latency spikes you can see with time -v."
  - Show: Terminal showing /usr/bin/time -v output with fault counts.
- **Takeaway:** "A page fault is the OS saying "hold on", fetching the page, then retrying your instruction."
  - Show: Text overlay of the Remember line.
