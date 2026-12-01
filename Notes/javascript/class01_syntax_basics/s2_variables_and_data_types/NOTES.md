# Variables & Data Types

## 1. var / let / const
| | scope | reassign | hoisting |
|---|---|---|---|
| `var` | function | yes | hoisted, value `undefined` |
| `let` | block | yes | hoisted, in TDZ until declared |
| `const` | block | no | same as `let` |

- Prefer `const`, then `let`; avoid `var`.
- `const` stops reassignment, not mutation: `const a = []; a.push(1)` is fine.
- TDZ (Temporal Dead Zone): using `let`/`const` before its line -> `ReferenceError`.

## 2. Data types
- 7 primitives: `string, number, boolean, null, undefined, symbol, bigint` (immutable, copied by value).
- Everything else is an object (arrays, functions, Date, Map, Set...), copied by reference.
- `typeof` gives the type name.

## 3. Gotchas
- `typeof null === "object"` (historic bug); check with `x === null`.
- `typeof []` is `"object"`; use `Array.isArray`.
- `typeof` an undeclared name is `"undefined"` (no error).
- `0.1 + 0.2 !== 0.3` (IEEE 754 doubles). Fix: compare with tolerance, or `+(0.1+0.2).toFixed(2)`.
- All numbers are doubles; use `bigint` (`10n`) for big integers.

## 4. Shallow vs deep copy
- `{...obj}` / `[...arr]` copy only the top level; nested objects are shared.
- `structuredClone(obj)` makes a deep copy.

```js
const o = { a: { b: 1 } };
const s = { ...o }, d = structuredClone(o);
o.a.b = 2;  // s.a.b -> 2, d.a.b -> 1
```
