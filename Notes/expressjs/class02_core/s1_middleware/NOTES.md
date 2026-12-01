# Middleware

## 1. What It Is
A function `(req, res, next)` that runs between request and response. It can read/change `req`/`res`, end the response, or call `next()` to pass on.

```js
app.use((req, res, next) => { console.log(req.method, req.url); next(); });
```

## 2. Rules
- **Order matters**: middleware and routes run in the order registered.
- Neither `next()` nor a response -> the request **hangs**.
- `next(err)` skips to the error handler.
- Scope it: `app.use(fn)` (all), `app.use("/api", fn)` (prefix), `app.get("/x", fn, handler)` (one route).

## 3. Common Built-ins
| Middleware | Purpose |
|---|---|
| `express.json()` | parse JSON body into `req.body` |
| `express.urlencoded({ extended: true })` | parse HTML form bodies |
| `express.static(dir)` | serve files |

Without a body parser, `req.body` is `undefined` in Express 5.

## 4. Typical Custom Middleware
Logger, auth check (`401` if no token), request timing, attaching `req.user`.

## 5. Gotchas
- Put body parsers **before** the routes that use `req.body`.
- Don't call `next()` after sending a response (use `return`).
- 404 handler goes **last**: `app.use((req, res) => res.status(404)...)`.

Demo: `node MiddlewareDemo.js`
