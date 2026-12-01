# Event Loop & Task Queues

## 1. Single Thread, Host Helpers
- The engine (V8) has one **call stack**, runs one thing at a time.
- Timers, network, I/O are done by the **host** (browser Web APIs / Node libuv), not the engine.
- When the host finishes, it queues the callback. The **event loop** moves it to the stack when the stack is empty.
- Async != parallel. It means *deferred callbacks*.

## 2. Two Queues
| Queue | Examples | Priority |
|---|---|---|
| Microtask | `.then/.catch/.finally`, `queueMicrotask`, code after `await`, MutationObserver | High |
| Macrotask (task) | `setTimeout`, `setInterval`, DOM events, I/O, `setImmediate` (Node) | Low |

Node extra: `process.nextTick` runs even before promise microtasks.

## 3. Loop Order
1. Run all synchronous code.
2. Drain **all** microtasks (including ones added while draining).
3. Run **one** macrotask, then drain microtasks again.
4. Repeat (browser may render between macrotasks).

```js
console.log("A");
setTimeout(() => console.log("D"), 0);
Promise.resolve().then(() => console.log("C"));
console.log("B");
// A B C D
```

## 4. Gotchas
- `setTimeout(fn, 0)` is not immediate: it runs after the stack and microtasks are empty.
- **Microtask starvation**: endlessly queuing microtasks blocks timers and rendering.
- A long synchronous loop blocks everything (timers just wait).
- Call stack / execution context basics: each call pushes a frame, return pops it; too deep = stack overflow.

Demo: `node EventLoopDemo.js`
