# Paging: How Virtual Memory Actually Works

- **Series:** Core CS → Operating Systems (#7)
- **Why it matters:** Understand how memory is divided and managed.

## Overview
Paging divides virtual memory into fixed-size pages (commonly 4 KB) and physical memory into frames of the same size. Any page can go in any frame, so memory needn't be contiguous. This avoids external fragmentation and simplifies allocation.

## Diagram
```text
   Virtual address = [ page number | offset ]
                          |            |
                          v            |
                    +------------+     |
                    | page table |     |
                    | pg -> frame|     |
                    +-----+------+     |
                          v            v
   Physical address = [ frame number | offset ]
   (TLB caches recent page -> frame lookups)
```
*A page table maps a page number to a physical frame; the offset is unchanged.*

## How It Works
- A virtual address splits into a page number and an offset within the page.
- The per-process page table maps page number to physical frame number; the MMU combines frame and offset.
- Page table entries hold flags (present, read/write, user/kernel) to enforce protection.
- The TLB is a small CPU cache of recent translations, so most lookups skip the page table walk.

## Example
- A Node heap and its Buffers are made of 4 KB pages scattered in physical RAM.
- Allocate a 1 GB buffer and the OS backs only the pages you touch.
- `child_process.fork` shares pages copy-on-write, copying only on write.
- Large memory-mapped workloads can benefit from huge pages (fewer TLB entries).

## Watch Out
- Paging vs segmentation: segmentation uses variable-size logical parts; paging uses fixed blocks invisible to the program. Modern x86-64 relies on paging.
- TLB misses and page size can affect performance.

## Remember
Paging chops memory into fixed blocks, and a page table says which block lives where.

## Script Overview
- **Hook:** "Your memory is not one block; it is thousands of 4 KB pieces."
  - Show: Face-to-camera, then the Diagram appears.
- **Point 1:** "Virtual pages map to physical frames through a per-process page table."
  - Show: The Diagram: highlight the page table box.
- **Point 2:** "An address is a page number plus an offset, and entries carry protection flags."
  - Show: Diagram: split the address bar into its two parts.
- **Point 3:** "The TLB caches recent translations so most lookups skip the table walk."
  - Show: Text overlay: TLB hit vs page table walk.
- **Example:** "A huge buffer is backed only as you touch it, and fork shares pages copy-on-write."
  - Show: Code editor with Buffer.alloc of 1 GB and rss staying low.
- **Takeaway:** "Paging chops memory into fixed blocks, and a page table says which block lives where."
  - Show: Text overlay of the Remember line.
