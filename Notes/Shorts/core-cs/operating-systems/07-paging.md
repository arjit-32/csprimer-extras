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
- The per-process page table maps page number to frame number; the MMU combines frame and offset.
- Page table entries hold flags (present, read/write, user/kernel) to enforce protection.
- The TLB is a small CPU cache of recent translations, so most lookups skip the page table walk.

## Example
- A 1 GB buffer gets virtual pages immediately, but the OS backs only the pages you touch.
- On Unix, `fork()` shares pages copy-on-write: the child gets the same frames, and a page is copied only when someone writes to it.

## Watch Out
- Paging uses fixed blocks invisible to the program; segmentation uses variable-size logical parts. Modern x86-64 relies on paging.
- TLB misses and page size affect performance; huge pages mean fewer TLB entries.

## Key Takeaways
- Memory is chopped into fixed-size pages and frames.
- The page table maps pages to frames; the offset stays the same.
- The TLB makes the lookup fast.

## Remember
Paging chops memory into fixed blocks, and a page table says which block lives where.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Cambridge OS course: Paging slides (page number, offset, page table, frame)](https://www.cl.cam.ac.uk/teaching/2223/OpSystems/materials/07-Paging.pdf) · credit: University of Cambridge Computer Laboratory
- [OSTEP: Paging introduction chapter](https://pages.cs.wisc.edu/~remzi/OSFEP/vm-paging.pdf) · credit: Remzi and Andrea Arpaci-Dusseau, OSTEP
