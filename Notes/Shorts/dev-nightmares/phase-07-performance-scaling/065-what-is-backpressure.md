# What Is Backpressure?

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#65)
- **Why it matters:** Ignoring backpressure makes memory balloon when a producer is faster than its consumer.

## Overview
Streams only save memory if the producer slows down when the consumer is slow. Backpressure is that signal, and ignoring it makes memory balloon.

## Diagram
```text
fast producer                      slow consumer
+-----------+  chunks  +--------------+   +------------+
| read file | -------> | write buffer | ->| slow client|
+-----------+          +--------------+   +------------+
      ^                 full? (highWaterMark)
      | write() returns false: pause
      +------ 'drain' event: resume ------+
```
*Backpressure is the consumer telling the producer to stop and resume.*

## How It Works
- A writable stream has an internal buffer; `write()` returns `false` once it passes `highWaterMark`, meaning stop and wait for `'drain'`.
- Ignore that return value and data piles up in memory.
- `pipe()` and `stream.pipeline()` handle backpressure for you; `pipeline` also cleans up on errors.

## Example
```js
const { pipeline } = require('stream/promises');
const fs = require('fs');

await pipeline(fs.createReadStream('big.log'), res); // res = slow client
```
- The read pauses when the client's buffer fills, so memory stays flat.

## Watch Out
- A `res.write()` loop that ignores the result scales memory with file size times slow clients.
- Prefer `pipeline` over manual `pipe`.

## Key Takeaways
- Backpressure is a slow consumer signalling a fast producer.
- `write()` returning `false` means pause until `'drain'`.
- Let `pipeline` do it for you.

## Remember
Use `pipeline`, and never ignore what `write()` returns.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Node.js guide: backpressuring in streams](https://nodejs.org/en/guides/backpressuring-in-streams/) · credit: Node.js project
