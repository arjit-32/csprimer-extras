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
- The MMU finds a page table entry that is "not present" (or has wrong permissions) and traps into the kernel.
- The kernel checks whether the access is legal; if not, the process gets SIGSEGV.
- If legal, it gets a frame: a zeroed page (first touch) or data read from disk (swap or file).
- It updates the page table and the CPU retries the instruction.

## Example
```sh
/usr/bin/time -v node app.js
# Minor (reclaiming a frame) page faults: ...
# Major (requiring I/O) page faults: ...
```
- Minor faults happen as Node first touches heap pages.
- Major faults (disk reads) make latency jump with no change in CPU use.

## Watch Out
- A segfault is what you get when the handler decides the access is invalid; a normal page fault is not an error.
- Minor faults cost roughly microseconds; major faults cost far more. Heavy swapping (thrashing) makes a server crawl.

## Key Takeaways
- A page fault is a trap to the kernel, usually routine.
- Minor faults need no disk; major faults do and hurt latency.
- Only illegal accesses become segfaults.

## Remember
A page fault is the OS saying "hold on", fetching the page, then retrying your instruction.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Page Fault Flow Diagram (CPU reference through present-bit check)](https://centosjump.binghamton.edu/LessonPlans/LearnLinux/expanded/HCAW/diagrams/page-fault-flow.html) · credit: Binghamton University
- [Understanding the Linux Kernel: page fault handler flow (O'Reilly)](https://www.oreilly.com/library/view/understanding-the-linux/0596005652/ch09s04.html) · credit: Bovet and Cesati, O'Reilly
