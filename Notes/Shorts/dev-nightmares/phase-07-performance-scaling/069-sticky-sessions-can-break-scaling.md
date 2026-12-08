# Sticky Sessions Can Break Scaling

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#69)
- **Why it matters:** Sticky sessions hide a statefulness problem instead of solving it.

## Overview
Sticky sessions pin each user to one instance, which hides a statefulness problem instead of solving it. The better fix is stateless servers.

## Diagram
```text
Sticky sessions:                  Shared store:
 user1 -----> Server A (hot)       user1 --+--> Server A --+
 user2 -----> Server A (hot)       user2 --+--> Server B --+--> Redis
 user3 -----> Server B (idle)      user3 --+--> Server C --+
 A dies --> user1, user2 logged out   any server can serve anyone
```
*Pinning users to servers vs. storing sessions where any server can read them.*

## How It Works
- Misconception: if sessions break across servers, just enable sticky sessions.
- Session affinity makes the load balancer send a user to the same instance, usually via a cookie or IP hash.
- Costs: uneven load (heavy users pin one server), lost sessions if that instance dies or redeploys, and worse autoscaling since new instances only get new users.
- Better: store sessions in a shared store like Redis, or use signed tokens (such as JWT) any instance can verify.
- Sticky sessions are still sometimes needed, e.g. WebSockets or legacy apps.

## Example
```js
const session = require('express-session');
const RedisStore = require('connect-redis').RedisStore;

app.use(session({
  store: new RedisStore({ client: redisClient }),
  secret: process.env.SESSION_SECRET,
  resave: false, saveUninitialized: false,
}));
```
Sessions live in Redis, so any instance can read them by cookie id and instances can come and go without logging users out.

## Watch Out
- With sticky sessions, a deploy or crash logs users out and one hot server can overload while others idle.
- Don't treat affinity as a permanent fix.

## Remember
Make servers stateless instead of pinning users to them.

## Script Overview
- **Hook:** "Sticky sessions fix your login bug, and break your scaling."
  - Show: Face-to-camera, then a text overlay: "Sticky sessions = quick fix".
- **Point 1:** "Each user is pinned to one server, so load gets uneven."
  - Show: The Diagram: left side, two users on a hot server, one on an idle one.
- **Point 2:** "If that server dies or redeploys, those sessions die with it."
  - Show: Diagram: highlight the "A dies" line on the left.
- **Point 3:** "Store the session in Redis and any server can handle any user."
  - Show: Diagram: the right side with three servers pointing at Redis.
- **Example:** "`express-session` backed by a Redis store."
  - Show: The code block in Example; highlight `new RedisStore(...)`.
- **Takeaway:** "Don't pin users to servers; make the servers stateless."
  - Show: Face-to-camera with the Remember line as a text overlay.
