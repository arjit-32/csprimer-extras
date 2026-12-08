# My Variable Didn't Exist… Yet

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#6)
- **Why it matters:** Hoisting explains confusing undefined values and ReferenceErrors that show up when code runs before declarations.

## Overview
Declarations are processed before any code runs, so a variable can be used before its line. Depending on the keyword you get a silent `undefined` or a ReferenceError.

## How It Works
- `var` is hoisted and initialized to `undefined`; function declarations are hoisted with their body.
- `let` and `const` are hoisted too, but sit in the Temporal Dead Zone until the declaration runs, so touching them throws a ReferenceError.
- Function expressions (`const f = () => {}`) follow `const` rules.

## Example
```js
console.log(a);   // undefined
var a = 1;

console.log(b);   // ReferenceError
let b = 2;

hello();          // works
function hello() { console.log("hi"); }
```

## Watch Out
- A `const` handler or config used before its definition at module load throws at startup.
- A `var` used too early gives `undefined` silently, and the failure shows up later.

## Key Takeaways
- `var` gives undefined, `let` and `const` throw, function declarations work early.
- Hoisting moves declarations, not your code or values.
- Prefer `const` and `let` so mistakes fail loudly.

## Remember
Hoisting doesn't move your code: declare before use, and prefer `const` and `let`.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [freeCodeCamp: temporal dead zone and hoisting explained](https://www.freecodecamp.org/news/javascript-temporal-dead-zone-and-hoisting-explained) · credit: freeCodeCamp
