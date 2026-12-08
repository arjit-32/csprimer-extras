# Memory Allocation: Where Does Your Application Memory Come From?

- **Series:** Core CS → Operating Systems (#11)
- **Why it matters:** Understand runtime memory behavior.

## Overview
Memory allocation is how a running program gets memory for data whose size or lifetime isn't known up front. Programs don't ask the OS for every small object; a runtime allocator sits in between and manages memory in bulk.

## How It Works
- The program asks its allocator (`malloc` in C, V8's heap in Node) for N bytes.
- The allocator serves it from memory it already holds; if none is left, it asks the OS with a syscall (`brk` or `mmap` on Linux).
- The OS hands out virtual pages; real RAM attaches when pages are first touched.
- Freed memory usually returns to the allocator's free lists, not immediately to the OS, which over time can cause fragmentation.

## Example
- Object literals, arrays and strings in a handler live on V8's managed heap, which grows in chunks from the OS.
- `Buffer.alloc(n)` memory is native, outside the V8 heap, so it shows in `rss` and `external`, not just `heapUsed`.
- The V8 heap limit depends on system memory; raise it with `node --max-old-space-size=4096 app.js`.
- Under load, `rss` often stays high after traffic drops, because memory is retained for reuse.

## Watch Out
- Allocation vs garbage collection: allocation gets memory; GC reclaims unreachable memory. One runtime can do both.
- High process memory after load doesn't always mean a leak; allocators keep memory around.
- Leaks and fragmentation look similar but have different causes.

## Remember
Your app rarely asks the OS directly; an allocator sits in the middle, borrowing big chunks and handing out small pieces.

## Script Overview
- **Hook:** "Where does your application's memory really come from?"
  - Show: Face-to-camera, then a terminal printing process.memoryUsage().
- **Point 1:** "An allocator sits between your app and the OS."
  - Show: Hand-drawn sketch: app, allocator, OS.
- **Point 2:** "It asks the OS for big chunks with brk or mmap and hands out small pieces."
  - Show: Text overlay: brk / mmap.
- **Point 3:** "Freed memory stays with the allocator, so RSS stays high after traffic drops."
  - Show: Terminal showing rss before and after load.
- **Example:** "V8 heap versus Buffer native memory, and raising --max-old-space-size."
  - Show: Terminal output with heapUsed and external highlighted.
- **Takeaway:** "Your app rarely asks the OS directly; an allocator sits in the middle, borrowing big chunks and handing out small pieces."
  - Show: Face-to-camera with the Remember line as text overlay.
