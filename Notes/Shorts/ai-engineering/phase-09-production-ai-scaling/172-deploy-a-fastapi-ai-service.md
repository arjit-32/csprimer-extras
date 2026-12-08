# Deploy a FastAPI AI Service

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#172)
- **Why it matters:** An AI feature is only useful once it is reachable, observable and safe behind a real API.

## Overview
A notebook or `uvicorn --reload` on a laptop is not a service. Production needs multiple workers, health checks, per-environment config, timeouts and graceful shutdown. Without them a slow LLM call blocks requests, deploys drop in-flight calls, and the load balancer cannot tell whether the app is healthy.

## Diagram
```text
 users --> +---------------+     +-------------------+
            | load balancer | --> | container 1       |
            | (checks       |     | uvicorn + FastAPI |
            |  /health)     |     +-------------------+
            +---------------+     | container 2 ...   |
                                  +---------+---------+
                                            | timeout set
                                            v
                                      model provider
```
*The load balancer sends traffic only to healthy replicas, and outbound calls have timeouts.*

## How It Works
- FastAPI is the app, uvicorn (one or more workers) runs it in a container, and a load balancer sends traffic to healthy copies.
- Use `async def` endpoints and an async HTTP client so waiting on the model does not block other requests.
- Expose `/health` (process is up) and optionally `/ready` (dependencies reachable); keep readiness separate from liveness.
- Load config and keys from environment variables, validated at startup (e.g. Pydantic settings).
- Set explicit timeouts on outbound model calls and at the load balancer, and handle shutdown signals so in-flight requests finish.

## Example
```python
from fastapi import FastAPI
app = FastAPI()

@app.get("/health")
async def health():
    return {"status": "ok"}
```
The load balancer polls `/health`; unhealthy copies stop receiving traffic. A cheap health check must not call the LLM provider, which costs money and would fail if the provider blips.

## Watch Out
- Sync blocking calls inside async endpoints stall the event loop.
- A health check that calls the model on every probe.
- Streaming (SSE) improves perceived latency but needs proxy and load balancer timeouts that allow long-lived connections.
- Run several replicas, roll out gradually, and add request IDs and structured logs from day one.

## Remember
Production is not just code that runs; it is health checks, timeouts, config and graceful shutdown.

## Script Overview
- **Hook:** "Your AI endpoint works locally. Now ten users hit it at once."
  - Show: Face-to-camera, then a text overlay of ten parallel requests.
- **Point 1:** "Run uvicorn in containers behind a load balancer, with several replicas."
  - Show: The request-path diagram.
- **Point 2:** "Use async endpoints so slow model calls do not block other requests."
  - Show: Editor showing async def with an await.
- **Point 3:** "Add health checks, timeouts, validated config and graceful shutdown."
  - Show: Diagram: the health and timeout labels highlighted.
- **Example:** "A health endpoint returns ok without ever calling the LLM provider."
  - Show: The Example code block, then a curl to /health returning ok.
- **Takeaway:** "Production means health checks, timeouts, config and graceful shutdown."
  - Show: Face-to-camera with the Remember line as a text overlay.
