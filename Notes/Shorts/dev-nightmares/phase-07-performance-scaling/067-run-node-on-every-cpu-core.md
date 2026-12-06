# Run Node on Every CPU Core

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#67)
- **Why it matters:** One Node process uses one core for JavaScript; the rest of the machine sits idle.

## Overview
A Node process runs your JavaScript on one thread, so it uses roughly one core. On an 8-core server, the other cores sit idle unless you run more processes.

## Diagram
```text
            +------------------+
            |  primary (fork)  |   port 3000
            +--+------+------+-+
               |      |      |
          +----v-+ +--v---+ +v-----+
          |  W1  | |  W2  | |  W3  |  ... one per core
          | core1| | core2| | core3|
          +------+ +------+ +------+
 workers share the port, not memory: keep state outside
```
*cluster forks one worker per core, all listening on one port.*

## How It Works
- Misconception: Node on an 8-core server uses 8 cores.
- Reality: one process equals about one core for JS; use multiple processes to use more.
- The `cluster` module forks workers sharing one server port; the primary distributes connections (round-robin on most platforms).
- PM2 does the same, and containers or orchestrators can run several instances instead.
- Workers have separate memory, so in-memory state (caches, sessions) is not shared. This differs from `worker_threads`, which handle CPU-heavy tasks inside one process.

## Example
```js
const cluster = require('cluster');
const os = require('os');

if (cluster.isPrimary) {
  for (let i = 0; i < os.availableParallelism(); i++) cluster.fork();
} else {
  require('./server'); // each worker listens on the same port
}
```
The primary starts one worker per core; workers share the port so requests spread across them.

## Watch Out
- Without it, one CPU-bound request blocks a core's traffic while the other cores idle.
- With it but in-memory sessions, users randomly get logged out.
- Don't confuse `cluster` (processes) with `worker_threads` (threads).

## Remember
One process, one core: scale across cores with processes, and keep state outside them.

## Script Overview
- **Hook:** "Your server has eight cores, and Node is using one."
  - Show: Face-to-camera with a CPU monitor showing seven idle cores.
- **Point 1:** "Node runs your JavaScript on a single thread, so one process uses one core."
  - Show: Text overlay: "1 process = 1 core".
- **Point 2:** "The cluster module or PM2 forks one worker per core on the same port."
  - Show: The Diagram: primary with three workers, each on its own core.
- **Point 3:** "Workers share the port but not memory, so variables can't hold state."
  - Show: Diagram: highlight the bottom line about memory.
- **Example:** "The primary starts one worker per core, all serving the same port."
  - Show: The code block in Example; highlight `cluster.fork()` and `availableParallelism()`.
- **Takeaway:** "One process, one core; to use the machine, run more processes."
  - Show: Face-to-camera with the Remember line as a text overlay.
