# Intro & Getting Started

## 1. What Node Is
- A runtime that runs JavaScript outside the browser: **V8** (engine) + **libuv** (event loop, async I/O, thread pool) + C++ bindings + standard library.
- V8 interprets bytecode first (Ignition) and optimizes hot code into machine code.
- Good for I/O-heavy work (APIs, real-time, streaming). CPU-heavy JS blocks the single JS thread.

## 2. First Project
```bash
npm init -y          # creates package.json
node index.js        # run a file
node --watch index.js  # built-in restart on change (no nodemon needed)
```

## 3. Lifecycle
- Each file is a module with its own scope (no accidental globals).
- Process exits when there is no pending work (timers, sockets, servers, open handles).
- A server or active timer keeps it alive.

## 4. Useful Globals
| Name | Use |
|---|---|
| `process.argv` | CLI arguments |
| `process.env` | Environment variables (`node --env-file=.env app.js` loads a file) |
| `process.exitCode` | Set exit status without stopping early |

Demo: `node IntroDemo.js`
