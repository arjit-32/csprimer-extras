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
        +--v-+ +--v-+ +--v-+
        | W1 | | W2 | | W3 |  ... one per core
        +----+ +----+ +----+
 workers share the port, not memory: keep state outside
```
*cluster forks one worker per core, all listening on one port.*

## How It Works
- One process is about one core for JavaScript; use several processes to use more.
- The `cluster` module forks workers that share one port; the primary hands out connections (round-robin on most platforms). PM2 or multiple containers do the same job.
- Workers have separate memory, so in-memory sessions and caches are not shared.

## Example
```js
const cluster = require('cluster');
const os = require('os');

if (cluster.isPrimary) {
  for (let i = 0; i < os.availableParallelism(); i++) cluster.fork();
} else require('./server'); // each worker listens on the same port
```

## Watch Out
- In-memory sessions with `cluster` make users randomly get logged out.
- `cluster` is processes; `worker_threads` is threads for CPU-heavy tasks inside one process.

## Key Takeaways
- One Node process uses about one core.
- `cluster` or PM2 runs one worker per core.
- Workers share nothing, so keep state outside them.

## Remember
One process, one core: scale across cores with processes, and keep state outside them.
