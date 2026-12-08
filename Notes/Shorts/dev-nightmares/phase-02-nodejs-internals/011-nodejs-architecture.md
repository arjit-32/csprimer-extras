# Why Node.js Is So Fast

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#11)
- **Why it matters:** Knowing why Node is fast for I/O explains when to choose it and when it will struggle.

## Overview
Node handles thousands of connections on one thread because it never waits idly for I/O. It is fast at waiting, not at heavy computation.

## Diagram
```text
 clients --> +-----------------------+
 (1000s)     | Node main thread (JS) |
             |  V8 runs callbacks    |
             +----------^------------+
                        | callback queued when data is ready
             +----------+------------+
             | libuv event loop      |
             +----------^------------+
                        | epoll / kqueue / IOCP
             +----------+------------+
             | OS: sockets, disk     |
             +-----------------------+
```
*libuv watches I/O through the OS; the main thread only runs ready callbacks.*

## How It Works
- **Misconception:** Node is fast because JavaScript is fast, or because it is multithreaded.
- **Reality:** V8 JIT-compiles JavaScript to machine code, and libuv provides the event loop and non-blocking I/O.
- libuv watches sockets through the OS (epoll, kqueue, IOCP) without blocking.
- When data is ready, the callback is queued and runs on the main thread.
- Waiting for a DB or network costs no thread, so memory per connection stays low.

## Example
```js
const http = require("http");

http.createServer((req, res) => {
  res.end("hello");
}).listen(3000);   // one thread, thousands of connections
```
A single thread serves many connections because it only works when I/O is ready.

## Watch Out
- An API that mostly waits on a DB and other services scales well with little memory.
- The same server doing image processing or heavy JSON crunching slows down for everyone.

## Remember
Node is fast at waiting, not at computing.

## Script Overview
- **Hook:** "One thread serves thousands of connections. How is that even possible?"
  - Show: Face-to-camera, then the Diagram with a counter reading 1 thread.
- **Point 1:** "V8 compiles JavaScript to machine code, but speed is not the secret."
  - Show: Text overlay: V8 JIT, a small box on the Diagram.
- **Point 2:** "libuv asks the OS to watch sockets, so waiting costs no thread."
  - Show: The Diagram, tracing arrows from OS up to libuv.
- **Point 3:** "When data is ready, the callback runs on the main thread."
  - Show: The Diagram, highlighting the callback arrow.
- **Example:** "Five lines of `http.createServer` serve many connections at once."
  - Show: The Example code block in an editor, server running in a terminal.
- **Takeaway:** "Node is fast at waiting, not at computing."
  - Show: Face-to-camera with the Remember line as text.
