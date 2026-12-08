# JSON.parse Became the Bottleneck

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#64)
- **Why it matters:** JSON.parse and JSON.stringify are synchronous; big payloads block every other request.

## Overview
`JSON.parse` and `JSON.stringify` look free because they're built in. They are synchronous CPU work on the main thread, so big payloads block every other request.

## Diagram
```text
event loop timeline:
 |--req A--|========= JSON.parse(50 MB) =========|--req B--|
                 ^                                  ^
                 req B arrives here                 B finally runs
                 /health also waits, so the load balancer
                 may mark this instance unhealthy
```
*One synchronous parse stalls every request queued behind it.*

## How It Works
- Misconception: built in means instant.
- Reality: cost grows with payload size; a multi-megabyte body can take tens or hundreds of milliseconds.
- During that time the event loop serves nothing else; large `stringify` calls behave the same.
- Mitigations: limit body size (`express.json({ limit: '100kb' })`), paginate, send less, use streaming parsers, or use a worker thread.
- Schema-based serializers such as `fast-json-stringify` can be faster for stringify.

## Example
```js
app.post('/import', (req, res) => {
  const data = JSON.parse(req.body.raw); // 50 MB string
  res.send('ok');
});
```
One synchronous parse of 50 MB blocks the event loop; every other request waits, even health checks.

## Watch Out
- One large upload can make the whole server look frozen.
- Load balancers may mark a blocked instance unhealthy.
- Always cap body size.

## Remember
JSON work is CPU work on the event loop, so keep payloads small or move them off the main thread.

## Script Overview
- **Hook:** "JSON.parse is built in, so it's free. It's not."
  - Show: Face-to-camera, then a text overlay: "built in != instant".
- **Point 1:** "It's synchronous, so it runs on the main thread and nothing else can."
  - Show: The Diagram: the event loop timeline with the long parse block.
- **Point 2:** "While it parses 50 MB, the event loop serves nobody, even health checks."
  - Show: Diagram: point at the request that arrives mid-parse and waits.
- **Point 3:** "Cap the body size, paginate, or move the parsing to a worker."
  - Show: Text overlay: `express.json({ limit: '100kb' })`.
- **Example:** "One synchronous parse of a 50 MB string inside a request handler."
  - Show: The code block in Example; highlight the `JSON.parse` line.
- **Takeaway:** "Big JSON is CPU work; keep it off your event loop."
  - Show: Face-to-camera with the Remember line as a text overlay.
