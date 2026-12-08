# JSON.parse Became the Bottleneck

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#64)
- **Why it matters:** JSON.parse and JSON.stringify are synchronous; big payloads block every other request.

## Overview
`JSON.parse` and `JSON.stringify` look free because they're built in. They are synchronous CPU work on the main thread, so big payloads block every other request.

## Diagram
```text
event loop timeline:
 |--req A--|====== JSON.parse(50 MB) ======|--req B--|
                 ^ B arrives here            ^ B finally runs
                 /health waits too: load balancer may
                 mark this instance unhealthy
```
*One synchronous parse stalls every request queued behind it.*

## How It Works
- Cost grows with payload size; a multi-megabyte body can take tens or hundreds of milliseconds.
- During that time the event loop serves nothing else; large `stringify` calls behave the same.
- Mitigate: limit body size (`express.json({ limit: '100kb' })`), paginate, send less, use a streaming parser, or parse in a worker thread.

## Example
```js
app.post('/import', (req, res) => {
  const data = JSON.parse(req.body.raw); // 50 MB string
  res.send('ok');
});
```
- Every other request waits, even health checks.

## Watch Out
- One large upload can make the whole server look frozen.
- Always cap body size.

## Key Takeaways
- Built in does not mean instant.
- JSON work runs on the event loop and blocks everything.
- Cap payload size or move big parses to a worker.

## Remember
JSON work is CPU work on the event loop, so keep payloads small or move them off the main thread.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Node.js guide: the event loop, timers and nextTick (loop phase diagram)](https://nodejs.org/en/guides/event-loop-timers-and-nexttick) · credit: Node.js project
