# `0.1 + 0.2` Broke My Calculation

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#3)
- **Why it matters:** Money and totals computed with floats drift by tiny amounts that break equality checks and accounting.

## Overview
JavaScript numbers are binary floats, so many decimals cannot be stored exactly. Tiny errors appear when you add or compare, and they break equality checks and money totals.

## How It Works
- Numbers are IEEE 754 64-bit floats; 0.1 has no exact binary form, like 1/3 in decimal.
- 0.1 and 0.2 are stored as nearest approximations, and their sum is a hair above 0.3.
- This is not a JavaScript bug; most languages do the same.
- Integers are exact up to 2^53 - 1.

## Example
```js
console.log(0.1 + 0.2);            // 0.30000000000000004
console.log(0.1 + 0.2 === 0.3);    // false

const cents = 10 + 20;             // money: integer cents
console.log(cents / 100);          // 0.3
```
- For non-money floats, compare with a tolerance, e.g. `Math.abs(a - b) < 1e-9`.

## Watch Out
- Order totals off by a cent and mismatched payment amounts.
- For precise values use BigInt or a decimal library, and a DECIMAL column in the database.

## Key Takeaways
- Floats are approximations, not exact decimals.
- Store money as integer minor units.
- Never compare floats with `===`.

## Remember
Floats are approximations, so store money as integers and never compare floats with `===`.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [freeCodeCamp: what is a floating point arithmetic problem](https://www.freecodecamp.org/news/what-is-a-floating-point-arithmetic-problem/) · credit: freeCodeCamp
