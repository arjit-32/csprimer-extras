# The Biggest Myth About Node.js

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#12)
- **Why it matters:** "Node is single-threaded" is half true, and the missing half explains thread pool bottlenecks.

## Overview
Your JavaScript runs on one main thread, but Node itself uses more threads. Missing this explains thread pool bottlenecks.

## Diagram
```text
 Main thread: runs YOUR JavaScript and all callbacks
     |
     | fs, crypto.pbkdf2, zlib, dns.lookup
     v
 +--------------------------------------------+
 | libuv thread pool (4 threads by default)   |
 | [T1] [T2] [T3] [T4]    5th task waits...   |
 +--------------------------------------------+

 Network I/O  --> OS async (epoll etc.), no pool thread
 worker_threads --> extra JS threads you start yourself
```
*Only your JavaScript is single-threaded; Node also runs a thread pool.*

## How It Works
- libuv's thread pool (4 threads by default) handles file system calls, `crypto.pbkdf2`, `zlib`, and `dns.lookup`.
- Network I/O uses OS-level async mechanisms, not pool threads.
- `worker_threads` runs JS in additional threads.
- Callbacks still run on the single main JS thread.

## Example
```js
const crypto = require("crypto");
console.time("4 hashes");
let done = 0;
for (let i = 0; i < 4; i++) {
  crypto.pbkdf2("pw", "salt", 1_000_000, 64, "sha512", () => {
    if (++done === 4) console.timeEnd("4 hashes");
  });
}
```
- Four hashes run in parallel on the pool (given enough cores), so total time is about one hash.

## Watch Out
- A fifth heavy fs or crypto task waits in line, and can starve unrelated work sharing the pool.
- `UV_THREADPOOL_SIZE` can raise the pool size.

## Key Takeaways
- Your JavaScript is single-threaded; Node is not.
- A libuv pool of 4 threads handles fs, crypto, zlib, and dns.lookup.
- A full pool makes unrelated work wait.

## Remember
One thread runs your JavaScript, but Node as a whole is not single-threaded.
