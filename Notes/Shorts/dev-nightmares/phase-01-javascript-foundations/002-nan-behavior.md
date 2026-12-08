# `NaN` Isn't Equal to Itself?!

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#2)
- **Why it matters:** Failed numeric parsing yields NaN, and the usual equality checks cannot detect it, so bad data slips through.

## Overview
NaN (Not-a-Number) is what failed numeric parsing returns, and it is never equal to anything, including itself. So `x === NaN` can never detect it.

## How It Works
- IEEE 754 defines NaN as unequal to everything, and `typeof NaN` is `"number"`.
- `Number.isNaN(x)` or `Object.is(x, NaN)` detect it without coercion.
- The global `isNaN()` coerces first, so `isNaN("abc")` is true.
- `includes` finds NaN; `indexOf` does not.

## Example
```js
console.log(NaN === NaN);          // false
console.log(Number.isNaN(NaN));    // true
console.log(isNaN("abc"));         // true (coerces)
console.log(Number.isNaN("abc"));  // false
console.log([NaN].includes(NaN));  // true
```
- `Number.isNaN` only says true for a real NaN.

## Watch Out
- `Number(req.query.page)` on `?page=abc` gives NaN, which flows into `skip = (page - 1) * limit` and breaks the query.
- `NaN > 0` and `NaN < 0` are both false, so range checks pass quietly.

## Key Takeaways
- NaN is the one value not equal to itself.
- Detect it with `Number.isNaN`, not `===`.
- Validate parsed input before it reaches your database.

## Remember
NaN is never equal to itself, so test it with `Number.isNaN`.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MDN: NaN reference (equality behavior and detection examples)](https://developer.mozilla.org/docs/Web/JavaScript/Reference/Global_Objects/NaN) · credit: MDN Web Docs
