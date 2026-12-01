# Execution Context, Hoisting & Call Stack

## 1. Execution context (EC)
Environment where code runs. Holds: variables/functions, scope chain, `this`.
- **Global EC**: created when the script starts.
- **Function EC**: created on every function call, destroyed when it returns.

## 2. Two phases per EC
| Phase | What happens |
|-------|--------------|
| Creation | `var` -> `undefined`; `let`/`const` -> in TDZ; function declarations stored whole; `this` set |
| Execution | run line by line, assign values, call functions |

## 3. Hoisting
- Declarations are processed before code runs (code isn't literally moved).
- Hoisting by kind:

| Declaration | Before its line |
|-------------|-----------------|
| `var x` | `undefined` |
| `let` / `const` | `ReferenceError` (TDZ) |
| `function f(){}` | fully usable |
| `var f = function(){}` / arrow | `undefined`, so calling it -> `TypeError` |

```js
console.log(x); // undefined
var x = 5;
```

## 4. Call stack
- Single-threaded: one thing runs at a time.
- Call -> push new EC; return -> pop. Engine runs the top one.
- Too many nested calls -> `RangeError: Maximum call stack size exceeded`.
- Async callbacks wait outside the stack: see class05 (event loop).

## 5. Gotchas
- Function declarations win over `var` of the same name at creation, but a later `var f = ...` assignment overwrites it.
- Duplicate `var` is allowed; duplicate `let` is a SyntaxError.
