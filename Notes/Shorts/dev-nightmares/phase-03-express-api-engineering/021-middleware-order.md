# My Middleware Never Ran

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#21)
- **Why it matters:** In Express, order of registration is order of execution, so misplaced middleware silently does nothing.

## Overview
Express runs middleware and routes in the order they are registered. Middleware placed after a route that already responded is never reached for that request.

## Diagram
```text
 Wrong order                      Correct order

 request                          request
   |                                |
   v                                v
 app.get("/admin")  --> responds  app.use(requireAuth) --> next()
                                    |
 app.use(requireAuth)               v
   (never reached)                app.get("/admin") --> responds
```
*Registration order is execution order.*

## How It Works
- **Misconception:** middleware applies to all routes no matter where I register it.
- **Reality:** a request goes through matching middleware and routes top to bottom.
- It stops when one ends the response or fails to call `next()`.
- Registering shared middleware first makes it run before the handler.
- Forgetting `next()` makes the request hang.

## Example
```js
app.get("/admin", adminHandler);   // responds here
app.use(requireAuth);              // too late for /admin

// correct
app.use(requireAuth);
app.get("/admin", adminHandler);
```
In the first version `/admin` responds before `requireAuth` is ever reached.

## Watch Out
- Auth, logging, body parsing, or CORS middleware placed too late fails silently.
- Worst case: a protected route that is public in production.

## Remember
Order is behaviour, so register shared middleware before your routes.

## Script Overview
- **Hook:** "Your auth middleware is registered, so why is the route public?"
  - Show: Terminal: `curl /admin` returning data without a token.
- **Point 1:** "Express runs middleware and routes top to bottom, in registration order."
  - Show: The Diagram, both columns.
- **Point 2:** "A response or a missing `next()` stops the chain right there."
  - Show: Code: a handler that never calls `next()`, request hanging.
- **Point 3:** "Shared middleware must be registered before the routes it protects."
  - Show: The Diagram, right column highlighted.
- **Example:** "`requireAuth` placed after `/admin` never runs for that route."
  - Show: The Example code block, wrong then correct.
- **Takeaway:** "Order is behaviour, so register shared middleware before your routes."
  - Show: Face-to-camera with the Remember line as text.
