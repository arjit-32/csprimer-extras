# Functional Programming

## 1. First-class Functions
Functions can be stored, passed and returned like any value.

## 2. Higher-Order Functions
A function that takes and/or returns a function (`map`, `filter`, `setTimeout`, ...).
```js
const run = (cb) => cb("Ann");
run((n) => `Hello, ${n}`);   // pass the function itself, no ()
```

## 3. Currying
`f(a, b)` becomes `f(a)(b)`. Each call fixes one argument via closure.
```js
const discount = (rate) => (price) => price * (1 - rate);
const blackFriday = discount(0.3);
[100, 200].map(blackFriday);   // [70, 140]
```
- Good for pre-configuring specialised functions.

## 4. Pure Functions
- Same input gives same output (deterministic).
- No side effects (no outside mutation, I/O, DOM, `Date.now()`, `Math.random()`).
- Easy to test and cache.

## 5. Immutability
Create new data instead of changing old data.
```js
const next = [...list, 4];          // not list.push(4)
const user2 = { ...user, age: 30 }; // not user.age = 30
```
- Spread is shallow; nested objects are still shared.

## 6. map / filter / reduce
| Method | Returns |
|---|---|
| `map(fn)` | new array, same length |
| `filter(fn)` | new array, only items where `fn` is truthy |
| `reduce(fn, init)` | single value |

- Always pass an initial value to `reduce` (empty array without one throws).

## 7. compose vs pipe
- `compose(f, g)(x)` = `f(g(x))` runs right to left.
- `pipe(f, g)(x)` = `g(f(x))` runs left to right, easier to read.
```js
const pipe = (...fns) => (x) => fns.reduce((v, f) => f(v), x);
```
- `compose` is the same with `reduceRight`.

## Gotchas
- `map/filter/reduce` do not mutate, but `sort`, `reverse`, `splice`, `push` **do** (use `toSorted`, `toReversed` or copy first).
- `arr.map(parseInt)` is a bug: `map` passes `(value, index)`, so the index becomes the radix.
