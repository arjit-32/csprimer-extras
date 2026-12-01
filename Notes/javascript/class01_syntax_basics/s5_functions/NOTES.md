# Functions

## 1. Forms
```js
function add(a, b) { return a + b; }        // declaration (hoisted)
const sub = function (a, b) { return a - b; }; // expression (not hoisted)
const mul = (a, b) => a * b;                // arrow
(function () { /* runs now */ })();         // IIFE
```
- Functions are first-class: store in variables, pass as args, return from functions.

## 2. Callbacks & higher-order functions
```js
function ask(q, yes, no) { return q ? yes() : no(); }
ask(true, () => "yes", () => "no");
```

## 3. Parameters
- Defaults: `(a, b = 2)`; rest: `(...nums)`; spread: `f(...arr)`.
- Missing args are `undefined`; extra are ignored.

## 4. Arrow vs normal
- Arrows: shorter, no own `this`/`arguments`, can't be `new`ed (see class02 `this`).
- Closures: a function remembers outer variables (see class02 closures).

## 5. Gotchas
- No `return` -> returns `undefined`.
- `return` followed by a newline returns `undefined` (automatic semicolon insertion).
- Declarations are hoisted; function expressions/arrows are not.
