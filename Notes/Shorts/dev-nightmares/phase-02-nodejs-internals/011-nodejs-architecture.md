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
- V8 compiles JavaScript to machine code, and libuv provides the event loop and non-blocking I/O.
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
- The single thread only works when I/O is ready.

## Watch Out
- An API that mostly waits on a DB and other services scales well.
- Heavy image processing or JSON crunching slows down everyone.

## Key Takeaways
- Node is fast because it does not wait, not because it is multithreaded.
- libuv watches I/O, and the main thread runs ready callbacks.
- Great for I/O-bound work, weak for CPU-bound work.

## Remember
Node is fast at waiting, not at computing.
