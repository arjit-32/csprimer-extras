# Health Checks Saved the Server

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#82)
- **Why it matters:** Orchestrators and load balancers rely on health endpoints to route traffic and restart broken instances.

## Overview
A running process is not necessarily a healthy app. Orchestrators and load balancers use health endpoints to decide where to send traffic and when to restart instances.

## Diagram
```text
                 +-- liveness  /healthz fails --> restart container
 orchestrator ---+-- readiness /readyz fails --> leave load balancer
                 +-- startup: still booting --> hold other probes
 /healthz: cheap, no dependencies   /readyz: may check DB (503)
 DB check in liveness: DB outage --> restart loop everywhere
```
*Each probe triggers a different action; keep dependency checks out of liveness.*

## How It Works
- Misconception: if the process is running, the app is healthy.
- A process can be stuck, out of DB connections, or still starting.
- Kubernetes has three probes: liveness (broken beyond recovery; failure restarts), readiness (can serve traffic now; failure removes it from load balancing without restart), startup (finished starting).
- Liveness should be cheap and not depend on external services; a DB check there makes a DB outage restart every instance in a loop.
- Readiness may check critical dependencies, but a shared dependency failing can remove all instances at once.

## Example
```js
app.get('/healthz', (req, res) => res.sendStatus(200)); // liveness

app.get('/readyz', async (req, res) => {
  try { await db.query('SELECT 1'); res.sendStatus(200); }
  catch { res.sendStatus(503); }
});
```
`/healthz` only proves the event loop responds; `/readyz` checks database reachability, and a 503 tells the load balancer to stop sending traffic.

## Watch Out
- Good probes route around bad instances; bad ones cause restart loops or traffic to unready instances.
- Don't put dependency checks in liveness.

## Remember
Liveness asks "restart me?", readiness asks "send me traffic?"; keep them separate.

## Script Overview
- **Hook:** "Your app is running, but that doesn't mean it's healthy."
  - Show: Face-to-camera with a terminal showing a process up but timing out.
- **Point 1:** "Liveness asks whether to restart, so keep it simple."
  - Show: The Diagram: the liveness line with its restart action highlighted.
- **Point 2:** "Readiness asks whether traffic should come here, so check the database."
  - Show: Diagram: the readiness line, then the `/readyz` description.
- **Point 3:** "A dependency check in liveness turns a database outage into restarts everywhere."
  - Show: Diagram: highlight the last line about restart loops.
- **Example:** "`/healthz` returns 200; `/readyz` queries the database or returns 503."
  - Show: The code block in Example; highlight the two routes.
- **Takeaway:** "Liveness restarts, readiness routes; don't mix them up."
  - Show: Face-to-camera with the Remember line as a text overlay.
