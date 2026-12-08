# Garbage Collection: Who Cleans Up Your Memory?

- **Series:** Core CS → Operating Systems (#12)
- **Why it matters:** Understand memory management in JavaScript and Java.

## Overview
Garbage collection (GC) automatically frees heap memory the program can no longer reach. It removes the need for manual `free()` and prevents bugs like use-after-free and double free.

## How It Works
- The GC starts from roots (globals, stack variables) and marks every object reachable from them.
- Anything unmarked is unreachable garbage and is reclaimed.
- Generational GC (V8, JVM) relies on most objects dying young: a small young generation is collected often and cheaply; survivors are promoted to an old generation collected less often.
- Collection can pause the program (stop-the-world); modern collectors reduce this with incremental, concurrent and parallel work.

## Example
```js
const cache = {};                 // module-level, always reachable
app.get('/u/:id', (req, res) => {
  cache[req.params.id] = { req }; // never removed: leak
  res.sendStatus(200);
});
```
Everything stored stays reachable, so memory grows until the process crashes. Per-request listeners never removed do the same. Inspect with `node --trace-gc app.js` or a heap snapshot via `node --inspect`.

## Watch Out
- GC frees what you can't reach, not what you're done using, so it doesn't prevent leaks.
- Reference counting frees at count zero but can't handle cycles; tracing GC (V8, JVM) handles cycles.
- Huge old-generation heaps mean longer pauses and latency spikes.

## Remember
GC frees what you can't reach, not what you're done using.

## Script Overview
- **Hook:** "Who cleans up your memory in JavaScript?"
  - Show: Face-to-camera, then a terminal running node --trace-gc.
- **Point 1:** "GC marks everything reachable from roots and frees the rest."
  - Show: Hand-drawn sketch: roots with arrows to objects, one orphan crossed out.
- **Point 2:** "Generational GC collects young objects often and old ones rarely."
  - Show: Text overlay: young generation vs old generation.
- **Point 3:** "Reachable means never freed, so leaks still happen."
  - Show: Text overlay: reachable = kept.
- **Example:** "A global cache that stores every request grows until the process crashes."
  - Show: The cache code block in the Example section.
- **Takeaway:** "GC frees what you can't reach, not what you're done using."
  - Show: Face-to-camera with the Remember line as text overlay.
