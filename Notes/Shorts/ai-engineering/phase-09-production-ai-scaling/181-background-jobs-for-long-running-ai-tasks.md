# Background Jobs for Long-Running AI Tasks

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#181)
- **Why it matters:** Long AI tasks (ingestion, reports, agents) cannot live inside a single HTTP request.

## Overview
Ingestion, large summaries and multi-step agents can run for minutes. HTTP requests time out, browsers disconnect and deploys kill work in progress. Background jobs separate accepting the work from doing it.

## Diagram
```text
 Client --POST--> API --enqueue--> Queue --pull--> Worker (slow AI work)
   <--202 + job_id--|                                |
 Client --GET /jobs/id--> API <-- status/result -- job store
```
*The API accepts and returns an ID. Workers do the slow part.*

## How It Works
- The API validates, saves a job record (status queued) and puts a message on a queue.
- It returns right away with a job ID, for example HTTP 202 Accepted.
- Separate workers pull jobs, run the AI work and update status and results.
- The client polls a status endpoint, or gets a webhook or SSE event.

## Example
```python
@app.post("/summaries", status_code=202)
async def create(doc_id: str):
    job_id = new_id()
    db.save(job_id, status="queued")
    queue.send({"job_id": job_id, "doc_id": doc_id})
    return {"job_id": job_id}
```
- Like a dry-cleaning ticket. `GET /summaries/{job_id}` later returns queued, running, done or failed.

## Watch Out
- Set per-job timeouts and maximum retries, and store errors so support can see what happened.
- Fire-and-forget tasks inside the web process vanish on restart.

## Key Takeaways
- Accept fast, work later, return a job ID.
- Workers scale separately from the API, on queue depth.
- Track every job's status.

## Remember
Hand the slow AI work to a queue and let the client check back.
