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
- Stack: LIFO. A call pushes a frame, a return pops it; allocation is just moving a pointer, so it is very fast.
- Stack size is limited (often around 1 MB for threads, 8 MB for the main thread on Linux), so deep recursion can overflow it.
- Heap: allocated on request (`malloc`, `new`, an object literal in JS) and lives until freed or collected. Slower, can fragment.
- Heap data is reached through references, so sharing across functions and threads is possible.

## Example
```js
app.get('/user', (req, res) => {
  const user = { id: 1 };   // reference on the stack, object on the heap
  res.json(user);
});
```
In V8, call frames, locals and references live on the stack; objects, arrays, strings and closures live on the heap. Infinite recursion gives `RangeError: Maximum call stack size exceeded`; a global array that keeps growing gives `JavaScript heap out of memory`.

## Watch Out
- These are memory regions, not the stack/heap data structures from algorithms.
- Stack overflow (too many frames) differs from a heap leak (data kept reachable).
- Object-heavy code puts pressure on garbage collection.

## Remember
Stack is fast, automatic and temporary; heap is flexible, shared and must be cleaned up.

## Script Overview
- **Hook:** "Where does your data actually live when your code runs?"
  - Show: Face-to-camera, then the Diagram appears.
- **Point 1:** "The stack is automatic, LIFO, very fast, and small."
  - Show: The Diagram: highlight the stack region.
- **Point 2:** "The heap is flexible and shared, but slower and needs freeing or GC."
  - Show: Diagram: highlight the heap region.
- **Point 3:** "These are memory regions, not the stack and heap data structures from algorithms."
  - Show: Text overlay: memory region vs data structure.
- **Example:** "In JS, the reference sits on the stack and the object lives on the heap."
  - Show: The route handler code block with arrows to stack and heap.
- **Takeaway:** "Stack is fast, automatic and temporary; heap is flexible, shared and must be cleaned up."
  - Show: Text overlay of the Remember line.
