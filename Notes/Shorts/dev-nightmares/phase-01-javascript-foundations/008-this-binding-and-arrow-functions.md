# Why `this` Became `undefined`

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#8)
- **Why it matters:** `this` depends on how a function is called, so detached methods and callbacks lose their object.

## Overview
`this` is decided by how a function is called, not where it is written. Pass a method as a callback and it loses its object, so `this.something` throws.

## How It Works
- **Misconception:** `this` always refers to the object the method belongs to.
- **Reality:** `obj.method()` sets `this` to `obj`; a plain call has no receiver.
- A plain call gives `undefined` in strict mode (classes and ES modules are strict) or the global object in sloppy mode.
- Arrow functions have no own `this`; they use the surrounding scope's.
- Fix with an arrow function or `bind`, e.g. `inc.bind(c)`.

## Example
```js
class Counter {
  count = 0;
  inc() { this.count++; }
  incArrow = () => { this.count++; };
}
const c = new Counter();
const { inc, incArrow } = c;
incArrow();   // works
inc();        // TypeError: Cannot read properties of undefined
```
Destructuring detaches `inc` so `this` is lost; the arrow property captured `this` from the constructor.

## Watch Out
- Passing `controller.handler` straight into `app.get(...)` or an event listener loses `this`, so `this.service` throws at request time.
- Arrow functions as object methods are the reverse trap: they won't see the object as `this`.

## Remember
`this` depends on the call site, so bind the method or use an arrow function for callbacks.

## Script Overview
- **Hook:** "You passed a method as a callback and `this` turned undefined."
  - Show: Terminal showing the TypeError from calling the detached `inc()`.
- **Point 1:** "`this` depends on how a function is called, not where it is written."
  - Show: Code: `obj.method()` versus `const m = obj.method; m()`.
- **Point 2:** "A plain call has no object in front, so `this` is undefined in strict code."
  - Show: Text overlay: classes and ES modules are strict.
- **Point 3:** "Arrow functions have no `this`; they borrow it from the outer scope."
  - Show: Code: the `incArrow` property from the Example block.
- **Example:** "Destructure `inc` and it throws; the arrow version still works."
  - Show: The Example code block run in a terminal.
- **Takeaway:** "Lose the object and you lose `this`, so bind it or use an arrow."
  - Show: Face-to-camera with the Remember line as text.
