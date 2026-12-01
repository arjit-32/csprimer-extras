# Performance Patterns

## 1. Debounce
Run only after calls **stop** for `delay` ms (each call resets the timer).
- Use: search box, auto-save, resize-end.
- Trailing (default) runs at the end; leading runs on the first call.
```js
function debounce(fn, delay) {
  let timer;
  return function (...args) {
    clearTimeout(timer);
    timer = setTimeout(() => fn.apply(this, args), delay);
  };
}
```

## 2. Throttle
Run at most once per `limit` ms, however often it is called.
- Use: scroll, mouse move, animation.
```js
function throttle(fn, limit) {
  let waiting = false;
  return function (...args) {
    if (waiting) return;
    fn.apply(this, args); waiting = true;
    setTimeout(() => (waiting = false), limit);
  };
}
```
- This version is leading-only; calls during the wait are dropped.

| | Debounce | Throttle |
|---|---|---|
| Fires | after quiet period | at a steady rate |
| 10 rapid calls | 1 call (at the end) | 1 call per interval |

## 3. Memoization
Cache results by arguments; only for pure functions.
```js
function memoize(fn) {
  const cache = new Map();
  return (x) => {
    if (!cache.has(x)) cache.set(x, fn(x));
    return cache.get(x);
  };
}
```
- Cache grows forever unless cleared (memory cost).
- One-argument version; for many arguments key on `JSON.stringify(args)`.

## Gotchas
- Use `Map`, not `{}`, as the cache: `"toString" in {}` is true, and object keys coerce (`1` and `"1"` collide).
- Debounce/throttle must be created **once**, not inside the event handler.
