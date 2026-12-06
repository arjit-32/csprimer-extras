# The Secret Engine Behind Node.js

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#16)
- **Why it matters:** libuv explains where Node's async behavior actually comes from and why the thread pool can become a bottleneck.

## Overview
Node's async behaviour does not come from V8 or JavaScript. It comes from libuv, a C library that does the actual asynchronous work.

## Diagram
```text
 your JS:  fs.readFile(...)
              |
              v
 +-----------------------------+
 | Node core (C++ bindings)    |
 +--------------+--------------+
                v
 +-----------------------------+
 | libuv                       |
 |  event loop | timers        |
 |  thread pool -> file, dns   |
 |  OS async   -> sockets      |
 +--------------+--------------+
                v   callback queued
 your JS callback runs on the main thread
```
*V8 runs the JavaScript; libuv does the asynchronous work.*

## How It Works
- **Misconception:** Node's async magic comes from V8 or JavaScript itself.
- **Reality:** V8 only runs JavaScript; libuv provides the event loop, async networking, timers, file system operations, child processes, and a thread pool.
- It hides OS differences: epoll on Linux, kqueue on macOS and BSD, IOCP on Windows.
- Your JS calls an API like `fs.readFile`, Node passes it to libuv, which uses the thread pool (or OS async I/O for sockets).
- When done, libuv queues your callback for the event loop.

## Example
```bash
# Raise the libuv thread pool size (default 4)
UV_THREADPOOL_SIZE=8 node app.js
```
The pool size is the one libuv knob you commonly tune.

## Watch Out
- Slow disk, crypto, or `dns.lookup` calls can fill the pool and delay unrelated operations.
- Raising `UV_THREADPOOL_SIZE` helps only if the bottleneck really is the pool.

## Remember
V8 runs your JavaScript, and libuv does the async work.

## Script Overview
- **Hook:** "Where does Node's async magic actually come from? Not JavaScript."
  - Show: Face-to-camera, then the Diagram appearing.
- **Point 1:** "V8 only runs JavaScript; libuv provides the loop, timers and I/O."
  - Show: The Diagram, highlighting the libuv box.
- **Point 2:** "It hides OS differences: epoll, kqueue and IOCP."
  - Show: Text overlay: Linux, macOS, Windows, one API.
- **Point 3:** "File work goes to the thread pool, which defaults to four threads."
  - Show: The Diagram, the thread pool line.
- **Example:** "One environment variable raises the pool size."
  - Show: Terminal: `UV_THREADPOOL_SIZE=8 node app.js`.
- **Takeaway:** "V8 runs your JavaScript, and libuv does the async work."
  - Show: Face-to-camera with the Remember line as text.
