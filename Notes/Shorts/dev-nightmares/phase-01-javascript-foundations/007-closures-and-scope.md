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
- A closure keeps the variable (its binding), so later changes are visible.
- `var` is one function-scoped variable for the whole loop.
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

## Watch Out
- Loops that register handlers, queue jobs, or fire async requests with `var` all act on the last value.
- That can send the wrong ID or process the same item repeatedly.

## Key Takeaways
- Closures capture the variable, not its value.
- `var` shares one binding; `let` makes one per iteration.
- Use `let` or `const` in loops.

## Remember
A closure captures the variable, not the value, so use `let` or `const` in loops.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [freeCodeCamp: for loops and timeouts in JavaScript (var vs let walkthrough)](https://www.freecodecamp.org/news/thrown-for-a-loop-understanding-for-loops-and-timeouts-in-javascript-558d8255d8a4/) · credit: freeCodeCamp
