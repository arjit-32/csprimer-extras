# Benchmark Before You Optimize

- **Series:** Dev Nightmares → Phase 7 — Node.js Performance & Scaling (#66)
- **Why it matters:** Unmeasured optimizations add complexity and often change nothing, or make things worse.

## Overview
Rewriting code that "looks slow" without a baseline often changes nothing, or makes things worse. Benchmarking turns performance work from guessing into comparing numbers.

## How It Works
- Misconception: this code looks slow, so rewriting it will speed up the API.
- Loop: measure a baseline, change one thing, measure again, compare.
- For HTTP, use load tools like `autocannon` or `k6` and read latency percentiles (p95, p99), not just the average.
- Micro-benchmarks mislead because of JIT warmup, dead-code elimination and unrealistic data.
- Use realistic payloads and concurrency, ideally in an environment like production.

## Example
```bash
npx autocannon -c 50 -d 20 http://localhost:3000/orders
```
50 concurrent connections for 20 seconds; output shows requests per second and latency percentiles. Run it before and after on the same machine.

## Watch Out
- Teams ship "optimizations" that hurt readability and gain nothing while the real bottleneck (often I/O) is untouched.
- Averages hide tail latency; check p99.
- Compare only runs on the same machine and setup.

## Remember
No baseline, no optimization.

## Script Overview
- **Hook:** "You rewrote the function to be faster. Did you check?"
  - Show: Face-to-camera holding a before-and-after code diff.
- **Point 1:** "Measure a baseline, change one thing, then measure again."
  - Show: Text overlay listing the loop: baseline, change, measure, compare.
- **Point 2:** "Use a load tool like autocannon with realistic concurrency."
  - Show: Terminal with the `npx autocannon` command running.
- **Point 3:** "Look at p99, not just the average, because averages hide slow requests."
  - Show: Terminal output zoomed in on the latency percentiles table.
- **Example:** "Fifty connections for twenty seconds, run before and after the change."
  - Show: The code block in Example; show two autocannon results side by side.
- **Takeaway:** "If you didn't measure it, you didn't optimize it."
  - Show: Face-to-camera with the Remember line as a text overlay.
