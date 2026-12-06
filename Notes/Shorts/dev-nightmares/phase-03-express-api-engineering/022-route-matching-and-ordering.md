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
- **Misconception:** Express picks the most specific matching route.
- **Reality:** `/users/:id` also matches `/users/me`, with `id = "me"`.
- If that handler responds, the later route never runs.
- Swapping the order fixes it.

## Example
```js
app.get("/users/:id", getUser);   // matches /users/me too
app.get("/users/me", getMe);      // never reached

// fix: put the specific route first
app.get("/users/me", getMe);
app.get("/users/:id", getUser);
```
`GET /users/me` hits `getUser` with `id = "me"` and `getMe` is never called.

## Watch Out
- Symptoms are a 404 or `Cast to ObjectId failed` for `/users/me`, while the real route looks correct.
- A catch-all `app.get("*")` registered too early does the same.

## Remember
First match wins, so register specific routes before parameterized ones.

## Script Overview
- **Hook:** "Your /users/me route exists, but a different handler answers it."
  - Show: Terminal: `GET /users/me` returning the wrong handler's error.
- **Point 1:** "Express takes the first matching route and ignores specificity."
  - Show: The Diagram, arrow stopping at route 1.
- **Point 2:** "`:id` happily matches the word "me"."
  - Show: Text overlay: `id = "me"`.
- **Point 3:** "Swap the order and the specific route wins."
  - Show: The Diagram, fix line highlighted.
- **Example:** "Route two is never called until you reorder them."
  - Show: The Example code block, broken then fixed.
- **Takeaway:** "First match wins, so register specific routes before parameterized ones."
  - Show: Face-to-camera with the Remember line as text.
