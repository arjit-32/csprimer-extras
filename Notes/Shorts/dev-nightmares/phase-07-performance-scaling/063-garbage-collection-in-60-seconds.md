# Garbage Collection in 60 Seconds

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#63)
- **Why it matters:** GC pauses affect latency, and understanding it helps you write code that doesn't fight it.

## Overview
V8 frees memory automatically, but later and in batches, not the moment you stop using a variable. Knowing how helps you avoid code that makes GC work harder and hurts latency.

## Diagram
```text
roots --> mark reachable objects
   +----------------------+  survives   +------------------+
   | Young generation     | ----------> | Old generation   |
   | small, scavenged     | (promoted)  | mark-sweep,      |
   | often and cheaply    |             | collected rarely |
   +----------------------+             +------------------+
   unmarked objects = garbage, freed on V8's schedule
```
*Reachability decides garbage; age decides how often it is checked.*

## How It Works
- V8 marks everything reachable from roots (globals, the stack); unmarked objects are garbage.
- New objects go in a small young generation, scavenged often and cheaply; survivors move to the old generation, collected less often.
- Much work is concurrent or incremental, but some phases still pause JavaScript briefly.
- `--max-old-space-size` raises the heap limit, but only delays a leak.

## Example
```js
function handle() {
  const big = new Array(1e6).fill(0);
  return big.length;
}
```
- `big` is unreachable after return, but V8 frees it at some later GC, not immediately.

## Watch Out
- Huge numbers of short-lived objects mean frequent GC and latency spikes.
- You can't control when GC runs.

## Key Takeaways
- Memory is freed by reachability, not when a variable goes out of use.
- Young objects are cleaned often, old ones rarely.
- Allocate less on hot paths to cut GC pauses.

## Remember
GC frees what's unreachable, on its own schedule.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [V8 blog: young generation garbage collection (scavenger figures)](https://v8.dev/blog/orinoco-parallel-scavenger) · credit: V8 project
- [V8 blog: Trash talk, the Orinoco garbage collector](https://v8.dev/blog/trash-talk) · credit: V8 project
