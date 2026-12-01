# EventEmitter

## 1. The Pattern
- `events` gives publish/subscribe: `on` (listen), `emit` (fire), `once` (listen one time), `off` (remove).
- Streams, `http` servers and sockets are all EventEmitters.
- Listeners run **synchronously**, in the order they were added, when `emit` is called.

```js
const EventEmitter = require("node:events");
class ChatRoom extends EventEmitter {}
const room = new ChatRoom();
room.on("join", (name) => console.log(name, "joined"));
room.emit("join", "Arjit");
```

## 2. Gotchas
- `emit("error")` with **no** `error` listener throws and crashes the process. Always add one.
- `emit` returns `true` if anyone listened, `false` otherwise.
- Forgetting `off` on long-lived emitters leaks memory (Node warns after 10 listeners per event).
- Arrow functions in listeners do not get `this` = emitter; use `function` if you need it.

Demo: `node EventEmitterDemo.js`
