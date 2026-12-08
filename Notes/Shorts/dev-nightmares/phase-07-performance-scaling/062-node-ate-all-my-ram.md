# Node Ate All My RAM

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#62)
- **Why it matters:** Memory leaks crash servers slowly and are hard to spot until production.

## Overview
JavaScript has a garbage collector, yet it still leaks. Memory climbs slowly until the process crashes, often only in production.

## Diagram
```text
roots (globals, stack)
   |
   v
+---------+     +---------+
| cache{} |---->| user 1  |   reachable = kept forever,
|         |---->| user 2  |   so the heap grows with
|         |---->| user 3  |   every new id
+---------+     +---------+
```
*The GC keeps everything reachable from a root, including a forgotten cache.*

## How It Works
- The GC frees only unreachable objects; anything still referenced stays.
- Common causes: unbounded module-level caches, listeners added per request and never removed, uncleared timers, closures holding large objects.
- Watch `process.memoryUsage()`; find retainers with heap snapshots (`--inspect` or `v8.writeHeapSnapshot()`).

## Example
```js
const cache = {};
app.get('/user/:id', async (req, res) => {
  cache[req.params.id] = await loadUser(req.params.id);
  res.json(cache[req.params.id]);
});
```
- `cache` is always reachable and nothing evicts entries, so the heap grows with traffic.

## Watch Out
- A 3 AM restart hides the leak without fixing it.
- Caches need a size limit or eviction policy.

## Key Takeaways
- A leak is memory you still reference but no longer need.
- Unbounded caches and forgotten listeners are the usual suspects.
- Heap snapshots show who holds the memory.

## Remember
The GC frees what is unreachable, not what is unneeded.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Node.js docs: using heap snapshots to find leaks](https://nodejs.org/en/learn/diagnostics/memory/using-heap-snapshot) · credit: Node.js project
