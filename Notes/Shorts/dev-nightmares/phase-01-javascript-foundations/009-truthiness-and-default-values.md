# Zero Became "Missing"

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#9)
- **Why it matters:** `||` treats valid values like 0 and empty string as missing, which silently replaces real input with defaults.

## Overview
`value || default` replaces any falsy value, including legitimate ones like 0, an empty string, or `false`. Real input gets silently overwritten by the default.

## How It Works
- **Misconception:** `||` is a safe way to apply a default.
- **Reality:** `||` falls back for `false`, `0`, `-0`, `0n`, `""`, `null`, `undefined`, and `NaN`.
- `??` falls back only for `null` and `undefined`.
- Empty arrays and objects are truthy.
- Use `||` only when every falsy value really means missing.

## Example
```js
const port = 0;
console.log(port || 3000);   // 3000
console.log(port ?? 3000);   // 0

const name = "";
console.log(name || "anon"); // "anon"
console.log(name ?? "anon"); // ""
```
`||` discards 0 and `""`; `??` keeps them.

## Watch Out
- A discount of 0, a stock count of 0, `limit=0`, or `enabled: false` from config gets silently overwritten by a default.
- `if (!value)` checks have the same trap when 0 is legitimate.

## Remember
Use `??` for defaults, and use `||` only if every falsy value should be replaced.

## Script Overview
- **Hook:** "A user sets quantity to zero. Your app calls it missing and uses ten."
  - Show: Text overlay: `qty || 10` with input 0 and output 10.
- **Point 1:** "Double pipe replaces every falsy value: zero, empty string, false, NaN."
  - Show: Text overlay listing the falsy values.
- **Point 2:** "Double question mark replaces only null and undefined."
  - Show: Terminal: `0 ?? 3000` prints 0.
- **Point 3:** "`if (!value)` has the same trap whenever zero is valid."
  - Show: Code: `if (!limit)` with `limit=0` highlighted.
- **Example:** "Port zero becomes 3000 with `||`, but stays zero with `??`."
  - Show: The Example code block run in a terminal.
- **Takeaway:** "If zero or empty string is valid, use `??` for defaults."
  - Show: Face-to-camera with the Remember line as text.
