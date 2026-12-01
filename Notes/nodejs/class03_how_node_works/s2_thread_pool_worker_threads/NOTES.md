# Thread Pool & Worker Threads

## 1. Where Work Runs
| Work | Runs on |
|---|---|
| Your JavaScript | main thread (one) |
| Network I/O (`http`, `net`) | OS kernel (epoll/kqueue/IOCP), no pool |
| `fs`, `dns.lookup`, `crypto` (pbkdf2, scrypt), `zlib` | **libuv thread pool** (default 4 threads) |
| Your own CPU-heavy JS | blocks the main thread unless moved to a **worker** |

## 2. Thread Pool
- Size via `UV_THREADPOOL_SIZE` (set before the process starts, e.g. `UV_THREADPOOL_SIZE=8 node app.js`).
- 5 simultaneous `pbkdf2` calls with 4 threads: 4 finish together, the 5th waits in the queue.

## 3. worker_threads
- Real parallel JS: each worker has its own V8 instance and event loop, in the same process.
- Talk with `postMessage` / `on("message")`; can share memory with `SharedArrayBuffer`.
- Use for custom CPU work (parsing, image processing). Built-in crypto/zlib already use the pool.

```js
const { Worker, isMainThread, parentPort } = require("node:worker_threads");
if (isMainThread) new Worker(__filename).on("message", console.log);
else parentPort.postMessage(42);
```

Demo: `node ThreadPoolDemo.js` (timings vary by CPU; pool part needs several free cores)
