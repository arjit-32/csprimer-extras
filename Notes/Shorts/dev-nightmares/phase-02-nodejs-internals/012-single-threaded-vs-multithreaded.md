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
- **Misconception:** Node.js is purely single-threaded.
- **Reality:** libuv's thread pool (4 threads by default) handles file system calls, `crypto.pbkdf2`, `zlib`, and `dns.lookup`.
- Network I/O uses OS-level async mechanisms.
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
Four hashes run in parallel on the pool (given enough cores), so total time is about one hash, not four.

## Watch Out
- With the default pool of 4, a fifth heavy fs or crypto task waits in line.
- Slow file or crypto work can starve unrelated operations sharing the pool.
- `UV_THREADPOOL_SIZE` can raise the pool size.

## Remember
One thread runs your JavaScript, but Node as a whole is not single-threaded.

## Script Overview
- **Hook:** "Node is single-threaded, they say. Then why do four hashes finish together?"
  - Show: Terminal running the `pbkdf2` snippet with the timer output.
- **Point 1:** "Your JavaScript runs on one thread, but libuv keeps a thread pool."
  - Show: The Diagram, top box and pool box.
- **Point 2:** "File system, crypto, zlib and `dns.lookup` all use that pool."
  - Show: Text overlay listing those four, highlighted on the Diagram.
- **Point 3:** "Network I/O skips the pool, and `worker_threads` adds real JS threads."
  - Show: The Diagram, bottom two lines.
- **Example:** "Four hashes in parallel take about as long as one."
  - Show: The Example code block and its measured time.
- **Takeaway:** "One thread runs your JavaScript, but Node as a whole is not single-threaded."
  - Show: Face-to-camera with the Remember line as text.
