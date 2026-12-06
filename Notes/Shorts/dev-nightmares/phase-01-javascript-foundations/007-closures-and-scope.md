# My Closure Remembered the Wrong Value

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#7)
- **Why it matters:** Closures capture variables, not values, which causes classic loop and callback bugs.

## Overview
A closure keeps access to the variable itself, not a snapshot of its value. In loops with `var`, every callback shares one variable and sees its final value.

## Diagram
```text
for (var i = 0; i < 3; i++) setTimeout(() => log(i))

  cb0 --+
  cb1 --+--> one shared i  (ends at 3)  --> prints 3 3 3
  cb2 --+

for (let j = 0; j < 3; j++) setTimeout(() => log(j))

  cb0 --> j = 0      cb1 --> j = 1      cb2 --> j = 2
```
*var shares one binding across callbacks; let creates one per iteration.*

## How It Works
- **Misconception:** a callback captures the value the variable had when it was created.
- **Reality:** a closure keeps the variable (its binding), so later changes are visible.
- With `var` there is one function-scoped variable for the whole loop.
- The loop finishes first, leaving `i` at 3, then the timers fire.
- `let` creates a new binding for each iteration.

## Example
```js
for (var i = 0; i < 3; i++) {
  setTimeout(() => console.log(i), 0);
}                       // 3 3 3

for (let j = 0; j < 3; j++) {
  setTimeout(() => console.log(j), 0);
}                       // 0 1 2
```
All `var` callbacks share one `i`; each `let` iteration gets its own `j`.

## Watch Out
- Loops that register event handlers, queue jobs, or fire async requests with `var` or a shared outer variable all act on the last value.
- That can send the wrong ID or process the same item repeatedly.
- Use `let` or `const` inside loops.

## Remember
A closure captures the variable, not the value, so use `let` or `const` in loops.

## Script Overview
- **Hook:** "This loop should print zero, one, two. It prints three, three, three."
  - Show: Terminal running the `var` loop and printing 3 3 3.
- **Point 1:** "A closure remembers the variable, not the value it had."
  - Show: Text overlay: variable, not snapshot.
- **Point 2:** "With `var` there is one shared `i`, and the loop ends first."
  - Show: The Diagram, top half, three callbacks into one `i`.
- **Point 3:** "`let` gives every iteration its own fresh variable."
  - Show: The Diagram, bottom half, three separate bindings.
- **Example:** "Same loop with `let` prints zero, one, two."
  - Show: The Example code block run in a terminal.
- **Takeaway:** "Closures capture variables, so use `let` or `const` in loops."
  - Show: Face-to-camera with the Remember line as text.
