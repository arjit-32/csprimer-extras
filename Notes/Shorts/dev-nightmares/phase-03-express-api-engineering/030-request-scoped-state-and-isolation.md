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
- Every `await` lets another request run.
- Request A sets `currentUser` and waits; B overwrites it; A resumes and reads B's user.
- Keep per-request data on `req`, `res.locals`, or in `AsyncLocalStorage`.

## Example
```js
let currentUser;                    // shared by ALL requests
app.use(async (req, res, next) => {
  currentUser = await loadUser(req); next();
});
app.get("/me", (req, res) => res.json(currentUser));   // leak
// fix: req.user = await loadUser(req);
```
- `req.user` belongs to one request only.

## Watch Out
- Users see other users' profiles, orders, or tokens.
- It needs concurrent load to appear, so it rarely shows in testing and often reaches production.

## Key Takeaways
- Module-level variables are shared by every request.
- Each await lets another request interleave.
- Attach per-request data to the request.

## Remember
Never keep per-request data in module-level variables; attach it to the request.
