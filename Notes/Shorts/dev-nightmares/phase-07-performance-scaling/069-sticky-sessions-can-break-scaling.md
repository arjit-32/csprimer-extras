# Sticky Sessions Can Break Scaling

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#69)
- **Why it matters:** Sticky sessions hide a statefulness problem instead of solving it.

## Overview
Sticky sessions pin each user to one instance, which hides a statefulness problem instead of solving it. The better fix is stateless servers.

## Diagram
```text
Sticky sessions:                  Shared store:
 user1 --> Server A (hot)          user1 --+--> Server A --+
 user2 --> Server A (hot)          user2 --+--> Server B --+--> Redis
 user3 --> Server B (idle)         user3 --+--> Server C --+
 A dies --> user1, user2 logged out   any server serves anyone
```
*Pinning users to servers vs. storing sessions where any server can read them.*

## How It Works
- Session affinity makes the load balancer send a user to the same instance, usually via a cookie or IP hash.
- Costs: uneven load, lost sessions when that instance dies or redeploys, and worse autoscaling.
- Better: sessions in a shared store like Redis, or signed tokens any instance can verify.
- Still sometimes needed, e.g. WebSockets or legacy apps.

## Example
```js
app.use(session({
  store: new RedisStore({ client: redisClient }),
  secret: process.env.SESSION_SECRET,
  resave: false, saveUninitialized: false,
}));
```
- Sessions live in Redis, so any instance can read them by cookie id.

## Watch Out
- A deploy or crash logs users out, and one hot server can overload while others idle.
- Don't treat affinity as a permanent fix.

## Key Takeaways
- Sticky sessions pin users and hide the real problem.
- They cause uneven load and lost sessions on restarts.
- Store sessions in Redis so any server can serve anyone.

## Remember
Make servers stateless instead of pinning users to them.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Traefik: what are sticky sessions (routing with vs without stickiness)](https://traefik.io/glossary/what-are-sticky-sessions) · credit: Traefik Labs
