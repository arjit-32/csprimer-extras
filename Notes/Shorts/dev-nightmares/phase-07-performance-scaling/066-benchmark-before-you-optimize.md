# Benchmark Before You Optimize

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#66)
- **Why it matters:** Unmeasured optimizations add complexity and often change nothing, or make things worse.

## Overview
Rewriting code that "looks slow" without a baseline often changes nothing, or makes things worse. Benchmarking turns performance work from guessing into comparing numbers.

## How It Works
- The loop: measure a baseline, change one thing, measure again, compare.
- For HTTP, use a load tool like `autocannon` or `k6` and read latency percentiles (p95, p99), not just the average.
- Micro-benchmarks mislead: JIT warmup, dead-code elimination and unrealistic data skew them.
- Use realistic payloads and concurrency on the same machine and setup each run.

## Example
```bash
npx autocannon -c 50 -d 20 http://localhost:3000/orders
```
- 50 concurrent connections for 20 seconds; the output shows requests per second and latency percentiles. Run it before and after.

## Watch Out
- Teams ship "optimizations" that hurt readability while the real bottleneck (often I/O) is untouched.
- Averages hide tail latency; check p99.

## Key Takeaways
- Get a baseline before changing anything.
- Change one thing at a time and compare.
- Judge by percentiles, not averages.

## Remember
No baseline, no optimization.
