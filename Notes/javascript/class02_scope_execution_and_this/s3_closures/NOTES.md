# Closures

## 1. What
A closure = a function + the lexical environment it was created in.
It keeps access to outer variables even after the outer function has returned.

```js
function counter() {
  let n = 0;
  return () => ++n;
}
const c = counter();
c(); c(); // 1, 2
```

## 2. Uses
- Private state (`balance` can't be touched from outside).
- Function factories: `multiplier(2)`.
- Callbacks/timers that remember data.

## 3. Key points
- Each call to the outer function creates a new, independent environment.
- Closures capture **variables**, not values: later changes are visible.
- Captured variables stay in memory while the closure is reachable (possible leaks).

## 4. Classic gotcha: loops
```js
for (var i = 0; i < 3; i++) fns.push(() => i);   // all return 3
for (let i = 0; i < 3; i++) fns.push(() => i);   // 0, 1, 2 (new i per iteration)
```
