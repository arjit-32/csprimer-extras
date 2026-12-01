# Operators, Conditionals & Truthy/Falsy

## 1. Conditionals
```js
if (loggedIn) {...} else {...}
const status = loggedIn ? "Active" : "Inactive";   // ternary
```
Also `switch`, `else if`.

## 2. Falsy values (everything else is truthy)
`false`, `0`, `-0`, `0n`, `""`, `null`, `undefined`, `NaN`

- Surprising truthy: `"0"`, `"false"`, `[]`, `{}`.

## 3. Short-circuit operators
| Op | Returns |
|----|---------|
| `a \|\| b` | first truthy, else last |
| `a && b` | first falsy, else last |
| `a ?? b` | `b` only if `a` is `null`/`undefined` |

```js
const name = input || "Guest";   // "" also falls back
const n = count ?? 10;           // 0 is kept
```

## 4. Equality
- `===` strict (no coercion) - use this.
- `==` coerces: `5 == "5"` true, `null == undefined` true.
- `NaN !== NaN`; use `Number.isNaN(x)`.
