# Why p95 and p99 Latency Matter

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#177)
- **Why it matters:** Averages hide the slow requests that real users actually remember and complain about.

## Overview
An average latency of 2 seconds can hide the fact that one request in twenty takes 15 seconds. Users experience individual requests, not averages. Percentiles such as p95 and p99 describe the slow tail that averages hide.

## How It Works
- p95 means 95% of requests were faster than this value and 5% were slower; p99 means 1% were slower.
- Collect latency for every request (a histogram, not just a mean), sort it, and read off the value below which 95% fall.
- Track p50 (typical), p95 and p99 separately.
- LLM tails come from long outputs, provider slowness, retries, cold starts, queueing and agent tool calls.
- Tails compound: a request that fans out to many calls is slow if any one of them is slow.

## Example
```python
lat = [1.1, 1.2, 1.0, 1.3, 1.1, 1.2, 1.0, 1.4, 1.2, 9.0]
lat.sort()
p90 = lat[int(0.9 * len(lat)) - 1]
print(sum(lat)/len(lat), p90, lat[-1])
```
Output: mean about 1.95, p90 1.4, max 9.0. The mean looks mediocre, the p90 looks great, and one request took 9 seconds. Only the full distribution tells the story (a tiny sample, for illustration).

## Watch Out
- Set SLOs on percentiles (for example p95 under a target), not the mean.
- Do not average percentiles across servers; compute them from raw histograms.
- Measure time-to-first-token separately from total time for streaming.
- Mitigate tails with timeouts, limited retries, smaller max output length and caching; alert on p95/p99 regressions after releases.

## Remember
Users live in the tail, so measure p95 and p99, not just the average.

## Script Overview
- **Hook:** "Your average latency looks fine, yet some users are furious."
  - Show: face-to-camera with a text overlay: average 2s
- **Point 1:** "p95 means ninety-five percent of requests were faster; the slowest five percent are the tail."
  - Show: hand-drawn sorted bar chart with the last bars circled
- **Point 2:** "LLM tails come from long outputs, retries, cold starts and slow providers."
  - Show: text overlay list of the four causes
- **Point 3:** "Set targets on percentiles, and never average percentiles across servers."
  - Show: text overlay: SLO p95 under target, with a crossed-out averaging of p95s
- **Example:** "Ten requests: mean 1.95 seconds, p90 1.4, but one took nine seconds."
  - Show: the Python snippet and its terminal output
- **Takeaway:** "Users live in the tail, so measure p95 and p99."
  - Show: face-to-camera with the Remember line as text overlay
