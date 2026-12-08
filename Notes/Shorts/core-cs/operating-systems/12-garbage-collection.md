# Garbage Collection: Who Cleans Up Your Memory?

- **Series:** Core CS → Operating Systems (#12)
- **Why it matters:** Understand memory management in JavaScript and Java.

## Overview
Garbage collection (GC) automatically frees heap memory the program can no longer reach. It removes the need for manual `free()` and prevents bugs like use-after-free and double free.

## Diagram
```text
   roots (globals, stack) --> A --> B        C --> D
                              ^ reachable     ^ unreachable: collected
```
*Mark everything reachable from the roots; reclaim the rest.*

## How It Works
- The GC starts from roots (globals, stack variables) and marks every object reachable from them.
- Anything unmarked is garbage and is reclaimed.
- Generational GC (V8, JVM) bets that most objects die young: a small young generation is collected often and cheaply; survivors move to an old generation collected less often.
- Collection can pause the program; modern collectors reduce this with incremental, concurrent and parallel work.

## Example
```js
const cache = {};                 // module-level, always reachable
app.get('/u/:id', (req, res) => {
  cache[req.params.id] = { req }; // never removed: leak
  res.sendStatus(200);
});
```
- Everything stored stays reachable, so memory grows until the process crashes.
- Inspect with `node --trace-gc app.js` or a heap snapshot.

## Watch Out
- GC frees what you can't reach, not what you're done using, so it doesn't prevent leaks.
- Huge old-generation heaps can mean longer pauses and latency spikes.

## Key Takeaways
- GC frees memory no longer reachable from the roots.
- Most objects die young, so generational GC is cheap.
- Forgotten references (caches, listeners) still leak.

## Remember
GC frees what you can't reach, not what you're done using.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [V8 blog: Trash talk, the Orinoco garbage collector (generational GC figures)](https://v8.dev/blog/trash-talk) · credit: V8 team (v8.dev)
- [V8 blog: Orinoco, young generation garbage collection](https://v8.dev/blog/orinoco-parallel-scavenger) · credit: V8 team (v8.dev)
