# Virtual Memory: Your App Doesn't Know Where RAM Is

- **Series:** Core CS → Operating Systems (#6)
- **Why it matters:** Understand modern memory management.

## Overview
Virtual memory gives every process its own private address space that looks like one large, contiguous block. The OS and CPU map virtual addresses to physical RAM (or disk). It gives isolation, simpler programming, and lets total memory use exceed physical RAM.

## Diagram
```text
   Process A            Page tables           Physical RAM
   0x1000 ------------> A: 0x1000 -> frame 7 --> [ frame 7 ]
   Process B                                     [ frame 2 ]
   0x1000 ------------> B: 0x1000 -> frame 2 --> (same address,
                                                  different data)
```
*Same virtual address, different physical memory.*

## How It Works
- Each process uses virtual addresses; two processes can both use `0x1000` and see different data.
- The CPU's MMU translates virtual to physical addresses using page tables maintained by the OS.
- Allocation is lazy: real RAM is mapped only when a page is first touched.
- Pages not recently used can go to swap, or file-backed pages can be dropped and re-read later.

## Example
- `process.memoryUsage()` shows `rss`, the part actually resident in RAM; virtual size is often much larger.
- Reserving memory (V8 heap, `Buffer.alloc`) doesn't use RAM until pages are touched.
- In a container with a memory limit, exceeding it by RSS gets the process OOM-killed.

## Watch Out
- Virtual memory is not "disk": address translation is used even with plenty of RAM and no swap.
- Check RSS, not virtual size, for real usage.

## Key Takeaways
- Every process gets a private, contiguous-looking address space.
- The MMU and page tables map it to real RAM, lazily.
- Isolation is the headline benefit; swap is a side feature.

## Remember
Every process lives in its own imaginary address space; the OS quietly decides what is really in RAM.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Cornell CS 3410: Virtual Memory notes (address space to physical memory mapping)](https://www.cs.cornell.edu/courses/cs3410/2025fa/notes/vm.html) · credit: Cornell University, CS 3410
- [Microsoft Learn: one-level page mapping (virtual to physical)](https://learn.microsoft.com/en-us/training/modules/cmu-virtualize-memory/1-one-level-page-map) · credit: Microsoft Learn
