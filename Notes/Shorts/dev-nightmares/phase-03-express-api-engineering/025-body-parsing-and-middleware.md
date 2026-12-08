# The Request Body Was Empty

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#25)
- **Why it matters:** Without the right parser registered before your routes, `req.body` is undefined or empty.

## Overview
Express does not parse request bodies unless you add a parser. Without the right one, registered before your routes, `req.body` is empty or undefined.

## Diagram
```text
 POST /users   Content-Type: application/json   body: {"a":1}
        |
        v
 app.use(express.json())  --> req.body = { a: 1 }   (before routes)
        |
        v
 app.post("/users", handler)

 no parser, parser too late, or wrong Content-Type --> req.body empty
```
*The parser must run before the route and match the Content-Type.*

## How It Works
- Node gives you the raw request as a stream.
- `express.json()` handles `application/json`, `express.urlencoded()` handles form posts, and multipart needs something like multer.
- The parser must come before the route, and the client's `Content-Type` must match.
- In Express 5, `req.body` is `undefined` until a parser runs.

## Example
```js
app.use(express.json());                       // before routes
app.use(express.urlencoded({ extended: true }));

app.post("/users", (req, res) => {
  res.json(req.body);
});
```

## Watch Out
- Broken POST/PUT endpoints with `Cannot destructure property of undefined`: parser missing, registered too late, or wrong `Content-Type`.
- JSON bodies over the 100 kb default limit are rejected with 413.

## Key Takeaways
- Express does not parse bodies by default.
- Register the parser before your routes.
- Match the parser to the `Content-Type`.

## Remember
No parser, no body, so register parsers before your routes and match the `Content-Type`.
