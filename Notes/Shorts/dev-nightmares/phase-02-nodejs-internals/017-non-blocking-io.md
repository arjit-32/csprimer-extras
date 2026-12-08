# How Node Handles Thousands of Users

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#17)
- **Why it matters:** Non-blocking I/O is the reason one Node process can serve many users, and blocking calls undo it.

## Overview
One Node process serves thousands of users because it starts I/O and moves on instead of waiting. A single blocking call in a handler undoes that.

## Diagram
```text
 BLOCKING (readFileSync)
   req A: [=== reading disk ===]
   req B:                       [waits ...........] [served late]

 NON-BLOCKING (await fs.promises.readFile)
   req A: start I/O -> (OS reads) ------------> callback -> respond
   req B:        start I/O -> (OS reads) -----> callback -> respond
   thread: free to start the next request while I/O is in flight
```
*Blocking serializes users; non-blocking overlaps their waiting.*

## How It Works
- **Misconception:** handling many users needs one thread per user.
- **Reality:** Node starts an operation, such as a DB query, and immediately moves on while the OS tracks the connection.
- When data is ready, a callback or resolved promise is queued.
- No in-flight request occupies the thread while waiting.
- Sync APIs like `readFileSync` hold the thread until done.

## Example
```js
const fs = require("fs");

app.get("/bad", (req, res) => {
  res.send(fs.readFileSync("data.json"));   // blocks everyone
});
app.get("/good", async (req, res) => {
  res.send(await fs.promises.readFile("data.json"));
});
```
`readFileSync` stops all other requests; `fs.promises.readFile` hands off and lets the loop serve others.

## Watch Out
- One `*Sync` call or CPU-heavy loop in a handler serializes all users behind it.
- Sync APIs are fine at startup, not on request paths.
- The same applies to DB queries and HTTP calls: use the async form.

## Remember
Never block the event loop in a request handler; let I/O wait outside the thread.

## Script Overview
- **Hook:** "How does one Node process serve thousands of users at once?"
  - Show: Face-to-camera with a user counter overlay.
- **Point 1:** "Node starts the I/O and moves on while the OS tracks it."
  - Show: The Diagram, bottom half.
- **Point 2:** "When the data is ready, a callback is queued, so no thread waits."
  - Show: The Diagram, the callback arrows.
- **Point 3:** "A single sync call holds the thread, and every user waits behind it."
  - Show: The Diagram, top half, request B stuck waiting.
- **Example:** "The bad route blocks everyone; the good route hands off."
  - Show: The Example code block, both routes side by side.
- **Takeaway:** "Never block the event loop in a request handler."
  - Show: Face-to-camera with the Remember line as text.
