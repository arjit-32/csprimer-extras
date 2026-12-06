# Find One Request Across 20 Services

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#87)
- **Why it matters:** In a multi-service system, one user action spans many services, and you need one id to follow it.

## Overview
One user action can pass through many services, each logging separately. A shared id lets you follow a single request across all of them.

## Diagram
```text
client --> edge: x-request-id = abc123 (created or reused)
              |  header forwarded on every call
              v
 +-----+     +--------+     +---------+     +---------+
 | API | --> | orders | --> | payment | --> |   DB    |
 +-----+     +--------+     +---------+     +---------+
 log abc123  log abc123     log abc123      log abc123
 search "abc123" --> the whole story, in order
```
*One id, forwarded and logged by every service, ties the logs together.*

## How It Works
- Misconception: I'll just check the logs of the service that failed.
- A correlation (request) id is generated at the edge, or reused if the client sent one, passed in an HTTP header to every downstream call, and included in every log line.
- Distributed tracing formalizes this: a trace is the whole request, made of spans (one per operation, with timing and parent-child links).
- W3C Trace Context defines the `traceparent` header; OpenTelemetry is the common instrumentation standard.
- In Node, `AsyncLocalStorage` keeps the id available through async calls without passing it everywhere.

## Example
```js
const { AsyncLocalStorage } = require('async_hooks');
const als = new AsyncLocalStorage();

app.use((req, res, next) => {
  const id = req.get('x-request-id') || crypto.randomUUID();
  res.set('x-request-id', id);
  als.run({ id }, next);
});
// later: als.getStore().id in logs and outgoing headers
```
Middleware reuses or creates an id and returns it to the client; `als.run` exposes it to that request's async chain, so logging and outgoing calls can forward it.

## Watch Out
- Without it, debugging a slow checkout means matching timestamps across services by hand.
- The id only helps if every service forwards it and logs it.

## Remember
One id, passed everywhere, turns scattered logs into one story.

## Script Overview
- **Hook:** "A user says checkout failed; which of your twenty services broke?"
  - Show: Face-to-camera with a grid of twenty service names behind.
- **Point 1:** "Generate an id at the edge and pass it in a header to every service."
  - Show: The Diagram: the id created at the edge and flowing right.
- **Point 2:** "Put it in every log line, then search for that one id."
  - Show: Diagram: highlight the `log abc123` row, then a log search for it.
- **Point 3:** "Tracing tools add timing for each hop on top of the id."
  - Show: Text overlay: "trace = spans + timing", or a screenshot of a trace view.
- **Example:** "Express middleware using AsyncLocalStorage to carry the request id."
  - Show: The code block in Example; highlight `als.run` and the header lines.
- **Takeaway:** "One request id turns scattered logs into one story."
  - Show: Face-to-camera with the Remember line as a text overlay.
