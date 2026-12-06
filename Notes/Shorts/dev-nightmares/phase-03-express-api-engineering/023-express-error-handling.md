# My Async Error Vanished

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#23)
- **Why it matters:** Errors thrown inside async handlers may never reach Express's error handler, leaving requests hanging.

## Overview
Express catches errors thrown synchronously, but in Express 4 a rejected promise from an `async` handler is not caught. The request hangs and no error middleware runs.

## Diagram
```text
 Express 4, async handler

 request --> handler (async) --> await db.find() --> REJECTS
                 |
                 +--> returned a promise Express ignores
                 +--> no response sent, request hangs
                 +--> no error middleware runs

 fix: catch (e) { next(e); }  --> (err, req, res, next) handler
```
*Express 4 ignores the rejected promise; next(err) reaches the error handler.*

## How It Works
- **Misconception:** Express catches every error thrown in my handlers.
- **Reality:** in Express 4 the rejection happens after the handler returned a promise Express ignores.
- No response is sent, so the client waits until it times out, and an unhandled rejection is raised.
- `next(err)` passes the error to error-handling middleware, defined with four arguments `(err, req, res, next)`.
- Express 5 forwards rejected promises to the error handler automatically.

## Example
```js
app.get("/u", async (req, res) => {
  const u = await db.find();   // rejects -> request hangs (Express 4)
  res.json(u);
});

app.get("/u", async (req, res, next) => {
  try { res.json(await db.find()); } catch (e) { next(e); }
});
```
The second handler forwards the failure to Express with `next(e)`.

## Watch Out
- Hanging requests, leaked connections, and an unhandled rejection that can crash the process in Node 15+.
- Errors do not show in logs the way you expect.
- Check which Express version you run before relying on automatic forwarding.

## Remember
In Express 4, forward async errors with `next(err)`; Express 5 does it for you.

## Script Overview
- **Hook:** "Your database failed, but there was no error, no log, just a hanging request."
  - Show: Terminal: a `curl` that never returns.
- **Point 1:** "In Express 4, a rejected promise from an async handler is ignored."
  - Show: The Diagram, top half.
- **Point 2:** "The client waits, and Node raises an unhandled rejection."
  - Show: Terminal showing the unhandled rejection warning.
- **Point 3:** "`next(err)` forwards the error to your four-argument error middleware."
  - Show: The Diagram, fix line, and the `catch (e) { next(e); }` code.
- **Example:** "The second handler forwards the failure; the first hangs."
  - Show: The Example code block, both handlers.
- **Takeaway:** "In Express 4 forward async errors with `next(err)`; Express 5 does it for you."
  - Show: Face-to-camera with the Remember line as text.
