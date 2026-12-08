# `NaN` Isn't Equal to Itself?!

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#2)
- **Why it matters:** Failed numeric parsing yields NaN, and the usual equality checks cannot detect it, so bad data slips through.

## Overview
NaN (Not-a-Number) is what failed numeric parsing returns, and it is never equal to anything, including itself. So `x === NaN` can never detect it, and bad data slips through.

## How It Works
- **Misconception:** if a value is NaN, `value === NaN` will tell me.
- **Reality:** IEEE 754 defines NaN as unequal to everything, and `typeof NaN` is `"number"`.
- `Number.isNaN(x)` or `Object.is(x, NaN)` detect it without coercion.
- The global `isNaN()` coerces first, so `isNaN("abc")` is true.
- `includes` uses SameValueZero and finds NaN; `indexOf` uses `===` and does not.

## Example
```js
console.log(NaN === NaN);          // false
console.log(typeof NaN);           // "number"
console.log(Number.isNaN(NaN));    // true
console.log(isNaN("abc"));         // true (coerces)
console.log(Number.isNaN("abc"));  // false
console.log([NaN].includes(NaN));  // true
```
Only `Number.isNaN` and `includes` recognise a real NaN without coercion surprises.

## Watch Out
- `Number(req.query.page)` on `?page=abc` gives NaN, which flows into `skip = (page - 1) * limit` and breaks the query.
- `NaN > 0` and `NaN < 0` are both false, so range checks also pass quietly.
- Parse, then validate with `Number.isNaN` or `Number.isFinite`.

## Remember
NaN is never equal to itself, so test it with `Number.isNaN` and validate parsed input before it reaches your database.

## Script Overview
- **Hook:** "NaN is not equal to NaN. So how do you check for it?"
  - Show: Terminal: `NaN === NaN` prints false.
- **Point 1:** "IEEE 754 says NaN equals nothing, not even itself."
  - Show: Text overlay: `NaN === NaN -> false`.
- **Point 2:** "And `typeof NaN` is number, so type checks miss it."
  - Show: Terminal: `typeof NaN` prints "number".
- **Point 3:** "Use `Number.isNaN`. The global `isNaN` coerces and misleads."
  - Show: Terminal comparing `isNaN("abc")` true with `Number.isNaN("abc")` false.
- **Example:** "A bad page parameter becomes NaN and quietly breaks the skip maths."
  - Show: Text overlay of `?page=abc` and `skip = (page - 1) * limit`.
- **Takeaway:** "Test NaN with `Number.isNaN`, and validate parsed input before the database."
  - Show: Face-to-camera with the Remember line as text.
