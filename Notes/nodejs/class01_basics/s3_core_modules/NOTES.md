# Core Modules

## 1. The Handy Ones
| Module | Purpose |
|---|---|
| `path` | Cross-platform path building (`join`, `basename`, `extname`, `dirname`) |
| `fs` / `fs/promises` | Files: read, write, stat, delete |
| `os` | Platform, memory, CPU info |
| `http` | Low-level web server and client |
| `url` | `URL` / `URLSearchParams` (also global) |
| `events`, `stream`, `crypto`, `process` | covered in later topics |

## 2. fs: Prefer Promises
```js
const fs = require("node:fs/promises");
await fs.writeFile("a.txt", "hi");
const text = await fs.readFile("a.txt", "utf8");
```
- Never build paths with string `+`: use `path.join(__dirname, "views", "index.html")`.
- `readFile` loads the whole file into memory; for big files use streams.

## 3. http Server
```js
http.createServer((req, res) => {
  res.writeHead(200, { "Content-Type": "text/plain" });
  res.end("hello");
}).listen(3000);
```
- Always end the response (`res.end`) or the client hangs.
- `os.availableParallelism()` is preferred over `os.cpus().length` for core count.

Demo: `node CoreModulesDemo.js` (starts a server on a random port, calls it, then closes)
