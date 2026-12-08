# Zero Became "Missing"

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#9)
- **Why it matters:** `||` treats valid values like 0 and empty string as missing, which silently replaces real input with defaults.

## Overview
`value || default` replaces any falsy value, including legitimate ones like 0, an empty string, or `false`. Real input gets silently overwritten by the default.

## How It Works
- `||` falls back for `false`, `0`, `-0`, `0n`, `""`, `null`, `undefined`, and `NaN`.
- `??` falls back only for `null` and `undefined`.
- Empty arrays and objects are truthy.

## Example
```js
const port = 0;
console.log(port || 3000);   // 3000
console.log(port ?? 3000);   // 0

const name = "";
console.log(name || "anon"); // "anon"
console.log(name ?? "anon"); // ""
```
- `||` discards 0 and `""`; `??` keeps them.

## Watch Out
- A discount of 0, `limit=0`, or `enabled: false` from config gets silently overwritten by a default.
- `if (!value)` has the same trap when 0 is legitimate.

## Key Takeaways
- `||` replaces every falsy value.
- `??` replaces only null and undefined.
- Use `??` for defaults.

## Remember
Use `??` for defaults, and `||` only if every falsy value should be replaced.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [V8 blog: nullish coalescing (?? vs || with examples)](https://v8.dev/features/nullish-coalescing) · credit: V8 team
- [MDN: nullish coalescing operator](https://developer.mozilla.org/en-US/docs/Web/JavaScript/Reference/Operators/nullish_coalescing) · credit: MDN Web Docs
