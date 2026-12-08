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
- A request goes through matching middleware and routes top to bottom.
- It stops when one ends the response or fails to call `next()`.
- Register shared middleware first so it runs before the handler.
- Forgetting `next()` makes the request hang.

## Example
```js
app.get("/admin", adminHandler);   // responds here
app.use(requireAuth);              // too late for /admin

// correct
app.use(requireAuth);
app.get("/admin", adminHandler);
```

## Watch Out
- Auth, logging, body parsing, or CORS middleware placed too late fails silently.
- Worst case: a protected route that is public in production.

## Key Takeaways
- Registration order is execution order.
- A route that responds ends the chain.
- Register shared middleware before your routes.

## Remember
Order is behaviour, so register shared middleware before your routes.

## Visuals to Pull Up
- [Express request-response cycle: request passing through middleware in order to the route handler](https://byui-cse.github.io/cse340-new-course/unit-1/learn/req-res-cycle.html) · credit: BYU-Idaho CSE 340
