# Why `==` Betrayed Me

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#1)
- **Why it matters:** `==` silently converts types, so comparisons in validation and auth code can pass when they should not.

## Overview
`==` converts types before comparing, so unrelated-looking values can be "equal". The rules are fixed but non-obvious, so results look random, and a check in validation or auth code can pass on odd input.

## How It Works
- **Misconception:** `==` is just a slightly more relaxed `===`.
- **Reality:** `==` runs the Abstract Equality algorithm. If the types differ, one or both sides are coerced, usually toward numbers.
- `[] == false`: `false` becomes 0, `[]` becomes `""` and then 0, so it is true.
- `null == undefined` is a special rule; `null == 0` is false.
- `===` never coerces.

## Example
```js
console.log("5" == 5);          // true
console.log(0 == "");           // true
console.log([] == false);       // true
console.log(null == undefined); // true
console.log(null == 0);         // false
console.log("5" === 5);         // false
```
A string becomes a number, so `"5" == 5` passes. `===` compares type and value with no conversion.

## Watch Out
- `?admin=1` compared with `== true`, or an ID from `req.params` (always a string) compared with a DB number, can pass or fail unexpectedly.
- Bugs hide until a weird input shows up.
- The one common accepted use of `==` is `x == null` to check null or undefined.

## Remember
Use `===` by default, because `==` quietly converts types before it compares.

## Script Overview
- **Hook:** "Zero equals an empty string. An empty array equals false. Is JavaScript broken?"
  - Show: Face-to-camera, then text overlay of `0 == ""` and `[] == false`, both true.
- **Point 1:** "Double equals converts types first, usually toward numbers."
  - Show: Text overlay: `[] -> "" -> 0` and `false -> 0`.
- **Point 2:** "The rules are fixed, but nobody memorizes them, so results look random."
  - Show: Terminal showing `null == undefined` true and `null == 0` false.
- **Point 3:** "Triple equals never converts anything."
  - Show: Terminal running `"5" === 5` and printing false.
- **Example:** "One string and one number pass a check that should have failed."
  - Show: The Example code block run in a terminal, line by line.
- **Takeaway:** "Use triple equals by default, because double equals quietly converts types."
  - Show: Face-to-camera with the Remember line as a text overlay.
