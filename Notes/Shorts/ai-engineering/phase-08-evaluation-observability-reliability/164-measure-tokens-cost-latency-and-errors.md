# Measure Tokens, Cost, Latency and Errors

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#164)
- **Why it matters:** LLM features have usage-based cost and variable latency, so you must track them like any production resource.

## Overview
Cost scales with tokens, so a prompt change that adds long context can double the bill with no code error. Averages also hide the slow tail requests users actually feel. Treat the LLM like a metered API: track usage, latency, failures and cost per request, broken down by feature, model and tenant.

## How It Works
- **Tokens:** input and output counts per request, usually in the API response.
- **Cost:** tokens x price per token; input and output are often priced differently, so check current pricing. Illustrative (made-up prices): 2,000 input at $1/M plus 500 output at $4/M = $0.002 + $0.002 = $0.004 per request.
- **Latency:** total time, plus time to first token when streaming. p50 is the typical request; p95/p99 show the tail that averages hide.
- **Errors by type:** rate limits (429), timeouts, 5xx, invalid output, guardrail blocks.
- **Breakdowns:** by model, prompt version, endpoint and tenant; also cache hit rate, retries and tool calls per request.

## Example
```python
latencies = [1.1, 1.2, 1.0, 1.3, 1.1, 1.2, 1.4, 1.1, 1.2, 9.5]
avg = sum(latencies) / len(latencies)
p50 = sorted(latencies)[len(latencies) // 2]
print(round(avg, 2), p50, max(latencies))
```
Output: `2.01 1.2 9.5`. The 2.01 s average describes nobody: most take about 1.2 s and one takes 9.5 s.

## Watch Out
- Tracking only average latency.
- Not tagging requests by feature, so you cannot tell what drives cost.
- Retried requests are billed again, so count them.
- Set per-request token limits and daily cost alerts, and watch cost per successful answer, not only total spend.

## Remember
Measure p50 and p95, count tokens and retries, and tag everything so you can find what changed.

## Script Overview
- **Hook:** "Your bill doubled and no code failed. How?"
  - Show: Face-to-camera with a text overlay of a doubled cost chart label.
- **Point 1:** "Cost is tokens times price, and long context drives it."
  - Show: Text overlay of the 2,000 in plus 500 out arithmetic.
- **Point 2:** "Use percentiles: p50 for typical, p95 and p99 for the slow tail."
  - Show: Overlay: p50 1.2 s, p95 9.5 s.
- **Point 3:** "Track errors by type and tag everything by feature, model and tenant."
  - Show: Overlay list of tags and error types.
- **Example:** "Nine requests near 1.2 seconds and one at 9.5 give a misleading 2-second average."
  - Show: The Example code block and its output, 2.01 1.2 9.5.
- **Takeaway:** "Measure percentiles, count tokens and retries, tag everything."
  - Show: Face-to-camera with the Remember line as a text overlay.
