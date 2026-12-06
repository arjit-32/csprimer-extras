# One Upload Crashed the Server

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#26)
- **Why it matters:** Unbounded or buffered uploads let a single request exhaust memory or disk.

## Overview
Buffering uploads in memory or setting huge body limits lets one big or malicious request use up RAM. Safer is to stream uploads with enforced limits and reject early.

## How It Works
- **Misconception:** uploads are just another request that Express handles safely by default.
- **Reality:** memory buffering (e.g. multer's `memoryStorage`) or huge limits make one request able to exhaust RAM.
- Multer with `dest` streams the file to disk instead of holding it in memory.
- `fileSize` aborts oversized requests and `files` caps the count.
- For large files, stream straight to object storage (e.g. with busboy) or use presigned uploads.

## Example
```js
const upload = multer({
  dest: "/tmp/uploads",
  limits: { fileSize: 5 * 1024 * 1024, files: 1 },
});
app.post("/avatar", upload.single("file"), handler);
```
The file goes to disk, capped at 5 MB and one file.

## Watch Out
- A few large uploads at once can cause out-of-memory crashes or fill the disk.
- It is a cheap denial-of-service vector.
- Validate the file type server-side too.

## Remember
Stream uploads, set limits, and reject early.

## Script Overview
- **Hook:** "One upload request just took down the whole server."
  - Show: Terminal: memory climbing and the process crashing.
- **Point 1:** "Buffering uploads in memory lets one request use all your RAM."
  - Show: Text overlay: `memoryStorage` marked as risky.
- **Point 2:** "Stream to disk or object storage instead of holding files in memory."
  - Show: Text overlay: `dest` option, then busboy or presigned uploads.
- **Point 3:** "Set `fileSize` and `files` limits so oversized requests are rejected early."
  - Show: Code: the `limits` object from the Example.
- **Example:** "The file goes to disk, capped at 5 MB and one file."
  - Show: The Example code block, then a rejected oversized upload.
- **Takeaway:** "Stream uploads, set limits, and reject early."
  - Show: Face-to-camera with the Remember line as text.
