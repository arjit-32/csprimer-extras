# Streams, pipeline & Backpressure

## 1. Why
- Process data chunk by chunk: flat memory for huge files, start output early.
- 4 types: **Readable**, **Writable**, **Duplex** (socket), **Transform** (gzip, custom).
- All are EventEmitters: `data`, `end`, `finish`, `drain`, `error`.

## 2. Use `pipeline`, Not `.pipe()`
```js
const { pipeline } = require("node:stream/promises");
await pipeline(fs.createReadStream("in.txt"), zlib.createGzip(), fs.createWriteStream("out.gz"));
```
- `pipeline` forwards an error from any stream to one place and **destroys all streams**.
- `.pipe()` does neither: it can leak file handles and needs an error handler per stream.

## 3. Backpressure
- Producer faster than consumer = memory grows.
- `pipe`/`pipeline` handle it. If you call `write()` yourself: when it returns `false`, stop and wait for `'drain'`.

## 4. Custom Transform
```js
new Transform({ transform(chunk, enc, cb) { cb(null, chunk.toString().toUpperCase()); } });
```
- Gotcha: `chunk.toString()` can corrupt a multi-byte UTF-8 char split across chunks.

Demo: `node StreamsDemo.js`
