# One Route Stole Another Route

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#22)
- **Why it matters:** Express matches routes in order and the first match wins, so a broad pattern can swallow specific ones.

## Overview
Express picks the first matching route in registration order; it does not rank by specificity. A broad pattern registered early can swallow a more specific route.

## Diagram
```text
 GET /users/me

 1. app.get("/users/:id", getUser) <-- matches, id="me" --> responds
 2. app.get("/users/me", getMe)   <-- never reached

 fix: register "/users/me" first, then "/users/:id"
```
*First match wins; Express does not rank routes by specificity.*

## How It Works
- `/users/:id` also matches `/users/me`, with `id = "me"`.
- If that handler responds, the later route never runs.
- Swapping the order fixes it.

## Example
```js
app.get("/users/:id", getUser);   // matches /users/me too
app.get("/users/me", getMe);      // never reached

// fix: specific route first
app.get("/users/me", getMe);
app.get("/users/:id", getUser);
```

## Watch Out
- Symptoms are a 404 or `Cast to ObjectId failed` (Mongoose) for `/users/me`, while the real route looks correct.
- A catch-all route registered too early does the same.

## Key Takeaways
- Express does not pick the most specific route.
- The first matching route that responds wins.
- Register specific routes before parameterized ones.

## Remember
First match wins, so register specific routes before parameterized ones.
