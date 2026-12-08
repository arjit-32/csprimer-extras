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
- V8 only runs JavaScript; libuv provides the event loop, async networking, timers, file operations, and a thread pool.
- It hides OS differences: epoll on Linux, kqueue on macOS and BSD, IOCP on Windows.
- Your call (e.g. `fs.readFile`) goes to libuv, which uses the thread pool, or OS async I/O for sockets.
- When done, libuv queues your callback for the event loop.

## Example
```bash
# Raise the libuv thread pool size (default 4)
UV_THREADPOOL_SIZE=8 node app.js
```
- The pool size is the one libuv knob you commonly tune.

## Watch Out
- Slow disk, crypto, or `dns.lookup` calls can fill the pool and delay unrelated operations.
- Raising `UV_THREADPOOL_SIZE` only helps if the pool really is the bottleneck.

## Key Takeaways
- V8 runs your JavaScript; libuv does the async work.
- libuv hides OS differences and owns the thread pool.
- The pool can become a bottleneck.

## Remember
V8 runs your JavaScript, and libuv does the async work.
