# Stack Frame: What Happens When a Function Runs?

- **Series:** Core CS → Operating Systems (#10)
- **Why it matters:** Understand function calls and local variables.

## Overview
A stack frame is the block of stack memory created for one function call. It holds that call's locals, parameters, saved registers and the return address. It gives each call private state and makes nested and recursive calls work.

## Diagram
```text
   high addresses
   +-------------------+
   | main()            |
   +-------------------+
   | handler(req)      |
   |  locals, args     |
   +-------------------+
   | query()           | <-- newest frame
   |  locals, args     |
   |  return address   | <-- stack pointer
   +-------------------+
   low addresses  (return pops the top frame)
```
*Each call pushes a frame; return pops it.*

## How It Works
- On a call, the CPU pushes the return address and the function sets up a new frame by adjusting the stack pointer.
- Locals and arguments live in the frame, so each call, even to the same function, gets its own copies.
- On return, the frame is popped and execution jumps to the saved return address; its locals are gone.
- Unbounded recursion keeps pushing frames until the fixed-size stack overflows.

## Example
```js
function f(n) { return f(n + 1); } // no base case
f(0); // RangeError: Maximum call stack size exceeded
```
- An error stack trace is literally the chain of frames (`handler`, `getUser`, `query`).

## Watch Out
- The stack is the whole region; a frame is one call's slice, gone on return (heap objects it referenced may live on).
- A closure keeps captured variables alive on the heap after the frame is gone, which is why async callbacks still see them.

## Key Takeaways
- Every call pushes a frame; every return pops it.
- Locals live in the frame, so each call has its own copies.
- Too many frames means stack overflow.

## Remember
Each function call gets its own frame on the stack, created on call and destroyed on return.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Rutgers CS 419: Stack frames notes](https://people.cs.rutgers.edu/pxk/419/notes/frames.html) · credit: Paul Krzyzanowski, Rutgers University
- [Colorado State: Stack Frames (run-time stack walkthrough)](https://www.cs.colostate.edu/~fsieker/misc/runtimeStack/runtimeStack.html) · credit: Colorado State University
