# Node Ate All My RAM

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#62)
- **Why it matters:** Memory leaks crash servers slowly and are hard to spot until production.

## Overview
Memory leaks happen in JavaScript even though it has a garbage collector. Memory climbs slowly until the process crashes, often only in production.

## Diagram
```text
roots (globals, stack)
   |
   v
+---------+     +---------+     +---------------------+
| cache{} |---->| user 1  |     | user 7 (no ref):    |
|         |---->| user 2  |     | GC frees this one   |
|         |---->| user 3  | ... +---------------------+
+---------+     +---------+
  reachable = kept forever, so the heap grows with every new id
```
*The GC keeps everything reachable from a root, including a forgotten cache.*

## How It Works
- Misconception: a garbage collector means leaks can't happen.
- Reality: the GC frees only unreachable objects; anything still referenced stays forever.
- Common causes: unbounded module-level caches, listeners added per request and never removed, uncleared timers, closures holding large objects.
- Watch with `process.memoryUsage()`; find retainers with heap snapshots (`--inspect` or `v8.writeHeapSnapshot()`).

## Example
```js
const cache = {};
app.get('/user/:id', async (req, res) => {
  cache[req.params.id] = await loadUser(req.params.id);
  res.json(cache[req.params.id]);
});
```
`cache` is module-level so always reachable; every new id adds an entry and nothing removes one, so the heap grows with traffic.

## Watch Out
- The service runs fine for days, then restarts at 3 AM; restarts hide the leak without fixing it.
- Caches need a size limit or eviction policy.
- Remove listeners and clear timers you create per request.

## Remember
The GC frees what is unreachable, not what is unneeded, so anything you keep referencing, you leak.

## Script Overview
- **Hook:** "JavaScript has a garbage collector, so it can't leak memory. Wrong."
  - Show: Face-to-camera, then a text overlay: "GC = no leaks?" with a red X.
- **Point 1:** "The garbage collector only removes things nobody references."
  - Show: The Diagram: arrows from roots to reachable objects, one unreferenced object.
- **Point 2:** "A global cache references every entry, so nothing in it is ever freed."
  - Show: Diagram: highlight the `cache{}` box with arrows to every user.
- **Point 3:** "Memory climbs with traffic until Node hits its heap limit and crashes."
  - Show: Terminal running `process.memoryUsage()` in a loop with heapUsed rising.
- **Example:** "A module-level cache gets one new entry per request and never loses any."
  - Show: The code block in Example; highlight `cache[req.params.id] = ...`.
- **Takeaway:** "Garbage collection frees what's unreachable, not what's unneeded."
  - Show: Face-to-camera with the Remember line as a text overlay.
