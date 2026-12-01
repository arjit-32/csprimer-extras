# Advanced Routing with `express.Router`

## 1. Why
Group related routes in a mini-app so `app.js` stays small.

```js
// routes/users.js
const router = require("express").Router();
router.get("/", list);
router.get("/:id", getOne);
module.exports = router;

// app.js
app.use("/users", require("./routes/users")); // mounted at /users
```
Inside the router, paths are **relative** to the mount point (`/` = `/users`).

## 2. Useful Patterns
- Router-level middleware: `router.use(requireAuth)` protects only that router.
- Version APIs: `app.use("/api/v1", v1Router)`.
- Nest routers: a router can `router.use("/posts", postsRouter)`.
- `router.param("id", fn)` runs once for any route with `:id` (load/validate).
- Router options: `Router({ mergeParams: true })` so a nested router sees the parent's `:userId`.

## 3. Gotchas
- Mount order matters, like middleware.
- Forgetting `mergeParams: true` -> `req.params.userId` undefined in nested routers.

Demo: `node RouterDemo.js` (uses `usersRouter.js`)
