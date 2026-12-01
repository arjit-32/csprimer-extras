# Type Conversion (Coercion)

## 1. Implicit
| Expression | Result | Why |
|------------|--------|-----|
| `"3" + 2` | `"32"` | `+` with a string concatenates |
| `"4" - 2`, `"4" * 2` | `2`, `8` | other math ops convert to number |
| `5 == "5"` | `true` | `==` coerces |
| `[] + {}` | `"[object Object]"` | both to strings |
| `true + 1` | `2` | boolean to number |

- Prefer `===`.

## 2. Explicit
```js
String(89)  (90).toString()
Number("5")  Number("Hello") // NaN
parseInt("100.30")  // 100 (stops at first invalid char)
parseFloat("100.30") // 100.3
Boolean(1)  !!"hello"
```

## 3. Gotchas
- `Number("")` is `0`, `Number(null)` is `0`, `Number(undefined)` is `NaN`.
- `parseInt("12px")` is `12`, `Number("12px")` is `NaN`.
- `parseInt(x, 10)`: always pass the radix.
- `toFixed(n)` returns a **string**: `(100).toFixed(2)` is `"100.00"`; wrap with `Number()`/`+` to get a number.
- `typeof NaN` is `"number"`.
