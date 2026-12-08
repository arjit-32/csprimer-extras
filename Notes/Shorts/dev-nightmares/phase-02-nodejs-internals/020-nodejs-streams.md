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
- Ten concurrent requests for a 1 GB file via `readFile` means roughly 10 GB of memory.
- File streams read in chunks (64 KiB by default), so memory stays near chunk size.
- `pipeline` sends each chunk to the response, respecting backpressure.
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

## Watch Out
- Big downloads, CSV exports, and log processing with `readFile` cause out-of-memory crashes under load.
- Prefer `pipeline` over bare `.pipe()` so errors and disconnects are cleaned up.

## Key Takeaways
- `readFile` buffers the whole file in memory.
- Streams keep memory near chunk size.
- Use `pipeline` for backpressure and cleanup.

## Remember
Don't buffer what you can stream.

## Visuals to Pull Up
- [Backpressure between readable, transform and writable streams, with an accompanying diagram](https://nodejs.org/en/guides/backpressuring-in-streams/) · credit: Node.js docs
