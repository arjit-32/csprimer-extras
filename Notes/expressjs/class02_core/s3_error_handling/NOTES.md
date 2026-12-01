# Error Handling

## 1. Error Middleware = 4 Arguments
```js
app.use((err, req, res, next) => {
  res.status(err.status || 500).json({ error: "Something went wrong" });
});
```
- Must have exactly `(err, req, res, next)` and be registered **after** all routes.
- Trigger it with `next(err)` or by throwing.

## 2. Async Errors (Express 5)
- Express 5 forwards a **throw** or **rejected promise** from an async handler to the error handler automatically.
- No `try/catch` + `next(err)` needed, no `express-async-errors`, no `asyncHandler` wrapper.
- Express 4 needed those; only relevant for old code.

```js
app.get("/users/:id", async (req, res) => {
  const user = await db.find(req.params.id); // rejection -> error handler
  if (!user) throw new HttpError(404, "User not found");
  res.json(user);
});
```

## 3. Pattern
- Custom `HttpError(status, message)` class for expected errors (400/404).
- One central handler: log the real error, send a safe message.
- 404 handler (`app.use((req, res) => ...)`) before the error handler.

## 4. Gotchas
- **Never send `err.message` or stack for 500s** (information leak). Fine for your own 4xx errors.
- If `res.headersSent`, call `next(err)` and let Express close the connection.
- Errors thrown inside callbacks/timers (not promises) are not caught: wrap them.
- `process.on("unhandledRejection")` is the last resort, not a design.

Demo: `node ErrorDemo.js`
