# Strings

## 1. Basics
- Quotes: `"a"`, `'a'`, template `` `Hi ${name}` `` (interpolation, multi-line).
- Immutable: methods return new strings.
- `new String("x")` makes an object; avoid it, use literals.

## 2. Common methods
| Need | Code |
|------|------|
| length | `s.length` |
| contains / starts / ends | `includes`, `startsWith`, `endsWith` |
| position | `indexOf`, `lastIndexOf` (-1 if none) |
| substring | `slice(start, endExclusive)` |
| replace | `replace(a, b)` (first only), `replaceAll(a, b)` |
| case / trim | `toUpperCase()`, `toLowerCase()`, `trim()` |
| char | `s[0]`, `s.at(-1)`, `charCodeAt(0)` |
| to array | `split(" ")`, `split("")` |
| compare | `===`, `localeCompare` (0 if equal) |

## 3. Gotchas
- `s[0] = "X"` silently does nothing.
- `replace("a", "b")` with a string replaces only the first match.
- `charCodeAt` returns a UTF-16 code unit; emoji need `codePointAt`.
- `.length` counts UTF-16 units, not visible characters.
