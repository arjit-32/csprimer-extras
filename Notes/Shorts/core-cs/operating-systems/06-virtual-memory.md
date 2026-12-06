# Virtual Memory: Your App Doesn't Know Where RAM Is

- **Series:** Core CS → Operating Systems (#6)
- **Why it matters:** Understand modern memory management.

## Overview
Virtual memory gives every process its own private address space that looks like one large, contiguous block. The OS and CPU map virtual addresses to physical RAM (or disk). It gives isolation, simpler programming, and lets total memory use exceed physical RAM.

## How It Works
- Each process uses virtual addresses; two processes can both use `0x1000` and see different data.
- The CPU's MMU translates virtual to physical addresses using page tables maintained by the OS.
- Allocation is lazy: real RAM is mapped only when a page is first touched.
- Pages not recently used can go to swap, or for file-backed pages be dropped and re-read later.

## Example
- Each Node process has its own address space; a bug in one worker can't overwrite another's memory.
- `process.memoryUsage()` shows `rss` (resident, actually in RAM); virtual size is often much larger.
- Reserving memory (V8 heap, `Buffer.alloc`) doesn't use RAM until pages are touched.
- In a container with a memory limit, exceeding it by RSS gets the process OOM-killed.

## Watch Out
- Virtual memory is not "disk": swap is one part; the address translation layer is used even with plenty of RAM and no swap.
- Virtual vs resident numbers differ, so check RSS, not virtual size, for real usage.

## Remember
Every process lives in its own imaginary address space; the OS quietly decides what is really in RAM.

## Script Overview
- **Hook:** "Your app has no idea where its memory physically is."
  - Show: Face-to-camera, then a terminal printing process.memoryUsage().
- **Point 1:** "Each process gets a private address space that looks contiguous."
  - Show: Text overlay: two processes both using 0x1000 with different data.
- **Point 2:** "The MMU translates virtual addresses to physical ones using page tables."
  - Show: Hand-drawn sketch: virtual address, MMU, RAM.
- **Point 3:** "Memory is lazy: RAM is attached only on first touch."
  - Show: Terminal comparing rss with virtual size.
- **Example:** "Node's rss versus virtual size, and an OOM kill at a container limit."
  - Show: Terminal output of process.memoryUsage() with rss highlighted.
- **Takeaway:** "Every process lives in its own imaginary address space; the OS quietly decides what is really in RAM."
  - Show: Face-to-camera with the Remember line as text overlay.
