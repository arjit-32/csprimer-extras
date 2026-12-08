# Find One Request Across 20 Services

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#87)
- **Why it matters:** In a multi-service system, one user action spans many services, and you need one id to follow it.

## Overview
One user action can pass through many services, each logging separately. A shared id lets you follow a single request across all of them.

## Diagram
```text
client --> edge: x-request-id = abc123 (created or reused)
              | header forwarded on every call
 +-----+   +--------+   +---------+   +----+
 | API |-->| orders |-->| payment |-->| DB |
 +-----+   +--------+   +---------+   +----+
 log abc123 log abc123   log abc123   log abc123
 search "abc123" --> the whole story, in order
```
*One id, forwarded and logged by every service, ties the logs together.*

## How It Works
- A correlation id is created at the edge (or reused if the client sent one), passed in a header to every downstream call, and included in every log line.
- Distributed tracing formalizes this: a trace is the whole request, made of spans with timing and parent-child links.
- W3C Trace Context defines the `traceparent` header; OpenTelemetry is the common instrumentation standard.
- In Node, `AsyncLocalStorage` carries the id through async calls.

## Example
```js
app.use((req, res, next) => {
  const id = req.get('x-request-id') || crypto.randomUUID();
  res.set('x-request-id', id);
  als.run({ id }, next); // als = new AsyncLocalStorage()
});
```
- Later, `als.getStore().id` goes into logs and outgoing headers.

## Watch Out
- Without it, debugging a slow checkout means matching timestamps by hand.
- It only helps if every service forwards and logs the id.

## Key Takeaways
- Create one id at the edge.
- Forward it on every call and log it everywhere.
- Tracing adds timing and structure on top.

## Remember
One id, passed everywhere, turns scattered logs into one story.
