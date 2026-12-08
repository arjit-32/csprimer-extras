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
- In Express 4 the handler returns a promise that Express ignores, so a rejection is never routed anywhere.
- No response is sent, so the client waits until it times out.
- `next(err)` passes the error to error-handling middleware, defined with four arguments `(err, req, res, next)`.
- Express 5 forwards rejected promises to the error handler automatically.

## Example
```js
app.get("/u", async (req, res) => {
  const u = await db.find();   // rejects -> hangs (Express 4)
  res.json(u);
});

app.get("/u", async (req, res, next) => {
  try { res.json(await db.find()); } catch (e) { next(e); }
});
```

## Watch Out
- Hanging requests, leaked connections, and an unhandled rejection that can crash the process in Node 15+.
- Check your Express version before relying on automatic forwarding.

## Key Takeaways
- Express 4 does not catch async rejections.
- Forward errors with `next(err)`.
- Express 5 does it for you.

## Remember
In Express 4, forward async errors with `next(err)`; Express 5 does it for you.
