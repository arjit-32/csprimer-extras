# One Request Read Another User's Data

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#30)
- **Why it matters:** Shared mutable state at module level leaks data between concurrent requests.

## Overview
One Node process serves many requests concurrently, and module-level variables are shared by all of them. Per-request data stored there leaks between users.

## Diagram
```text
 let currentUser;   (module level, shared by every request)

 A: currentUser = await loadUser(A)   ... waiting ...
 B: currentUser = await loadUser(B)   (overwrites A)
 A: resumes, res.json(currentUser)    --> A receives B's data

 fix: req.user = await loadUser(req)  (one value per request)
```
*Every await lets another request run and touch shared variables.*

## How It Works
- **Misconception:** each request runs separately, so a module-level variable is safe temporary storage.
- **Reality:** every `await` lets another request run.
- Request A sets `currentUser` and waits; request B overwrites it; A resumes and reads B's user.
- Keep per-request data on `req`, `res.locals`, or in `AsyncLocalStorage`.

## Example
```js
let currentUser;                    // shared by ALL requests
app.use(async (req, res, next) => {
  currentUser = await loadUser(req);
  next();
});
app.get("/me", (req, res) => res.json(currentUser));   // leak

// fix
app.use(async (req, res, next) => { req.user = await loadUser(req); next(); });
```
`req.user` belongs to one request only, so it is isolated.

## Watch Out
- Users see other users' profiles, orders, or tokens.
- It rarely appears in testing because it needs concurrent load, so it often reaches production.

## Remember
Never keep per-request data in module-level variables; attach it to the request.

## Script Overview
- **Hook:** "A user saw someone else's profile, and the code looked fine."
  - Show: Face-to-camera, then the Diagram timeline.
- **Point 1:** "One process handles many requests, and every await lets another one run."
  - Show: The Diagram, A and B interleaving.
- **Point 2:** "A module-level variable is shared, so request B overwrites request A's value."
  - Show: The Diagram, the overwrite line highlighted.
- **Point 3:** "Keep per-request data on `req`, `res.locals` or `AsyncLocalStorage`."
  - Show: Code: the fixed middleware using `req.user`.
- **Example:** "The `/me` route leaks data until the user moves onto `req`."
  - Show: The Example code block, leak then fix.
- **Takeaway:** "Never keep per-request data in module-level variables; attach it to the request."
  - Show: Face-to-camera with the Remember line as text.
