# Measure Tokens, Cost, Latency and Errors

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#164)
- **Why it matters:** LLM features have usage-based cost and variable latency, so you must track them like any production resource.

## Overview
Cost scales with tokens, so a prompt change that adds long context can double the bill with no error. Averages also hide the slow tail users actually feel. Treat the LLM as a metered API and track it per feature, model and tenant.

## How It Works
- **Tokens:** input and output counts per request, usually in the API response.
- **Cost:** tokens x price, with input and output priced differently. Made-up prices: 2,000 in at $1/M plus 500 out at $4/M = $0.004.
- **Latency:** p50 is typical; p95 and p99 show the tail. Add time to first token if streaming.
- **Errors by type:** 429, timeouts, 5xx, invalid output. Retries are billed again, so count them.

## Example
```python
latencies = [1.1, 1.2, 1.0, 1.3, 1.1, 1.2, 1.4, 1.1, 1.2, 9.5]
avg = sum(latencies) / len(latencies)             # 2.01
p50 = sorted(latencies)[len(latencies) // 2]      # 1.2
print(round(avg, 2), p50, max(latencies))         # 2.01 1.2 9.5
```
- The 2.01 s average describes nobody: most take 1.2 s, one takes 9.5 s.

## Watch Out
- Tracking only average latency.
- Not tagging requests by feature, so you cannot tell what drives cost.

## Key Takeaways
- Tokens drive cost; count them on every request.
- Use p50 and p95, never just the average.
- Tag by feature, model and prompt version.

## Remember
Measure p50 and p95, count tokens and retries, and tag everything so you can find what changed.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [OpenObserve: monitor LLM apps in production (tokens, cost, latency)](https://openobserve.ai/blog/monitor-llm-apps-production/) · credit: OpenObserve
