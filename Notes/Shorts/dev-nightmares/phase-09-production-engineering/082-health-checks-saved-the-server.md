# Health Checks Saved the Server

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#82)
- **Why it matters:** Orchestrators and load balancers rely on health endpoints to route traffic and restart broken instances.

## Overview
A running process is not necessarily a healthy app. Orchestrators and load balancers use health endpoints to decide where to send traffic and when to restart instances.

## Diagram
```text
                +-- liveness  /healthz fails --> restart container
orchestrator ---+-- readiness /readyz fails --> leave load balancer
                +-- startup probe: still booting --> hold others
 DB check in liveness: DB outage --> restart loop everywhere
```
*Each probe triggers a different action; keep dependency checks out of liveness.*

## How It Works
- A process can be stuck, out of DB connections, or still starting.
- Kubernetes probes: liveness (failure restarts), readiness (failure removes it from load balancing, no restart), startup (finished booting).
- Keep liveness cheap with no external dependencies, or a DB outage restarts every instance in a loop.
- Readiness may check critical dependencies.

## Example
```js
app.get('/healthz', (req, res) => res.sendStatus(200)); // liveness
app.get('/readyz', async (req, res) => {
  try { await db.query('SELECT 1'); res.sendStatus(200); }
  catch { res.sendStatus(503); }
});
```
- A 503 from `/readyz` tells the load balancer to stop sending traffic.

## Watch Out
- Bad probes cause restart loops or traffic to unready instances.
- A shared dependency failing can fail readiness on every instance at once.

## Key Takeaways
- Running is not the same as healthy.
- Liveness decides restart; readiness decides traffic.
- No dependency checks in liveness.

## Remember
Liveness asks "restart me?", readiness asks "send me traffic?"; keep them separate.
