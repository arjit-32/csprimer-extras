# Why `this` Became `undefined`

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#8)
- **Why it matters:** `this` depends on how a function is called, so detached methods and callbacks lose their object.

## Overview
`this` is decided by how a function is called, not where it is written. Pass a method as a callback and it loses its object, so `this.something` throws.

## How It Works
- `obj.method()` sets `this` to `obj`; a plain call has no receiver.
- A plain call gives `undefined` in strict mode (classes and ES modules are strict), or the global object in sloppy mode.
- Arrow functions have no own `this`; they use the surrounding scope's.
- Fix with an arrow function or `bind`, e.g. `inc.bind(c)`.

## Example
```js
class Counter {
  count = 0;
  inc() { this.count++; }
  incArrow = () => { this.count++; };
}
const { inc, incArrow } = new Counter();
incArrow();   // works
inc();        // TypeError: Cannot read properties of undefined
```
- Destructuring detaches `inc`, so `this` is lost; the arrow property captured it.

## Watch Out
- Passing `controller.handler` straight into `app.get(...)` loses `this`, so `this.service` throws at request time.
- Arrow functions as object methods are the reverse trap: they don't see the object as `this`.

## Key Takeaways
- `this` is set by the call site, not the definition.
- Detached methods lose their object.
- Bind the method or use an arrow function for callbacks.

## Remember
`this` depends on the call site, so bind the method or use an arrow function.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [web.dev: the this keyword (call-site examples)](https://web.dev/learn/javascript/functions/this) · credit: web.dev
