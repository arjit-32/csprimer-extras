# Symbols, Iterators & Generators

## 1. Symbols
Unique primitive; used as collision-free property keys.
```js
Symbol("id") === Symbol("id");   // false
const user = { name: "Ann", [Symbol("id")]: 1 };
```
- Skipped by `for...in`, `Object.keys`, `JSON.stringify`.
- Found with `Object.getOwnPropertySymbols(obj)` / `Reflect.ownKeys`.
- `Symbol.for("k")` returns the same symbol from a global registry.
- Well-known symbols (`Symbol.iterator`, `Symbol.toPrimitive`, ...) customise built-in behaviour.

## 2. Iterator Protocol
- **Iterable**: has a `[Symbol.iterator]()` method returning an **iterator**.
- **Iterator**: has `next()` returning `{ value, done }`.
- `for...of`, spread, destructuring and `Array.from` all use it.
```js
const range = {
  from: 1, to: 3,
  [Symbol.iterator]() {
    let i = this.from; const to = this.to;
    return { next: () => i <= to ? { value: i++, done: false } : { value: undefined, done: true } };
  },
};
[...range];   // [1,2,3]
```

## 3. Generators
`function*` returns an iterator; `yield` pauses and resumes at the same point.
```js
function* counter() { yield 1; yield 2; return 3; }
```
- Lazy: values computed on demand, so infinite sequences are fine.
- `return` value is not included in `for...of`/spread.
- Easiest way to write an iterable: `*[Symbol.iterator]() { yield* this.items; }`.
- `gen.next(x)` sends a value in as the result of the paused `yield`.

## Gotchas
- A generator object is single-use; iterating twice gives nothing the second time.
- Plain objects are not iterable by default (`for (x of {})` throws).
- Infinite generator + spread = hang; use `break` or take a limited number.
