# `0.1 + 0.2` Broke My Calculation

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#3)
- **Why it matters:** Money and totals computed with floats drift by tiny amounts that break equality checks and accounting.

## Overview
JavaScript numbers are binary floats, so many decimals cannot be stored exactly. Tiny errors appear when you add or compare, and they break equality checks and money totals.

## How It Works
- **Misconception:** JavaScript numbers are exact, like a calculator.
- **Reality:** numbers are IEEE 754 64-bit binary floats; 0.1 has no exact binary form, like 1/3 in decimal.
- 0.1 and 0.2 are stored as nearest approximations, and their sum is a hair above 0.3.
- This is not a JavaScript bug; most languages do the same.
- Integers are exact up to 2^53 - 1.

## Example
```js
console.log(0.1 + 0.2);            // 0.30000000000000004
console.log(0.1 + 0.2 === 0.3);    // false

// money: use integer cents
const cents = 10 + 20;             // 30
console.log(cents / 100);          // 0.3
```
Integer cents avoid the error. For non-money floats, compare `Math.abs(a - b) < Number.EPSILON` (with a suitable tolerance).

## Watch Out
- Order totals off by a cent, failed test equality checks, mismatched payment amounts.
- For big or precise values, use BigInt or a decimal library, and a DECIMAL column in the database.
- Never compare floats with `===`.

## Remember
Floats are approximations, so store money as integer minor units and never compare floats with `===`.

## Script Overview
- **Hook:** "Zero point one plus zero point two is not zero point three."
  - Show: Terminal printing `0.30000000000000004`.
- **Point 1:** "JavaScript numbers are binary floats, and 0.1 has no exact binary form."
  - Show: Text overlay: 1/3 in decimal next to 0.1 in binary.
- **Point 2:** "It is not a JavaScript bug; most languages behave the same."
  - Show: Face-to-camera with a short list of languages as overlay.
- **Example:** "Store thirty cents as an integer, add integers, divide only for display."
  - Show: The money snippet from the Example block in a terminal.
- **Takeaway:** "Store money as integer cents, and never compare floats with triple equals."
  - Show: Face-to-camera with the Remember line as text.
