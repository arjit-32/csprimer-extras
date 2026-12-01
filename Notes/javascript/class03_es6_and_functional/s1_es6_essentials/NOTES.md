# ES6 Essentials

## 1. let / const
- `let`/`const` are block-scoped; `var` is function-scoped.
- `const` blocks **reassignment**, not mutation: `const a = []; a.push(1)` is fine.
- Using them before declaration throws (temporal dead zone).

## 2. Spread vs Rest
Same `...`, opposite jobs.

| Syntax | Where | Does |
|---|---|---|
| Spread | call / literal | expands values |
| Rest | parameter / destructuring | collects values |

```js
const more = [...[1, 2], 3];          // [1,2,3]
const sum = (...n) => n.reduce((a, b) => a + b, 0);
```
- Spread makes a **shallow** copy only.

## 3. Destructuring
```js
const [a, b] = [1, 2];
const { name, age: years = 0 } = { name: "Ann" };  // rename + default
```
- Defaults apply only for `undefined`, not `null`.

## 4. Arrow Functions
- Short syntax: `(a, b) => a + b`.
- No own `this` (uses the enclosing one), no own `arguments`, cannot be used with `new`.
- Do not use as object methods that need `this`.

## 5. Template Literals & Default Parameters
- `` `Hi ${name}` `` supports interpolation and multi-line strings.
- `function greet(name = "Guest")` -- default used when the argument is `undefined`.

## 6. Optional Chaining `?.`
- `user?.address?.city` returns `undefined` instead of throwing on `null`/`undefined`.
- Also `fn?.()` and `arr?.[0]`.

## 7. Nullish Coalescing `??`
- `a ?? b` uses `b` only if `a` is `null`/`undefined`.
- `||` replaces **any falsy** value (`0`, `""`, `false`), so `0 || 10` is 10 but `0 ?? 10` is 0.

## 8. Modules
```js
// ESM                              // CommonJS (Node default for .js)
export const pi = 3.14;             module.exports = { pi };
export default function greet() {}  const { pi } = require("./m");
import greet, { pi } from "./m.js";
```
- A file has many named exports, at most one default.
- Browsers: `<script type="module">`. Node uses ESM only for `.mjs` or `"type": "module"`; this repo's demos use CommonJS.

## Gotchas
- `const` object is still mutable (use `Object.freeze` for shallow freeze).
- Spread/destructuring copies are shallow.
