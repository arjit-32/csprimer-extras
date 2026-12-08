# My Variable Didn't Exist… Yet

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#6)
- **Why it matters:** Hoisting explains confusing undefined values and ReferenceErrors that show up when code runs before declarations.

## Overview
Declarations are processed before any code runs, so a variable can be used before its line. Depending on the keyword you get a silent `undefined` or a ReferenceError.

## How It Works
- **Misconception:** JavaScript runs top to bottom, so a variable can't be used before its line.
- **Reality:** `var` is hoisted and initialized to `undefined`; function declarations are hoisted with their body.
- `let` and `const` are hoisted too, but sit in the Temporal Dead Zone from the start of the scope until the declaration runs; touching them throws a ReferenceError.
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
`var` gives a silent undefined, `let` throws, and the function declaration works early.

## Watch Out
- A `const` handler or config used before its definition at module load throws at startup.
- A `var` used too early gives `undefined` silently, and the failure shows up later.
- Prefer `const` and `let` so mistakes throw instead of returning undefined.

## Remember
Hoisting doesn't move your code: declare before use, and prefer `const` and `let` so mistakes fail loudly.

## Script Overview
- **Hook:** "Same mistake, different keyword: sometimes undefined, sometimes a crash."
  - Show: Terminal showing `var` printing undefined and `let` throwing.
- **Point 1:** "JavaScript processes declarations before it runs any of your code."
  - Show: Text overlay: declarations scanned first, then execution.
- **Point 2:** "`var` is hoisted as undefined, so the bug stays silent."
  - Show: Code: `console.log(a); var a = 1;`.
- **Point 3:** "`let` and `const` sit in the temporal dead zone and throw."
  - Show: Code: `console.log(b); let b = 2;` with the ReferenceError.
- **Example:** "Log `a` and get undefined, log `b` and get a ReferenceError."
  - Show: The Example code block in a terminal.
- **Takeaway:** "Declare before use, and prefer `const` and `let` so mistakes fail loudly."
  - Show: Face-to-camera with the Remember line as text.
