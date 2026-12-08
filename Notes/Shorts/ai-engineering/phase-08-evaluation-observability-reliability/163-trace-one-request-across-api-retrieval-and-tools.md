# Trace One Request Across API, Retrieval and Tools

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#163)
- **Why it matters:** An AI request touches many components, and only a connected trace shows where time and errors come from.

## Overview
One question may hit your API, a vector database, a reranker, the LLM and a tool. Separate logs are hard to join. A trace follows the whole request under one trace ID, made of nested spans, as in distributed tracing for microservices.

## Diagram
```text
request ------------------------------ 150 ms
  |-- retrieval --- 50 ms
  `-- llm ---------------- 100 ms
         `-- tool call --> llm again
trace_id passed to every span and downstream service
```
*A waterfall of nested spans: the longest bar shows where time goes.*

## How It Works
- At the entry point, create a trace ID and a root span.
- Each step starts a child span with start, duration and attributes (model, tokens, k, status).
- Pass the trace ID to downstream calls (HTTP header, queue message) so they join the trace.
- OpenTelemetry is the common standard; many LLM tools build on it.

## Example
```python
import time
from contextlib import contextmanager
@contextmanager
def span(name):
    t = time.time(); yield
    print(f"{name}: {(time.time()-t)*1000:.0f} ms")
with span("request"):
    with span("retrieval"): time.sleep(0.05)
    with span("llm"): time.sleep(0.10)
```
- Prints about 50, 100, then 150 ms. Real tools add IDs and parent links.

## Watch Out
- Tracing only the LLM call and missing retrieval and tools.
- Dropping the trace ID at queues and background jobs breaks the trace.

## Key Takeaways
- One request, one trace ID, many spans.
- The waterfall shows the slow or failing step at a glance.
- Propagate the ID across every boundary.

## Remember
One request, one trace ID, many spans: trace the whole path, not just the LLM call.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Coralogix: LLM tracing, waterfall of RAG spans](https://coralogix.com/blog/llm-tracing/) · credit: Coralogix
- [freeCodeCamp: end-to-end LLM observability in FastAPI with OpenTelemetry](https://www.freecodecamp.org/news/build-end-to-end-llm-observability-in-fastapi-with-opentelemetry/) · credit: freeCodeCamp
