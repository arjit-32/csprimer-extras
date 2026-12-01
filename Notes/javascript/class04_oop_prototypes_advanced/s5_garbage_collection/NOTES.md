# Garbage Collection

## 1. Reachability
- Engines (V8) free memory automatically; no manual free.
- A value is kept while it is **reachable** from a root (globals, the current call stack and their variables, closures still referenced).
- Unreachable = eligible for collection; *when* it happens is up to the engine.
```js
let obj = { a: 1 };
obj = null;   // object now unreachable (if nothing else points to it)
```

## 2. Mark and Sweep
1. Start from roots, mark everything reachable.
2. Sweep (free) everything unmarked.
- Handles cycles: two objects pointing at each other are freed if neither is reachable from a root.
- Reference counting (old approach) leaks cycles.

## 3. Strong vs Weak References
- Normal references, `Map`, `Set`, arrays: **strong** (keep the object alive).
- `WeakMap` / `WeakSet` / `WeakRef`: **weak** (do not keep it alive).
```js
const ref = new WeakRef(obj);
ref.deref();   // the object, or undefined if collected
```
- `FinalizationRegistry` runs a callback after an object is collected; callback timing is not guaranteed and may never run.

## 4. Common Leaks
- Global variables and forgotten caches (`Map` that only grows).
- Timers/intervals and event listeners never removed.
- Closures capturing big objects.
- Detached DOM nodes still referenced from JS.

## Gotchas
- `obj = null` does not "delete" memory; it only drops one reference.
- Never write logic that depends on GC timing or `WeakRef.deref()` returning a value; it is a cache hint only.
- `global.gc()` exists only with `node --expose-gc`.
