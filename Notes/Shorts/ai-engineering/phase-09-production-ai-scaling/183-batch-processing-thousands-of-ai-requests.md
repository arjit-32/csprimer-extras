# Batch Processing Thousands of AI Requests

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#183)
- **Why it matters:** Bulk jobs like classifying or embedding a whole corpus need throughput and cost control, not low latency.

## Overview
A plain loop over 50,000 documents is slow and fragile, and one crash can lose hours of work. Batch design uses capped parallelism, saves progress and treats failures per item.

## How It Works
- Process items concurrently, with a cap that respects provider limits.
- Record per-item status (pending, done, failed) so a restart resumes instead of starting over.
- Retry failed items a limited number of times and collect final failures for review.
- For non-urgent work, consider the provider's discounted asynchronous batch API, and send multiple inputs per embedding request. Check current terms and limits.

## Example
```python
sem = asyncio.Semaphore(8)
async def one(item):
    async with sem:
        try:    return item.id, await classify(item.text)
        except Exception as e: return item.id, e

results = await asyncio.gather(*(one(i) for i in pending))
```
- Eight at a time, errors captured per item. Save results, then re-run only what is still pending.

## Watch Out
- Estimate cost first: items times average tokens times price.
- Keep batch work off interactive capacity with separate limits or off-peak runs.

## Key Takeaways
- Bounded parallelism, per-item status, checkpoints.
- Never make a batch all-or-nothing.
- Estimate cost before you press go.

## Remember
Process in bounded parallel, track every item, and resume instead of restarting.
