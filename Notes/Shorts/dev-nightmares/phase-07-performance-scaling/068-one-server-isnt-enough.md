# One Server Isn't Enough

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#68)
- **Why it matters:** A single server is both a capacity limit and a single point of failure.

## Overview
A single server is both a capacity limit and a single point of failure. Scaling out helps, but only if instances are interchangeable.

## Diagram
```text
                      +--> Server A  sessions{ alice }
 client --> load -----+
            balancer  +--> Server B  sessions{ }  (empty)

 1. POST /login  --> A stores alice in its memory
 2. GET /profile --> B has no session: 401
 fix: both servers read sessions from shared Redis/database
```
*In-memory state works on one server and breaks behind a load balancer.*

## How It Works
- Misconception: when traffic grows, just buy a bigger server.
- Vertical scaling has a ceiling, gets expensive, and still leaves one point of failure.
- Horizontal scaling runs several identical instances behind a load balancer, adding capacity and tolerating failures.
- It requires no local state: no in-memory sessions, no files on local disk others need, no in-process caches needed for correctness.
- State moves to shared systems (database, Redis, object storage); scheduled jobs must not run once per instance.

## Example
```js
// breaks when scaled horizontally
const sessions = {};
app.post('/login', (req, res) => {
  sessions[req.body.user] = { loggedIn: true };
  res.sendStatus(200);
});
```
Login lands on instance A and is stored in A's memory; the next request goes to B, which has no session, so the user looks logged out.

## Watch Out
- The app works on one process in development, then behaves randomly behind a load balancer.
- Check for local files, caches and cron jobs, not just sessions.

## Remember
To scale out, instances must share nothing locally.

## Script Overview
- **Hook:** "You added a second server and your app broke."
  - Show: Face-to-camera, then a text overlay: "Works on 1 server, breaks on 2".
- **Point 1:** "The session lives in server A's memory."
  - Show: The Diagram: login request landing on A, session stored there.
- **Point 2:** "The next request goes to B, which has never heard of you."
  - Show: Diagram: highlight the 401 arrow from B.
- **Point 3:** "Scaling out needs shared state, like a database or Redis."
  - Show: Diagram: add the shared Redis box underneath both servers.
- **Example:** "An in-memory `sessions` object that breaks behind a load balancer."
  - Show: The code block in Example; highlight `const sessions = {}`.
- **Takeaway:** "Horizontal scaling only works when servers are interchangeable."
  - Show: Face-to-camera with the Remember line as a text overlay.
