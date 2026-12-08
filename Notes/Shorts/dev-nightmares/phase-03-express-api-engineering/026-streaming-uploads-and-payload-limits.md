# One Upload Crashed the Server

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#26)
- **Why it matters:** Unbounded or buffered uploads let a single request exhaust memory or disk.

## Overview
Buffering uploads in memory or setting huge body limits lets one big or malicious request use up RAM. Safer is to stream uploads with enforced limits and reject early.

## How It Works
- Memory buffering (e.g. multer's `memoryStorage`) or huge limits let one request exhaust RAM.
- Multer with `dest` streams the file to disk instead of holding it in memory.
- `fileSize` rejects oversized files and `files` caps the count.
- For large files, stream straight to object storage (e.g. with busboy) or use presigned uploads.

## Example
```js
const upload = multer({
  dest: "/tmp/uploads",
  limits: { fileSize: 5 * 1024 * 1024, files: 1 },
});
app.post("/avatar", upload.single("file"), handler);
```
- The file goes to disk, capped at 5 MB and one file.

## Watch Out
- A few large uploads at once can cause out-of-memory crashes or fill the disk, a cheap denial-of-service vector.
- Validate the file type server-side too.

## Key Takeaways
- Uploads are not safe by default.
- Stream to disk or storage, never hold big files in memory.
- Set size limits and reject early.

## Remember
Stream uploads, set limits, and reject early.
