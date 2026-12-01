# The `this` Keyword

## 1. Rule
`this` is set **by how a function is called**, not where it is defined. Exception: arrow functions use the `this` of the surrounding code.

| Call style | `this` |
|------------|--------|
| `obj.method()` | `obj` |
| `fn()` plain call | `globalThis` (sloppy) / `undefined` (strict) |
| `fn.call(o)` / `fn.apply(o)` / `fn.bind(o)` | `o` |
| `new Fn()` | the new object |
| arrow function | inherited from enclosing scope |
| top level (Node CommonJS) | `module.exports` (`{}`); browser: `window` |

## 2. Losing `this`
```js
const user = { name: "Arjit", greet() { return this.name; } };
const fn = user.greet;
fn();                  // undefined (this is no longer user)
fn.call(user);         // "Arjit"  (runs now)
fn.apply(user, [args]);// same, args as array
const b = fn.bind(user); b(); // new function, permanently bound
```
- Same loss happens when passing a method as a callback: `setTimeout(user.greet, 0)`.

## 3. Arrow functions
- Good as callbacks inside methods (keep outer `this`).
- Bad as object methods: `greet: () => this.name` uses outer `this`, not the object.
- `call/apply/bind` can't change an arrow's `this`.

## 4. Gotchas
- Strict mode/ES modules/classes: plain call gives `undefined`, so `this.name` throws `TypeError`.
- `bind` result can't be re-bound.
