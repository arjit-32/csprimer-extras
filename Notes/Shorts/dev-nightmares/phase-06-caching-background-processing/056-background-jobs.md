# Stop Doing Heavy Work Inside APIs

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#56)
- **Why it matters:** Slow work inside a request blocks users, ties up resources and fails with the connection.

## Overview
Report generation, emails, image processing and third-party calls make requests slow and fragile. The API should enqueue a job and respond immediately, leaving a worker to do the work.

## Diagram
```text
 Client --POST--> API --enqueue--> Redis queue --> Worker
    ^              |                                 |
    +--202 + id----+                    runs job, retries on failure
```
*The API answers immediately while a separate worker does the slow part.*

## How It Works
- If the client disconnects or the server restarts mid-request, in-request work is lost.
- The API stores a job in a queue and returns right away, often 202 Accepted with a job id.
- A separate worker process runs it, with retries on failure.
- The client polls or is notified using the job id.

## Example
```js
// API: enqueue and return fast (BullMQ)
const job = await reportQueue.add('generate', req.body);
res.status(202).json({ jobId: job.id });
// Worker: new Worker('reports', async job => buildReport(job.data))
```

## Watch Out
- CPU-heavy work in the request blocks the event loop, and slow requests time out.
- Work inside a request is lost on deploys.

## Key Takeaways
- Enqueue slow work and answer fast.
- A worker runs it with retries.
- The job id lets the client check on it.

## Remember
If it's slow or can be retried later, queue it and respond immediately.
