# Two Variables Changed the Same Object

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#4)
- **Why it matters:** Shared object references cause hidden mutations, especially with config, caches, and function arguments.

## Overview
Assigning an object to a new variable does not copy it; both names point at the same object. A change through one shows up through the other.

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
- Variables hold references to objects, and assignment copies the reference.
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

## Watch Out
- A shared default-options object or in-memory cache mutated by a handler leaks changes into every later request.
- Functions that mutate their arguments cause bugs far from the call.

## Key Takeaways
- Assignment copies the reference, not the object.
- Function arguments can be mutated by the callee.
- Copy the object, or avoid mutating it.

## Remember
Assignment copies the reference, not the object, so copy it or stop mutating.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [javascript.info: object references and copying (variables pointing at one object)](https://javascript.info/object-copy) · credit: javascript.info
