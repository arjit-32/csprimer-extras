# Load Testing an LLM API

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#176)
- **Why it matters:** LLM endpoints are slow and costly, so you must know how they behave under load before users find out.

## Overview
LLM calls take seconds, vary widely and cost money per token, so behaviour under concurrent users is hard to guess. Load testing shows how many users you can serve with acceptable latency and errors, and what breaks first. Without it, the first real traffic spike is your test.

## Diagram
```text
+-----------+     +-----------+     +------------------+
| Load tool | --> | Your API  | --> | Stub (sleep 2s)  |
| (k6, etc) |     | queues,   |     | cheap, for your  |
| ramps load|     | pools     |     | system's limits  |
+-----------+     +-----------+     +------------------+
                        |
                        +-------->  Real provider (brief run:
                                    rate-limit behaviour)
```
*Test your system against a stub; touch the real provider only briefly.*

## How It Works
- Define realistic traffic: request mix, prompt and answer lengths, streaming or not, and a ramp-up pattern.
- Ramp load gradually; record latency percentiles, error rate, throughput and time-to-first-token for streaming.
- Find the knee: the load where latency climbs sharply or errors start.
- Identify the bottleneck: your CPU, connection pool, database, vector store or the provider rate limit.
- Test against a mock model to measure your own system cheaply; run a small test on the real provider only to validate limits.

## Example
```python
@app.post("/fake-llm")
async def fake():
    await asyncio.sleep(2)   # pretend model latency
    return {"text": "ok"}
```
Point a load tool (such as Locust or k6) at your API configured to use this stub. You test queuing, concurrency and timeouts without paying for tokens. Then repeat briefly with the real provider to see rate-limit behaviour.

## Watch Out
- A full-scale test on a real model can be expensive; tell the provider or use test quotas for heavy traffic.
- Include worst-case long prompts, not just averages.
- Repeating one short prompt gives unrealistically fast results (caches, short outputs).
- Re-run before launches and after major changes.

## Remember
Load test with a stub to learn your system's limits, and with the real model only to learn the provider's.

## Script Overview
- **Hook:** "Your LLM API works for one user. What about two hundred?"
  - Show: face-to-camera, then a text overlay reading 1 user vs 200 users
- **Point 1:** "Model calls are slow and costly, so load creates queues and cascading timeouts."
  - Show: the diagram, highlighting the API box
- **Point 2:** "Ramp traffic gradually and find the knee where latency suddenly climbs."
  - Show: hand-sketched latency-versus-users curve with the knee circled
- **Point 3:** "Then find what breaks first: your servers, database or the provider limit."
  - Show: the diagram, pointing at each box in turn
- **Example:** "A fake endpoint that sleeps two seconds lets you test without paying for tokens."
  - Show: the stub code block, then a load tool terminal run
- **Takeaway:** "Load test with a stub for your system, the real model only for its limits."
  - Show: face-to-camera with the Remember line as text overlay
