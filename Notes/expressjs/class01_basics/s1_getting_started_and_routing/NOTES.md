# Getting Started & Routing

## 1. What Express Is
- Minimal web framework on top of Node's `http`: routing + middleware + helpers (`res.json`, `req.params`).
- Current major: **Express 5** (needs Node 18+). `npm install express`.

## 2. Minimal App
```js
const express = require("express");
const app = express();
app.get("/", (req, res) => res.send("Hello"));
app.listen(3000, () => console.log("http://localhost:3000"));
```

## 3. Routing = Method + Path + Handler
| Method | Typical use |
|---|---|
| `app.get` | read |
| `app.post` | create |
| `app.put` / `app.patch` | replace / partial update |
| `app.delete` | remove |
| `app.all` | any method (rarely) |

- Routes are checked **in order**; first one that sends a response wins.
- Chain methods on one path: `app.route("/users").get(list).post(create)`.
- Unmatched requests get Express's default 404 (see error handling for a custom one).

## 4. Gotchas
- Restart after edits (or `node --watch app.js`).
- Reading JSON needs `app.use(express.json())` (see middleware).
- `PORT` should come from `process.env.PORT`.

Demo: `node RoutingDemo.js`
