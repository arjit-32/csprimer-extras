# Modules: CommonJS vs ESM

## 1. Two Systems
| | CommonJS (CJS) | ES Modules (ESM) |
|---|---|---|
| Syntax | `require()` / `module.exports` | `import` / `export` |
| Enabled by | default for `.js`, or `.cjs` | `"type": "module"` in package.json, or `.mjs` |
| Loading | synchronous | asynchronous |
| `__dirname` / `__filename` | yes | no: use `import.meta.dirname` / `import.meta.filename` (Node 20.11+) |
| Relative imports | extension optional | extension required (`./math.js`) |

```js
// CJS
const { add } = require("./math");
module.exports = { add };

// ESM
import { add } from "./math.js";
export function add(a, b) { return a + b; }
```

## 2. Good to Know
- `require` caches: a module runs once, later `require` calls return the same object.
- CJS loads ESM with `await import("./x.mjs")` (works everywhere). Newer Node (22.12+) also allows `require()` of ESM without top-level await.
- Prefix built-ins with `node:` (`require("node:fs")`); optional but clear.

## 3. npm Essentials
- `npm install pkg` (dependency), `npm install -D pkg` (dev only).
- Commit `package.json` and `package-lock.json`; never commit `node_modules`.
- Prefer local installs + `npx` / npm scripts over `npm install -g`.

Demo: `node ModulesDemo.js`
