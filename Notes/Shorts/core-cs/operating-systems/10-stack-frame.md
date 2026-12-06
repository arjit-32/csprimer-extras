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
- Locals and arguments live inside the frame, so each call, even to the same function, gets its own copies.
- On return, the frame is popped and execution jumps to the saved return address; its locals are gone.
- Frames pile up for nested calls; unbounded recursion overflows the fixed-size stack.

## Example
```js
function f(n) { return f(n + 1); } // no base case
app.get('/boom', (req, res) => res.send(f(0))); // RangeError
```
Gives `RangeError: Maximum call stack size exceeded`. The error stack trace is literally the chain of frames (`handler`, `getUser`, `query`).

## Watch Out
- Stack vs frame: the stack is the whole region; a frame is one call's slice, gone on return, though heap objects it referenced may live on.
- A closure keeps variables alive on the heap after the frame is gone, which is why async callbacks still see them.

## Remember
Each function call gets its own frame on the stack, created on call and destroyed on return.

## Script Overview
- **Hook:** "What actually happens in memory when a function runs?"
  - Show: Face-to-camera, then the Diagram appears.
- **Point 1:** "Each call gets its own frame holding locals, arguments and a return address."
  - Show: The Diagram: highlight the top frame.
- **Point 2:** "Return pops the frame and jumps back; the locals vanish."
  - Show: Diagram: cross out the top frame.
- **Point 3:** "Too many nested frames overflow the stack; closures outlive frames via the heap."
  - Show: Text overlay: RangeError message.
- **Example:** "Recursion with no base case throws a RangeError."
  - Show: The f(n + 1) code block, then the error in a terminal.
- **Takeaway:** "Each function call gets its own frame on the stack, created on call and destroyed on return."
  - Show: Text overlay of the Remember line.
