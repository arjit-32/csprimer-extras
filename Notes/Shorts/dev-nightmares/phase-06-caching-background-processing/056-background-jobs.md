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
- **Misconception:** The API should finish all the work before it responds.
- **Reality:** If the client disconnects or the server restarts mid-request, the work is lost.
- The API stores a job in a Redis-backed queue and returns right away, often 202 Accepted with a job id.
- A separate worker process picks it up and runs it, with retries on failure.
- The client can poll or be notified using the job id.

## Example
```js
// API: enqueue and return fast (BullMQ)
app.post('/reports', async (req, res) => {
  const job = await reportQueue.add('generate', req.body);
  res.status(202).json({ jobId: job.id });
});
// Worker process: new Worker('reports', async job => buildReport(job.data))
```
The API returns instantly; the worker builds the report separately.

## Watch Out
- Slow requests time out, and CPU-heavy work blocks the event loop.
- Work is lost on deploys if it lives inside the request.
- Failures can be retried without involving the user.

## Remember
If it's slow or can be retried later, queue it and respond immediately.

## Script Overview
- **Hook:** "The report endpoint timed out every single time."
  - Show: Overlay of a 504 gateway timeout.
- **Point 1:** "Slow work inside a request is fragile and blocks the user."
  - Show: Text overlay: 'Deploy mid-request = lost work'.
- **Point 2:** "Enqueue a job and return 202 with a job id."
  - Show: Diagram: the 202 + id arrow back to the client.
- **Point 3:** "A separate worker runs it, with retries."
  - Show: Diagram: the worker box.
- **Example:** "A BullMQ queue add in the API, a Worker in another process."
  - Show: The Example code block.
- **Takeaway:** "If it's slow or retryable, queue it and respond immediately."
  - Show: Remember line as text overlay.
