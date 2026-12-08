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
- **Misconception:** `req.body` always contains what the client sent.
- **Reality:** Node gives you the raw request as a stream.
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
If the parser is missing, registered after the route, or the header doesn't match, you get nothing.

## Watch Out
- Broken POST/PUT endpoints with `Cannot destructure property of undefined`.
- Common causes: missing `Content-Type`, parser registered too late, or form data sent to a JSON parser.
- JSON bodies over the 100 kb default limit are rejected with 413.

## Remember
No parser, no body, so register parsers before your routes and match the `Content-Type`.

## Script Overview
- **Hook:** "The client sent a body, but your handler sees nothing."
  - Show: Terminal: `console.log(req.body)` printing undefined.
- **Point 1:** "Node hands Express a raw stream; parsing the body is your job."
  - Show: Text overlay: raw stream, not an object.
- **Point 2:** "`express.json()` and `express.urlencoded()` must come before the routes."
  - Show: The Diagram, parser step above the route.
- **Point 3:** "The `Content-Type` header must match, and 100 kb is the JSON limit."
  - Show: Text overlay: header mismatch and a 413 response.
- **Example:** "Register both parsers, then `req.body` is populated."
  - Show: The Example code block and a working `curl` call.
- **Takeaway:** "No parser, no body, so register parsers early and match the Content-Type."
  - Show: Face-to-camera with the Remember line as text.
