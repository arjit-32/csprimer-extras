# Node.js Notes

Short notes with one runnable demo per topic. Each topic folder has a `NOTES.md` and a demo file. They complement the longer Node.js articles.

## Roadmap

| Class | Module | Topics |
| :--- | :--- | :--- |
| **01** | `class01_basics` | Intro & Getting Started, Modules (CommonJS vs ESM, npm), Core Modules (`path`, `fs`, `os`, `http`) |
| **02** | `class02_events_errors_streams` | EventEmitter, Error Handling, Streams / `pipeline` / Backpressure, Buffers |
| **03** | `class03_how_node_works` | Event Loop Phases (`nextTick`, `setImmediate`), Thread Pool & `worker_threads`, `cluster` |
| **04** | `class04_middleware_pattern` | Hand-written Middleware Chain (what Express does) |

## Quick Start

```bash
# Node.js 22+, plain CommonJS, no npm packages needed
node class01_basics/s2_modules_cjs_esm/ModulesDemo.js
```

Prerequisite: JavaScript async basics, see `../javascript/class05_async_and_event_loop`.
