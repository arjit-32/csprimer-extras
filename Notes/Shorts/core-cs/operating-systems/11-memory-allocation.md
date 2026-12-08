# Memory Allocation: Where Does Your Application Memory Come From?

- **Series:** Core CS → Operating Systems (#11)
- **Why it matters:** Understand runtime memory behavior.

## Overview
Memory allocation is how a running program gets memory for data whose size or lifetime isn't known up front. Programs don't ask the OS for every small object; a runtime allocator sits in between and manages memory in bulk.

## Diagram
```text
   your code --malloc(n)--> allocator --(if out of memory)--> OS
                            free lists   brk / mmap syscall   pages
        free() returns memory to the allocator, not to the OS
```
*The allocator sits between your program and the OS.*

## How It Works
- The program asks its allocator (`malloc` in C, V8's heap in Node) for N bytes.
- The allocator serves it from memory it already holds; if none is left, it asks the OS with a syscall (`brk` or `mmap` on Linux).
- The OS hands out virtual pages; real RAM attaches when pages are first touched.
- Freed memory usually goes back to the allocator's free lists, not immediately to the OS, which over time can cause fragmentation.

## Example
- `Buffer.alloc(n)` memory is native, outside the V8 heap, so it shows in `rss` and `external`, not just `heapUsed`.
- Raise the V8 heap limit with `node --max-old-space-size=4096 app.js`.
- Under load, `rss` often stays high after traffic drops because memory is retained for reuse.

## Watch Out
- Allocation gets memory; garbage collection reclaims unreachable memory. One runtime can do both.
- High memory after load doesn't always mean a leak: allocators keep memory around.

## Key Takeaways
- An allocator sits between your program and the OS.
- It borrows big chunks and hands out small pieces.
- Freed memory is kept for reuse, so RSS may not drop.

## Remember
Your app rarely asks the OS directly; an allocator sits in the middle, borrowing big chunks and handing out small pieces.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [glibc wiki: Malloc internals (arenas, heaps, chunks)](https://sourceware.org/glibc/wiki/MallocInternals) · credit: GNU C Library project (sourceware.org)
- [Understanding the Linux Kernel: Managing the Heap (brk)](https://oreilly.com/library/view/understanding-the-linux/0596002130/ch08s06.html) · credit: Bovet and Cesati, O'Reilly
