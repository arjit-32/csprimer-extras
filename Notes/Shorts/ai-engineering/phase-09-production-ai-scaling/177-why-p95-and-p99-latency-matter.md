# Why p95 and p99 Latency Matter

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#177)
- **Why it matters:** Averages hide the slow requests that real users actually remember and complain about.

## Overview
A mean of 2 seconds can hide that one request in ten takes 10. Users live through individual requests, not averages. Percentiles describe the slow tail.

## How It Works
- p95 means 95% of requests were this fast or faster, and 5% were slower. p99 leaves 1% slower. p50 is the typical request.
- Record every request's latency (a histogram), sort it, and read the value at that position.
- LLM tails come from long outputs, provider slowness, retries, cold starts, queueing and agent tool calls.
- Tails compound: a request that fans out to many calls is slow if any one is slow.

## Example
```text
100 requests: 90 take 1s, 10 take 10s
mean = 1.9s   p50 = 1s   p95 = 10s   p99 = 10s
```
- The mean looks fine and p50 looks great. p95 shows one in ten users waits 10 seconds.

## Watch Out
- Do not average percentiles across servers. Compute them from raw histograms.
- Measure time-to-first-token separately from total time for streaming.

## Key Takeaways
- Set SLOs on p95 or p99, not the mean.
- Track p50, p95 and p99 together.
- Cut tails with timeouts, limited retries, output caps and caching.

## Remember
Users live in the tail, so measure p95 and p99.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Redis: p95 latency, why averages lie](https://redis.io/blog/p95-latency/) · credit: Redis
