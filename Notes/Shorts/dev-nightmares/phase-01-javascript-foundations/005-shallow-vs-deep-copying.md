# I Copied the Object… Didn't I?

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#5)
- **Why it matters:** Spread and Object.assign copy only the top level, so nested objects are still shared between copies.

## Overview
Spread, `Object.assign`, and `Array.slice` make shallow copies. Top-level properties are copied, but nested objects are still shared, so editing a nested field changes the original too.

## Diagram
```text
user  --> { name: "Ana", address ----+ }
                                     |
copy  --> { name: "Ana", address ----+--> { city: "Pune" }
                                         one shared object
deep  --> { name: "Ana", address ------> { city: "Pune" }
                                         separate copy
```
*Spread copies the top level; the nested address is still shared.*

## How It Works
- **Misconception:** `{ ...obj }` creates a full independent copy.
- **Reality:** spread copies strings and numbers, but only the reference for nested objects and arrays.
- `copy.address` and `user.address` are the same object.
- `structuredClone()` (Node 17+) recursively copies; it cannot clone functions and throws on them.
- `JSON.parse(JSON.stringify(x))` is a common hack, but it turns Dates into strings and drops `undefined`, functions, and more.

## Example
```js
const user = { name: "Ana", address: { city: "Pune" } };
const copy = { ...user };
copy.address.city = "Delhi";
console.log(user.address.city);   // "Delhi"

const deep = structuredClone(user);
deep.address.city = "Goa";
console.log(user.address.city);   // "Delhi"
```
The spread copy shares `address`; the `structuredClone` copy does not.

## Watch Out
- Copying a config or request payload with spread, then editing nested fields, mutates the original and can leak across requests or corrupt cached data.
- Redux-style immutable updates need spreading at every level you change.

## Remember
Spread is shallow, so use `structuredClone` or copy each level you change.

## Script Overview
- **Hook:** "You spread an object, edited a nested field, and the original changed."
  - Show: Terminal: `copy.address.city = "Delhi"` then `user.address.city` prints "Delhi".
- **Point 1:** "Spread copies one level; nested objects keep the same reference."
  - Show: The Diagram, pointing at the shared address box.
- **Point 2:** "`Object.assign` and `slice` are shallow in exactly the same way."
  - Show: Text overlay listing the three shallow methods.
- **Point 3:** "Use `structuredClone` for a true deep copy; the JSON trick breaks dates."
  - Show: Terminal running the `structuredClone` lines from the Example.
- **Example:** "Edit the clone and the original stays untouched."
  - Show: The Example code block, with the two outputs highlighted.
- **Takeaway:** "Spread is shallow, so use `structuredClone` when you need a true copy."
  - Show: Face-to-camera with the Remember line as text.
