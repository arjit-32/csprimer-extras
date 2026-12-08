# Batch Processing Thousands of AI Requests

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#183)
- **Why it matters:** Bulk jobs like classifying or embedding a whole corpus need throughput and cost control, not low latency.

## Overview
Processing 50,000 documents with a simple loop is slow and fragile, and one failure can lose hours of work. Batch design uses parallelism within limits, saves progress and treats failures per item.

## How It Works
- Split the input into items and group them into manageable batches.
- Process items concurrently with a cap that respects provider limits.
- Record per-item status (pending, done, failed) so a restart resumes instead of starting over.
- Retry failed items a limited number of times; collect final failures for review.
- Where available, use the provider's discounted asynchronous batch API for non-urgent work, and send multiple inputs per embedding request (check provider limits).

## Example
```python
sem = asyncio.Semaphore(8)
async def one(item):
    async with sem:
        try:
            return item.id, await classify(item.text)
        except Exception as e:
            return item.id, e

results = await asyncio.gather(*(one(i) for i in pending))
```
Eight at a time, errors captured per item. Save `results` to storage, then re-run only the items still pending.

## Watch Out
- Keep batch work off interactive capacity: separate limits or off-peak windows.
- Estimate cost first: items times average tokens times price.
- Checkpoint frequently and log counts of done, failed and remaining.
- Avoid all-or-nothing batches; provider batch APIs trade latency for lower price, so confirm current terms in the provider docs.

## Remember
Process in bounded parallel, track every item, and resume from checkpoints instead of restarting.

## Script Overview
- **Hook:** "One failure at item 40,000 should not cost you the whole run."
  - Show: face-to-camera with a text overlay: 40,000 / 50,000
- **Point 1:** "Run items concurrently, but under a cap that respects provider limits."
  - Show: text overlay: concurrency cap of 8
- **Point 2:** "Track per-item status so restarts resume and failures stay isolated."
  - Show: text overlay: pending, done, failed status list
- **Point 3:** "Use provider batch APIs for non-urgent work, and estimate cost first."
  - Show: text overlay: items x tokens x price
- **Example:** "A semaphore of eight with errors captured per item; rerun only the pending ones."
  - Show: the asyncio code block in the editor
- **Takeaway:** "Bounded parallelism, per-item tracking, resume from checkpoints."
  - Show: face-to-camera with the Remember line as text overlay
