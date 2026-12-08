# The Same Job Ran Twice

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#36)
- **Why it matters:** Most queues guarantee at-least-once delivery, so handlers must survive running more than once.

## Overview
Most queue systems deliver at-least-once, so a job can run again after a crash, timeout or redelivery. Handlers must therefore be idempotent.

## How It Works
- If a worker crashes before acknowledging, or a message is redelivered, the job runs again.
- Exactly-once is generally not achievable end to end.
- Record a processed marker with the side effect, or make the operation naturally repeatable.
- A unique constraint on the job id makes a second insert fail, so duplicates are skipped.

## Example
```js
async function handle(job) {
  // unique constraint on job_id makes the second insert fail
  const ok = await db.insertIfAbsent('processed_jobs', job.id);
  if (!ok) return;                  // already handled, skip
  await sendInvoiceEmail(job.data);
}
```

## Watch Out
- Marking before the side effect can skip a job that crashed halfway. Ideally do both in one transaction, or make the side effect idempotent.
- Duplicate emails, double refunds and repeated webhooks are the symptoms.

## Key Takeaways
- At-least-once delivery means duplicates will happen.
- Dedupe with a unique job id or a repeatable operation.
- Mark and act together, not separately.

## Remember
Design every job handler to be safe to run twice.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Idempotent Consumer pattern](https://microservices.io/patterns/communication-style/idempotent-consumer.html) · credit: Chris Richardson / microservices.io
