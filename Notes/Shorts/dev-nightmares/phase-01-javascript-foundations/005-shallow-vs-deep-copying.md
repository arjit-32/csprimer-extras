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
- Spread copies strings and numbers, but only the reference for nested objects and arrays.
- `structuredClone()` (Node 17+) copies recursively, but throws on functions.
- `JSON.parse(JSON.stringify(x))` is a common hack, but it turns Dates into strings and drops `undefined` and functions.

## Example
```js
const user = { name: "Ana", address: { city: "Pune" } };
const copy = { ...user };
copy.address.city = "Delhi";
console.log(user.address.city);   // "Delhi"

const deep = structuredClone(user);
deep.address.city = "Goa";        // user is unchanged
```

## Watch Out
- Copying a config or request payload with spread, then editing nested fields, mutates the original and can corrupt cached data.
- Immutable updates need spreading at every level you change.

## Key Takeaways
- Spread and `Object.assign` are shallow.
- Nested objects stay shared between copies.
- Use `structuredClone`, or copy each level you change.

## Remember
Spread is shallow, so use `structuredClone` or copy each level you change.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MDN glossary: shallow copy (top level copied, nested references shared)](https://developer.mozilla.org/en-US/docs/Glossary/Shallow_copy) · credit: MDN Web Docs
- [web.dev: deep-copying with structuredClone](https://web.dev/articles/structured-clone) · credit: web.dev
