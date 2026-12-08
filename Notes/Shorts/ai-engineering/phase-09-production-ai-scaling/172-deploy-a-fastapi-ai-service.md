# Deploy a FastAPI AI Service

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#172)
- **Why it matters:** An AI feature is only useful once it is reachable, observable and safe behind a real API.

## Overview
`uvicorn --reload` on a laptop is not a service. Production needs replicas behind a load balancer, health checks, validated config, timeouts and graceful shutdown. Without them a slow LLM call blocks requests and the load balancer cannot tell whether the app is healthy.

## Diagram
```text
 users --> load balancer --> container 1 (uvicorn + FastAPI)
           (checks /health)  container 2 ...
                                  |  timeout set
                                  v
                            model provider
```
*Traffic goes only to healthy replicas, and outbound calls have timeouts.*

## How It Works
- Run uvicorn in a container, several replicas behind a load balancer.
- Use `async def` endpoints and an async HTTP client so waiting on the model does not block other requests.
- Load config and keys from environment variables, validated at startup.
- Set explicit timeouts on model calls, and handle shutdown signals so in-flight requests finish.

## Example
```python
from fastapi import FastAPI
app = FastAPI()

@app.get("/health")
async def health():
    return {"status": "ok"}
```
- The load balancer polls `/health` and stops sending traffic to unhealthy copies.
- Keep it cheap: it must not call the LLM provider.

## Watch Out
- A sync blocking call inside an `async def` endpoint stalls the whole event loop.
- Streaming (SSE) needs proxy and load balancer timeouts that allow long-lived connections.

## Key Takeaways
- A service is replicas, health checks, timeouts and config, not just code that runs.
- Never block the event loop while waiting on a model.
- Health checks must be cheap and must not depend on the provider.

## Remember
Production is health checks, timeouts, config and graceful shutdown.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [FastAPI docs: server workers and deployment](https://fastapi.tiangolo.com/deployment/server-workers/?h=workers) · credit: FastAPI docs
