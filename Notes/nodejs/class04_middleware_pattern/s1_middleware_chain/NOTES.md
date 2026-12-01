# Middleware Pattern

## 1. Idea
- A middleware is `(req, res, next)`. It sits between request and response and does one job: logging, auth, body parsing, headers.
- Each one must either **send a response** or **call `next()`**. If neither, the request hangs.
- Order matters: they run in the order registered.

## 2. A Tiny Chain
```js
function run(middlewares, req, res) {
  let i = 0;
  const next = () => { const fn = middlewares[i++]; if (fn) fn(req, res, next); };
  next();
}
run([logger, auth, handler], req, res);
```
- Beats nested callbacks (`logger(req, res, () => auth(req, res, () => ...))`).
- Auth stops the chain by responding 401 and **not** calling `next()`.

## 3. Express Does This
- `app.use(fn)` builds exactly this chain; `app.get(path, handler)` adds route handlers.
- Express-only extras (not in the tiny chain): `res.send/json`, error middleware `(err, req, res, next)`, `next(err)`. Express 5 also forwards errors from async handlers.
- In a hand-rolled chain, an uncaught throw crashes the process, so wrap with try/catch.

Demo: `node MiddlewareDemo.js` (starts a server on a random port, sends 2 requests, closes)
