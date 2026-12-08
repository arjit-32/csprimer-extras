# Load Testing an LLM API

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#176)
- **Why it matters:** LLM endpoints are slow and costly, so you must know how they behave under load before users find out.

## Overview
LLM calls take seconds, vary widely and cost per token. A load test shows how many users you can serve with acceptable latency and errors, and what breaks first. Without it, your first traffic spike is the test.

## Diagram
```text
 load tool --> your API --> stub (sleeps 2s)   <- your limits, cheap
 (k6, Locust)       \--> real provider, briefly <- provider limits
```
*Test your system against a stub. Touch the real provider only briefly.*

## How It Works
- Use realistic traffic: prompt and answer lengths, streaming or not, a gradual ramp-up.
- Record latency percentiles, error rate, throughput and time-to-first-token.
- Find the knee, the load where latency climbs or errors start, then find the bottleneck: your CPU, connection pool, database or the provider limit.
- Use a mock model for your own system and a short real run for rate-limit behaviour.

## Example
```python
@app.post("/fake-llm")
async def fake():
    await asyncio.sleep(2)   # pretend model latency
    return {"text": "ok"}
```
- Point Locust or k6 at your API wired to this stub. You test queuing, concurrency and timeouts without paying for tokens.

## Watch Out
- One short repeated prompt is unrealistically fast. Include worst-case long prompts.
- A full-scale test on a real model is expensive and may hit provider limits.

## Key Takeaways
- Load test with a stub to learn your limits and with the real model to learn the provider's.
- Find the knee and the bottleneck, not just an average.
- Re-run before launches and big changes.

## Remember
A stub shows your limits. The real model shows the provider's.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Grafana k6 guide: API load testing](https://grafana.com/docs/k6/latest/testing-guides/api-load-testing) · credit: Grafana Labs
