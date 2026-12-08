# One Upload Wrote Anywhere on Disk

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#79)
- **Why it matters:** Trusting a client-supplied filename can let attackers overwrite files or upload executable content.

## Overview
A filename from an upload is user input. Trusting it can let attackers overwrite files or plant executable content.

## How It Works
- `../../app/server.js` uses `..` to climb out of the upload folder (path traversal) and overwrite files elsewhere.
- Reads have the same issue: `GET /files?name=../../etc/passwd`.
- Safer: generate your own name (random UUID) and keep the original only as metadata. If you must build a path from input, resolve it and verify it stays inside the intended directory.
- Also enforce size limits, check type by content, store outside the web root, and never execute uploads.

## Example
```js
const dir = path.resolve('uploads');
const safeName = crypto.randomUUID() + path.extname(file.originalname);
const dest = path.join(dir, safeName);
```
- The user doesn't control the name; check the extension against an allowlist. For reads, `path.resolve(dir, input)` must start with `dir + path.sep`.

## Watch Out
- Impact: overwritten code or config, secrets read from disk, an uploaded script that gets executed.
- `Content-Type` and extensions are client-controlled.

## Key Takeaways
- A filename is hostile input.
- Generate your own names.
- Verify the resolved path stays inside the upload directory.

## Remember
Treat filenames as hostile: generate your own and verify the final path.
