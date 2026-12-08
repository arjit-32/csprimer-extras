# Two Variables Changed the Same Object

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#4)
- **Why it matters:** Shared object references cause hidden mutations, especially with config, caches, and function arguments.

## Overview
Assigning an object to a new variable does not copy it; both names point at the same object. A change through one shows up through the other, which causes hidden mutations far from the cause.

## Diagram
```text
const a = { count: 1 };      const b = a;

  a ----+
        |      +------------------+
        +----> | { count: 1 -> 2 }|
        |      +------------------+
  b ----+
  (b.count = 2 changes what a sees)
```
*Two variables hold one reference to a single object.*

## How It Works
- **Misconception:** assignment makes a separate copy.
- **Reality:** variables hold references to objects, and assignment copies the reference.
- Primitives (numbers, strings) are copied by value.
- Passing an object to a function passes the reference, so the function can mutate the caller's object.
- `const` stops reassigning the variable, not mutating the object.

## Example
```js
const a = { count: 1 };
const b = a;
b.count = 2;
console.log(a.count);   // 2

function reset(o) { o.count = 0; }
reset(a);
console.log(b.count);   // 0
```
Both names and the function all touch one shared object.

## Watch Out
- A shared default-options object or in-memory cache mutated by a handler leaks changes into every later request.
- Functions that mutate their arguments cause bugs far from where they were called.
- If you need your own object, copy it, or avoid mutating.

## Remember
Assignment copies the reference, not the object, so copy it or stop mutating.

## Script Overview
- **Hook:** "You changed a new variable, and the original changed too. Why?"
  - Show: Terminal: `b.count = 2` then `a.count` prints 2.
- **Point 1:** "Assignment copies the reference, not the object."
  - Show: The Diagram, with both arrows pointing at one box.
- **Point 2:** "Functions get the same reference, so they can mutate your object."
  - Show: Code: the `reset(o)` function from the Example block.
- **Point 3:** "`const` blocks reassigning the variable, not mutating the object."
  - Show: Text overlay: `const a = {}; a.x = 1` works.
- **Example:** "Set `b.count` to 2 and `a.count` follows."
  - Show: The Example code block run in a terminal.
- **Takeaway:** "Assignment copies the reference, so make a real copy or stop mutating."
  - Show: Face-to-camera with the Remember line as text.
