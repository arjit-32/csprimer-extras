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
        ^                                       ^
        optimize this first              not this (a few ms)
```
*Split a request into slices; the biggest slice is the target.*

## How It Works
- Misconception: Node itself is slow, so we need a faster language or more servers.
- Reality: the cause is usually a slow query, a missing index, an N+1 loop, a blocked event loop or a slow downstream call.
- Node ships profilers: `node --prof`, `--cpu-prof`, or `--inspect` with Chrome DevTools. `clinic.js` automates diagnosis.
- Also time each request in slices: database, external calls, your own code.

## Example
```js
app.get('/orders', async (req, res) => {
  const t0 = performance.now();
  const rows = await db.query('SELECT * FROM orders');
  const t1 = performance.now();
  res.json(rows.map(format));
  console.log({ db: t1 - t0, total: performance.now() - t0 });
});
```
Logs the database slice versus the total. If `db` is 900ms of 950ms, optimizing `format` is pointless.

## Watch Out
- Teams rewrite services or add servers while the real cause is one unindexed query.
- Optimizing the small slices gives no visible latency gain.
- Guessing wastes days; a timer or profiler run takes minutes.

## Remember
Measure first, because the bottleneck is rarely where you think it is.

## Script Overview
- **Hook:** "Your API is slow, and you're probably blaming the wrong thing."
  - Show: Face-to-camera, then a text overlay: "Node is slow?" crossed out.
- **Point 1:** "Every request is a bar split into database, external call and your code."
  - Show: The Diagram: the request bar with the database slice highlighted.
- **Point 2:** "Usually one slice is huge, and it's often the database."
  - Show: Diagram: circle the 900 ms slice.
- **Point 3:** "Add timers or run Node's profiler to see which slice it is."
  - Show: Terminal with `node --cpu-prof` or the timing code from the Example.
- **Example:** "Two timestamps around a query show database time against total time."
  - Show: The code block in Example; highlight `t0`, `t1` and the logged output.
- **Takeaway:** "Don't optimize what you guess; optimize what you measured."
  - Show: Face-to-camera with the Remember line as a text overlay.
