# Scope & Lexical Environment

## 1. Scope types
| Scope | Created by | `var` | `let`/`const` |
|-------|-----------|-------|---------------|
| Global | outside any function | global | script-level |
| Function | function body | confined | confined |
| Block | `{ }` (if, for...) | ignores block | confined |

## 2. Lexical (static) scope
A function's variables are decided by **where it is written**, not where it is called.

```js
const role = "Global";
function outer() {
  const role = "Local";
  return () => role;
}
outer()();  // "Local"
```

## 3. Scope chain
- Each EC has a lexical environment: its own variables + a link to the outer one.
- Lookup: current scope -> outer -> ... -> global. Not found -> `ReferenceError`.
- Scope is fixed at write time; the environment objects are created at run time.

## 4. Shadowing
- An inner variable with the same name hides the outer one; it doesn't overwrite it.
- `let x` in a block shadows an outer `var x`; reverse (`var` redeclaring a `let` in same scope) is a SyntaxError.

## 5. Gotchas
- Assigning to an undeclared name in sloppy mode creates a global; strict mode throws.
- Scope lookup never goes through the caller (that's dynamic scope, which JS doesn't have).
