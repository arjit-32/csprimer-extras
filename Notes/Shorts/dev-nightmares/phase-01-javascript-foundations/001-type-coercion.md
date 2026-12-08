# Why `==` Betrayed Me

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#1)
- **Why it matters:** `==` silently converts types, so comparisons in validation and auth code can pass when they should not.

## Overview
`==` converts types before comparing, so unrelated-looking values can be "equal". The rules are fixed but non-obvious, and a check in validation or auth code can pass on odd input.

## How It Works
- If the types differ, `==` coerces one or both sides, usually toward numbers.
- `[] == false`: `false` becomes 0, `[]` becomes `""` and then 0, so it is true.
- `null == undefined` is a special rule, and `null == 0` is false.
- `===` never coerces.

## Example
```js
console.log("5" == 5);          // true
console.log(0 == "");           // true
console.log([] == false);       // true
console.log(null == 0);         // false
console.log("5" === 5);         // false
```
- A string becomes a number, so `"5" == 5` passes.

## Watch Out
- An ID from `req.params` (always a string) compared with a DB number can pass or fail unexpectedly.
- The one accepted use of `==` is `x == null`, which checks null or undefined.

## Key Takeaways
- `==` coerces types first, so results look random.
- `===` compares type and value with no conversion.
- Default to `===`.

## Remember
Use `===` by default, because `==` quietly converts types before it compares.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MDN: equality comparisons and sameness (loose vs strict vs Object.is, with comparison tables)](https://developer.mozilla.org/en-US/docs/Web/JavaScript/Guide/Sameness) · credit: MDN Web Docs
- [Better JS equality table (== results as a visual grid)](https://algassert.com/visualization/2014/03/27/Better-JS-Equality-Table.html) · credit: algassert.com
