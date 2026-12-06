# Background Jobs for Long-Running AI Tasks

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#181)
- **Why it matters:** Long AI tasks (ingestion, reports, agents) cannot live inside a single HTTP request.

## Overview
Document ingestion, large summaries and multi-step agents can run for minutes. HTTP requests time out, browsers disconnect and deploys kill work in progress. Background jobs decouple accepting the work from doing it.

## Diagram
```text
  Client                API              Queue          Worker
    |  POST /summarize     |                 |              |
    |--------------------->|-- enqueue ----->|              |
    |<-- 202 + job_id -----|                 |-- pull ----->|
    |                      |                 |     (slow AI work)
    |  GET /jobs/{id}      |                 |              |
    |--------------------->|<-- status/result from job store |
    |<-- 200 {result} -----|                 |              |
```
*The API accepts and returns an ID; workers do the slow part.*

## How It Works
- The API validates the request, creates a job record (status queued) and puts a message on a queue.
- It returns immediately with a job ID (for example HTTP 202 Accepted).
- Separate worker processes pull jobs, run the AI work and update status and results.
- The client polls a status endpoint, or is notified by webhook, websocket or server-sent events.
- Workers scale independently from the API.

## Example
```python
@app.post("/summaries", status_code=202)
async def create(doc_id: str):
    job_id = new_id()
    db.save(job_id, status="queued")
    queue.send({"job_id": job_id, "doc_id": doc_id})
    return {"job_id": job_id}
```
Like a dry-cleaning ticket: the caller gets an ID instantly, a worker later sets status to running then done or failed, and `GET /summaries/{job_id}` returns the status and, when ready, the result.

## Watch Out
- Store progress and errors so users and support can see what happened.
- Set per-job timeouts and maximum retries.
- Do not run long work in the web process with fire-and-forget tasks; they vanish on restart.
- Scale workers on queue depth, protect the provider with concurrency limits, and use separate queues for urgent and bulk work.

## Remember
Accept the request fast, hand the slow AI work to a queue and workers, and let the client check back.

## Script Overview
- **Hook:** "Your AI task takes five minutes, but HTTP times out in thirty seconds."
  - Show: face-to-camera, then a timeout error screenshot from a terminal
- **Point 1:** "The API queues a job and returns a job ID immediately."
  - Show: the diagram, highlighting the API and 202 arrow
- **Point 2:** "Separate workers do the work and update status and results."
  - Show: the diagram, highlighting queue, worker and job store
- **Point 3:** "Clients poll or get notified, and workers scale independently from the API."
  - Show: the diagram, highlighting the GET status arrow
- **Example:** "A POST returns 202 with a job_id while a worker handles the summary."
  - Show: the FastAPI code block, then a curl call in the terminal
- **Takeaway:** "Accept fast, queue the slow work, and let the client check back."
  - Show: face-to-camera with the Remember line as text overlay
