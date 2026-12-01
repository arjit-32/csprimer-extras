# Map, Set, WeakMap, WeakSet

## 1. Overview
| | Holds | Keys | Iterable | Refs |
|---|---|---|---|---|
| `Map` | key-value | any type | yes | strong |
| `Set` | unique values | - | yes | strong |
| `WeakMap` | key-value | objects only | no | weak on key |
| `WeakSet` | unique objects | - | no | weak |

## 2. Map
```js
const m = new Map([["a", 1]]);
m.set({ id: 1 }, "obj key").get("a");   // 1
m.size; m.has("a"); m.delete("a");
```
- Keeps insertion order; keys use SameValueZero (`NaN` equals `NaN`).
- Prefer over `{}` for dynamic keys (no prototype keys, non-string keys, `.size`).

## 3. Set
```js
const s = new Set([1, 2, 2, 3]);   // {1,2,3}
[...new Set(arr)]                  // dedupe
```
- Object values compare by reference, not content.

## 4. WeakMap / WeakSet
- Keys must be objects (or non-registered symbols); they do not stop garbage collection.
- **No** `size`, iteration or `clear`; only `get/set/has/delete` (`add/has/delete`).
- Uses: private data per object, metadata/cache tied to an object's lifetime, "already seen" marks.
```js
const meta = new WeakMap();
meta.set(el, { clicks: 0 });   // entry vanishes when `el` is unreachable
```

## Gotchas
- Setting `obj = null` only makes the entry collectable **if** nothing else references the object, and *when* is up to the engine.
- You cannot observe weak entries disappearing, by design.
- `new WeakMap().set("str", 1)` throws `TypeError`.
