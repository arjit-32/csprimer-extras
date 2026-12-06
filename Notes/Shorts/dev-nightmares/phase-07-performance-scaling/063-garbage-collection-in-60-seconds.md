# Garbage Collection in 60 Seconds

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#63)
- **Why it matters:** GC pauses affect latency, and understanding it helps you write code that doesn't fight it.

## Overview
V8 frees memory automatically, but later and in batches, not the moment you stop using a variable. Knowing how helps you avoid code that makes GC work harder and hurts latency.

## Diagram
```text
roots --> mark reachable objects
              |
   +----------v-----------+      survives    +------------------+
   | Young generation     |  ------------->  | Old generation   |
   | small, scavenged     |   (promoted)     | mark-sweep,      |
   | often and cheaply    |                  | collected rarely |
   +----------------------+                  +------------------+
   unmarked objects --> garbage, freed on V8's schedule
```
*Reachability decides garbage; age decides how often it is checked.*

## How It Works
- Misconception: memory is freed as soon as a variable is no longer used.
- Reality: V8 uses reachability. From roots (globals, the current stack) it marks what it can reach; unmarked objects are garbage.
- It is generational: new objects go in a small young generation collected often and cheaply (scavenge); survivors are promoted to the old generation, collected less often with mark-sweep/compact.
- Much work is incremental or concurrent, but some phases still pause JavaScript briefly.
- `--max-old-space-size` raises the heap limit, but only delays a leak.

## Example
```js
function handle() {
  const big = new Array(1e6).fill(0);
  return big.length;
}
handle();
```
`big` is unreachable after return, but V8 frees it at some later GC, not immediately.

## Watch Out
- Allocating huge numbers of short-lived objects causes frequent GC and latency spikes.
- A very large heap makes pauses longer.
- You can't control when GC runs.

## Remember
GC frees what's unreachable, on its own schedule.

## Script Overview
- **Hook:** "You never free memory in JavaScript, so who does?"
  - Show: Face-to-camera holding up a `new Array(1e6)` line on screen.
- **Point 1:** "V8 starts at the roots and marks everything it can reach."
  - Show: The Diagram: roots with arrows to marked objects.
- **Point 2:** "Everything unmarked is garbage, and V8 frees it whenever it chooses."
  - Show: Diagram: highlight the unmarked-objects line at the bottom.
- **Point 3:** "New objects live in a young generation; survivors move to the old one."
  - Show: Diagram: trace the arrow from the young box to the old box.
- **Example:** "The big array is unreachable after the function returns, but freed later."
  - Show: The code block in Example; annotate `big` as unreachable after `return`.
- **Takeaway:** "Reachable means kept; unreachable means freed, eventually."
  - Show: Face-to-camera with the Remember line as a text overlay.
