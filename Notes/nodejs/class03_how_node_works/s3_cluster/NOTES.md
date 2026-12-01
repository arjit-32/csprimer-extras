# Cluster

## 1. Why
- One Node process uses one core for JS. `cluster` forks several **processes** to use more cores and survive crashes.
- Each worker: own memory, V8 and event loop. Workers share the server port; the primary spreads connections (round-robin on all platforms except Windows).

## 2. Shape
```js
const cluster = require("node:cluster");
if (cluster.isPrimary) {
  for (let i = 0; i < os.availableParallelism(); i++) cluster.fork();
  cluster.on("exit", () => cluster.fork()); // restart (add backoff in real apps)
} else {
  http.createServer(handler).listen(3000);
}
```

## 3. Cluster vs worker_threads
| | cluster | worker_threads |
|---|---|---|
| Unit | process | thread in one process |
| Memory | separate | can share (`SharedArrayBuffer`) |
| Best for | scaling a server across cores | CPU-heavy JS tasks |

## 4. Gotchas
- No shared in-memory state between workers: use a DB / Redis.
- State kept in one worker's memory (WebSockets, long-polling) needs sticky sessions at the load balancer. Sessions in a shared store do not.
- In production, PM2 cluster mode or containers usually replace hand-written cluster code.

Demo: `node ClusterDemo.js` (forks 2 workers, exits by itself)
