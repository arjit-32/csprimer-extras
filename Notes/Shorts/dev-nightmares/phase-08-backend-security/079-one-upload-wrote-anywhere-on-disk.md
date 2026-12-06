# One Upload Wrote Anywhere on Disk

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#79)
- **Why it matters:** Trusting a client-supplied filename can let attackers overwrite files or upload executable content.

## Overview
A filename from an upload is user input. Trusting it can let attackers overwrite files or plant executable content.

## How It Works
- Misconception: a filename is just a name, so save it as given.
- `../../app/server.js` uses `..` to climb out of the upload folder (path traversal) and overwrite files elsewhere.
- Reads have the same issue: `GET /files?name=../../etc/passwd`.
- Safer: generate your own name (random id or UUID) and keep the original only as metadata. If building paths from input, resolve the full path and verify it's inside the intended directory.
- Also enforce size limits, check type by content (not just header or extension), store outside the web root or in object storage, and never execute uploads.

## Example
```js
const path = require('path');
const crypto = require('crypto');

const dir = path.resolve('uploads');
const safeName = crypto.randomUUID() + path.extname(file.originalname);
const dest = path.join(dir, safeName);
```
`randomUUID()` gives a name the user doesn't control; `extname` keeps only the extension (check it against an allowlist). For reads, `path.resolve(dir, input)` and verify the result starts with `dir + path.sep`.

## Watch Out
- Impact: overwritten code or config, secrets read from disk, an uploaded script that gets executed.
- `Content-Type` and extensions are client-controlled.

## Remember
Treat filenames as hostile: generate your own and verify the final path.

## Script Overview
- **Hook:** "One uploaded filename can overwrite your server code."
  - Show: Face-to-camera, then a text overlay of `../../app/server.js`.
- **Point 1:** "Double dots climb out of the upload folder; that's path traversal."
  - Show: Folder tree diagram on screen with an arrow climbing out of `uploads/`.
- **Point 2:** "Generate your own filename and check the path stays inside the upload directory."
  - Show: Code editor on the `randomUUID()` and `path.resolve` lines.
- **Point 3:** "Also limit file size and check the type by content, not extension."
  - Show: Text overlay listing: size limit, content check, store outside web root.
- **Example:** "A random UUID name joined onto a resolved uploads directory."
  - Show: The code block in Example; highlight `safeName`.
- **Takeaway:** "A filename is user input; never trust it."
  - Show: Face-to-camera with the Remember line as a text overlay.
