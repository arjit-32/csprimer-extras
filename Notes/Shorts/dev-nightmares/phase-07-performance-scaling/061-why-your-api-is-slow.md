# Why Your API Is Slow

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#61)
- **Why it matters:** Guessing at slowness wastes days; profiling shows where the time actually goes.

## Overview
"Node is slow" is the usual guess when an API is slow. Most of the time one specific thing is to blame, and you only find it by measuring.

## Diagram
```text
One request, 950 ms total:
+------------------------------------------+---------+------+
| database query: 900 ms                   | format  | ext. |
+------------------------------------------+---------+------+
        ^
        optimize this first, not the few-ms slices
```
*Split a request into slices; the biggest slice is the target.*

## How It Works
- The cause is usually a slow query, a missing index, an N+1 loop, a blocked event loop or a slow downstream call, not Node itself.
- Time each request in slices: database, external calls, your own code.
- Node ships profilers: `node --cpu-prof`, `--prof`, or `--inspect` with Chrome DevTools. `clinic.js` automates diagnosis.

## Example
```js
const t0 = performance.now();
const rows = await db.query('SELECT * FROM orders');
const t1 = performance.now();
res.json(rows.map(format));
console.log({ db: t1 - t0, total: performance.now() - t0 });
```
- If `db` is 900 ms of 950 ms, optimizing `format` is pointless.

## Watch Out
- Teams rewrite services or add servers while the real cause is one unindexed query.
- Guessing wastes days; a timer or profiler run takes minutes.

## Key Takeaways
- Slow APIs usually have one dominant cause, rarely Node itself.
- Measure each slice of a request before touching code.
- Fix the biggest slice first.

## Remember
Measure first, because the bottleneck is rarely where you think it is.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Node.js docs: flame graphs for finding CPU-heavy functions](https://nodejs.org/en/learn/diagnostics/flame-graphs) · credit: Node.js project
