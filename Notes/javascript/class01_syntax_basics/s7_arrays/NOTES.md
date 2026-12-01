# Arrays

## 1. Create / copy
```js
const a = ["x", "y"];
const b = [...a, "z"];     // spread (shallow copy)
const c = a.slice();       // shallow copy
```

## 2. Mutating vs non-mutating
| Mutates original | Returns new array |
|------------------|-------------------|
| `push pop shift unshift` | `map filter slice concat` |
| `splice sort reverse` | `flat`, `toSorted`, `toReversed` (Node 20+) |

## 3. Iteration helpers
```js
nums.map(n => n * 2)               // transform
nums.filter(n => n > 1)            // keep matching
nums.reduce((acc, n) => acc + n, 0) // fold to one value
nums.find(...)  nums.some(...)  nums.every(...)
nums.indexOf(2)  nums.includes(2)
```

## 4. Gotchas
- `sort()` with no comparator sorts as **strings**: `[10, 9, 1].sort()` -> `[1, 10, 9]`. Use `sort((a, b) => a - b)`.
- `sort`/`reverse` mutate and return the same array; `const r = a.reverse()` is not a copy.
- `splice(i, n, ...items)` removes/inserts in place; `slice(i, j)` doesn't mutate.
- `reduce` on an empty array without an initial value throws.
- `flat()` flattens one level; `flat(Infinity)` all.
- Copies are shallow (nested objects shared).
