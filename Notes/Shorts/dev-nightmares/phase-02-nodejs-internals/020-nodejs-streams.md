# Streams Beat Buffers for Large Data

- **Series:** Dev Nightmares → Phase 2 — Node.js Internals (#20)
- **Why it matters:** Buffering large files in memory crashes servers; streams keep memory flat regardless of size.

## Overview
`fs.readFile` loads the whole file into memory first. Streams process data in chunks, so memory stays small and the first bytes reach the client right away.

## Diagram
```text
 readFile:  disk --> [ whole 1 GB in RAM ] --> client
            10 requests = about 10 GB of memory

 stream:    disk --> [64 KiB chunk] --> pipeline --> client
                     (backpressure slows the read if client is slow)
            10 requests = about 10 chunks of memory
```
*Streams keep memory near chunk size, whatever the file size.*

## How It Works
- **Misconception:** `fs.readFile` is fine for everything.
- **Reality:** ten concurrent requests for a 1 GB file means roughly 10 GB of memory.
- File streams read in chunks (64 KiB by default), so memory stays near chunk size.
- `pipeline` pipes each chunk to the response, respecting backpressure.
- `pipeline` also cleans up streams on errors or client disconnects.

## Example
```js
const { pipeline } = require("stream");

app.get("/video", (req, res) => {
  pipeline(fs.createReadStream("big.mp4"), res, (err) => {
    if (err) console.error(err);
  });
});
```
The file is sent in small chunks, so memory is flat regardless of file size.

## Watch Out
- Big downloads, CSV exports, and log processing with `readFile` cause out-of-memory crashes under load.
- Prefer `pipeline` over bare `.pipe()` so errors and disconnects are cleaned up.

## Remember
Don't buffer what you can stream.

## Script Overview
- **Hook:** "Ten users download one big file, and your server runs out of memory."
  - Show: Terminal memory graph or `process.memoryUsage()` spiking.
- **Point 1:** "`readFile` loads the entire file into memory before sending a byte."
  - Show: The Diagram, top half.
- **Point 2:** "Streams move small chunks, so memory stays flat and bytes start early."
  - Show: The Diagram, bottom half.
- **Point 3:** "`pipeline` handles backpressure and cleans up on errors and disconnects."
  - Show: Code: the `pipeline(...)` call from the Example.
- **Example:** "The video route streams the file in small chunks."
  - Show: The Example code block, then a flat memory reading.
- **Takeaway:** "Don't buffer what you can stream."
  - Show: Face-to-camera with the Remember line as text.
