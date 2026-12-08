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
- Node starts an operation, such as a DB query, and immediately moves on while the OS tracks it.
- When data is ready, a callback or resolved promise is queued.
- No in-flight request occupies the thread while waiting.
- Sync APIs like `readFileSync` hold the thread until done.

## Example
```js
app.get("/bad", (req, res) => {
  res.send(fs.readFileSync("data.json"));   // blocks everyone
});
app.get("/good", async (req, res) => {
  res.send(await fs.promises.readFile("data.json"));
});
```

## Watch Out
- One `*Sync` call or CPU-heavy loop in a handler serializes all users behind it.
- Sync APIs are fine at startup, not on request paths.

## Key Takeaways
- Non-blocking I/O lets one thread serve many users.
- A single sync call blocks everyone.
- Use the async form on request paths.

## Remember
Never block the event loop in a request handler; let I/O wait outside the thread.
