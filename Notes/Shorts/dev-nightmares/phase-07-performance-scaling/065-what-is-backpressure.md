# What Is Backpressure?

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#65)
- **Why it matters:** Ignoring backpressure makes memory balloon when a producer is faster than its consumer.

## Overview
Streams only save memory if the producer slows down when the consumer is slow. Backpressure is that signal, and ignoring it makes memory balloon.

## Diagram
```text
fast producer                       slow consumer
+-----------+   chunks   +----------------+   +-----------+
| read file |  ------->  | writable buffer| ->| slow client|
+-----------+            +----------------+   +-----------+
      ^                      full? (highWaterMark)
      |   write() returns false: pause
      +--------- 'drain' event: resume ---------+
```
*Backpressure is the consumer telling the producer to stop and resume.*

## How It Works
- Misconception: streams automatically keep memory low however you use them.
- A writable stream has an internal buffer; `write()` returns `false` when it exceeds `highWaterMark`, meaning stop and wait for `'drain'`.
- Ignore the return value and data piles up in memory.
- `pipe()` and `stream.pipeline()` handle backpressure for you; `pipeline` also cleans up on errors.

## Example
```js
const { pipeline } = require('stream/promises');
const fs = require('fs');

await pipeline(fs.createReadStream('big.log'), res); // res = slow client
```
The file is read in chunks; when the slow client's buffer fills, `pipeline` pauses the read and resumes on drain, so memory stays flat.

## Watch Out
- Reading a whole file, or calling `res.write()` in a loop without checking its result, scales memory with file size times concurrent slow clients.
- Prefer `pipeline` over manual `pipe` for error cleanup.

## Remember
Use `pipeline`, and never ignore what `write()` returns.

## Script Overview
- **Hook:** "Streams don't save memory by magic."
  - Show: Face-to-camera, then a text overlay: "stream != low memory".
- **Point 1:** "If the producer is faster than the consumer, the buffer keeps growing."
  - Show: The Diagram: producer, buffer and slow client left to right.
- **Point 2:** "`write()` returns false to say stop, and `'drain'` says go again."
  - Show: Diagram: trace the pause and drain arrows at the bottom.
- **Point 3:** "Ignore that signal and everything piles up in RAM."
  - Show: Terminal showing memory rising while a loop calls `res.write()`.
- **Example:** "`pipeline` streams a big file to a slow client with flat memory."
  - Show: The code block in Example, with a memory graph or terminal output beside it.
- **Takeaway:** "Backpressure is the consumer telling the producer to slow down."
  - Show: Face-to-camera with the Remember line as a text overlay.
