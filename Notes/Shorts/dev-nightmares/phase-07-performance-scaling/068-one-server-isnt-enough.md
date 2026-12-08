# One Server Isn't Enough

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#68)
- **Why it matters:** A single server is both a capacity limit and a single point of failure.

## Overview
A single server is both a capacity limit and a single point of failure. Scaling out helps, but only if instances are interchangeable.

## Diagram
```text
                  +--> Server A  sessions{ alice }
client --> load --+
          balancer+--> Server B  sessions{ }  (empty)

 1. POST /login  --> A stores alice in its memory
 2. GET /profile --> B has no session: 401
 fix: both servers read sessions from shared Redis/database
```
*In-memory state works on one server and breaks behind a load balancer.*

## How It Works
- Vertical scaling (a bigger machine) has a ceiling, gets expensive, and still leaves one point of failure.
- Horizontal scaling runs identical instances behind a load balancer for capacity and fault tolerance.
- That requires no local state: no in-memory sessions, no needed local files, no per-instance cron jobs.
- Move state to shared systems: database, Redis, object storage.

## Example
```js
const sessions = {}; // breaks when scaled horizontally
app.post('/login', (req, res) => {
  sessions[req.body.user] = { loggedIn: true };
  res.sendStatus(200);
});
```
- Login lands on A; the next request hits B, which has no session.

## Watch Out
- It works on one process in development, then behaves randomly behind a load balancer.
- Check local files, caches and cron jobs, not just sessions.

## Key Takeaways
- A bigger server only delays the problem.
- Scale out with identical instances behind a load balancer.
- Keep state in shared stores, not in process memory.

## Remember
To scale out, instances must share nothing locally.
