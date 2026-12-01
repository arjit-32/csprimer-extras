# Sending Responses & Static Files

## 1. Response Methods
| Method | Does |
|---|---|
| `res.send(x)` | string / Buffer / object; sets Content-Type |
| `res.json(obj)` | JSON + `application/json` |
| `res.status(n)` | set status (chainable) |
| `res.sendStatus(n)` | status + its text as body |
| `res.redirect(url)` | 302 by default |
| `res.sendFile(abs)` | send a file (absolute path required) |
| `res.download(abs)` | send as attachment |
| `res.set(k, v)` | set header |

- Send **one** response per request. Use `return res...` to stop the handler.
- Common codes: 200 OK, 201 Created, 204 No Content, 400 bad input, 401/403 auth, 404 missing, 500 server.

## 2. Static Files
```js
const path = require("path");
app.use(express.static(path.join(__dirname, "public")));
app.use("/assets", express.static(path.join(__dirname, "public"))); // URL prefix
```
- `public/index.html` is served at `/`. Use `path.join(__dirname, ...)`, not a relative string (depends on the cwd).
- `__dirname` exists in CommonJS only (in ESM use `import.meta.dirname`).

## 3. Gotchas
- `sendFile` needs an absolute path, but **never build it from user input** (path traversal). Use a fixed folder or `res.sendFile(name, { root })` with validated names.
- `res.send` twice -> "Cannot set headers after they are sent".

Demo: `node ResponsesDemo.js`
