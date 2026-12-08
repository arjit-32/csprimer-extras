# Stack vs Heap: Where Does Your Data Live?

- **Series:** Core CS → Operating Systems (#9)
- **Why it matters:** Understand runtime memory organization.

## Overview
The stack and heap are two regions of a process's memory. The stack holds function call data (locals, return addresses) and is managed automatically. The heap holds data that must outlive a call or has unknown size at compile time, and is managed manually or by a garbage collector.

## Diagram
```text
   high addresses
   +---------------------+
   | STACK  (grows down) |  frames, locals, return addresses
   |          |          |
   |          v          |
   |                     |
   |          ^          |
   |          |          |
   | HEAP   (grows up)   |  objects, arrays, closures
   +---------------------+
   | code / static data  |
   +---------------------+
   low addresses
```
*Simplified process memory layout; exact growth directions vary by platform.*

## How It Works
- Stack: LIFO. A call pushes a frame, a return pops it; allocation just moves a pointer, so it is very fast.
- Stack size is limited (often around 8 MB for the main thread on Linux, less for other threads), so deep recursion overflows it.
- Heap: allocated on request (`malloc`, `new`, an object literal in JS) and lives until freed or collected. Slower and can fragment.
- Heap data is reached through references, so it can be shared across functions and threads.

## Example
```js
app.get('/user', (req, res) => {
  const user = { id: 1 };   // reference on the stack, object on the heap
  res.json(user);
});
```
- Infinite recursion gives `RangeError: Maximum call stack size exceeded`.
- A global array that keeps growing gives `JavaScript heap out of memory`.

## Watch Out
- These are memory regions, not the stack and heap data structures from algorithms.
- Stack overflow (too many frames) is a different failure from a heap leak (data kept reachable).

## Key Takeaways
- Stack: fast, automatic, temporary.
- Heap: flexible, shared, must be freed or collected.
- Recursion blows the stack; leaks blow the heap.

## Remember
Stack is fast, automatic and temporary; heap is flexible, shared and must be cleaned up.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Process Memory Layout Diagram (text, data, heap, stack)](https://centosjump.binghamton.edu/LessonPlans/LearnLinux/expanded/HCAW/diagrams/process-memory-layout.html) · credit: Binghamton University
- [Illinois CS 225: Stack and Heap Memory](https://courses.grainger.illinois.edu/cs225/fa2023/resources/stack-heap) · credit: University of Illinois, CS 225
