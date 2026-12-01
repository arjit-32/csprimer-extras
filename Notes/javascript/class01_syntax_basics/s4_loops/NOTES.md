# Loops

## 1. Kinds
```js
for (let i = 0; i < 3; i++) {...}          // classic
for (const v of [1, 2, 3]) {...}           // values of an iterable
for (const k in {a: 1, b: 2}) {...}        // keys of an object
while (cond) {...}   do {...} while (cond);
```
- `break` exits, `continue` skips to next iteration.

## 2. Which one?
| Loop | Iterates | Use for |
|------|----------|---------|
| `for...of` | values | arrays, strings, Map, Set |
| `for...in` | enumerable keys (incl. inherited) | plain objects |

## 3. Gotchas
- Don't use `for...in` on arrays: gives string indices and may include extra keys.
- Plain objects are not iterable: `for (x of {})` throws. Use `Object.entries(obj)`.
- `let` in a `for` gives each iteration its own `i`; `var` shares one (see closures notes).
- `forEach` can't `break`; use `for...of`.
