# The Same Job Ran Twice

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#36)
- **Why it matters:** Most queues guarantee at-least-once delivery, so handlers must survive running more than once.

## Overview
Most queue systems deliver at-least-once, so a job can run again after a crash, timeout or redelivery. Handlers must therefore be idempotent.

## How It Works
- **Misconception:** A job in the queue runs exactly once.
- **Reality:** If a worker crashes, times out or a message is redelivered, the job runs again. Exactly-once is generally not achievable end to end.
- Record a processed marker atomically with the side effect, or make the operation naturally repeatable.
- A unique constraint on the job id makes the second insert fail, so duplicates are skipped.

## Example
```js
async function handle(job) {
  // unique constraint on job_id makes the second insert fail
  const ok = await db.insertIfAbsent('processed_jobs', job.id);
  if (!ok) return;            // already handled, skip
  await sendInvoiceEmail(job.data);
}
```
The first run inserts the id and continues; a duplicate finds the id and returns.

## Watch Out
- Marking before the side effect can skip a job that crashed halfway; ideally do both in one transaction or make the side effect itself idempotent.
- Duplicate emails, double refunds and repeated webhooks are the symptoms.

## Remember
Design every job handler to be safe to run twice.

## Script Overview
- **Hook:** "The invoice email went out twice. The job only ran once, right?"
  - Show: Face to camera, overlay: 'Sent x2'.
- **Point 1:** "Most queues promise at-least-once delivery, not exactly-once."
  - Show: Text overlay: 'at-least-once'.
- **Point 2:** "Crashes, timeouts and redelivery all run the job again."
  - Show: Text overlay listing the three causes.
- **Point 3:** "Record a unique processed marker so duplicates are skipped."
  - Show: Highlight insertIfAbsent in the Example code block.
- **Example:** "Insert the job id first; if it already exists, return."
  - Show: The handle function from the Example block.
- **Takeaway:** "Design every job handler to be safe to run twice."
  - Show: Remember line as text overlay.
