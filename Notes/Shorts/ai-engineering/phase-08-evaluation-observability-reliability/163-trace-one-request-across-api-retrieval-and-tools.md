# Trace One Request Across API, Retrieval and Tools

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#163)
- **Why it matters:** An AI request touches many components, and only a connected trace shows where time and errors come from.

## Overview
One user question may hit your API, a vector database, a reranker, the LLM, a tool and the LLM again. Separate logs for each are hard to join, so "why was this slow?" has no clear answer. A trace is the whole journey of one request, linked by a shared trace ID, as in distributed tracing for microservices.

## Diagram
```text
request ------------------------------------------ 150 ms
  |-- retrieval --- 50 ms
  |                |-- embed query
  |                `-- vector search
  |-- llm ---------------- 100 ms
  |                `-- tool call --> llm again

trace_id = t-123 is passed to every span, including downstream
services (HTTP header) and queue workers.
```
*A waterfall of nested spans: the longest bar shows where time goes.*

## How It Works
- At the entry point, create a trace ID and a root span.
- Each step starts a child span (start, duration, attributes such as model, tokens, k, status).
- **Context propagation:** pass the trace ID to downstream calls, e.g. in an HTTP header, so other services join the trace.
- A backend shows the waterfall view: find the longest span, the failing span, repeated calls, and where tokens or cost accumulate.
- OpenTelemetry is a common standard, and many LLM tracing tools build on it or similar concepts.

## Example
```python
import time
from contextlib import contextmanager

@contextmanager
def span(name):
    start = time.time()
    yield
    print(f"{name}: {(time.time()-start)*1000:.0f} ms")

with span("request"):
    with span("retrieval"): time.sleep(0.05)
    with span("llm"): time.sleep(0.10)
```
Output (approximately): `retrieval: 50 ms`, `llm: 100 ms`, `request: 150 ms`. Nested spans show where time goes; real tools add IDs and parent links.

## Watch Out
- Tracing only the LLM call, not retrieval or tools.
- Propagate the trace ID through queues and background jobs too, or traces break.
- Logging full prompts in every span without redaction.
- Sample traces in high traffic, but keep all errors and slow requests.

## Remember
One request, one trace ID, many spans: trace the whole path, not just the LLM call.

## Script Overview
- **Hook:** "The assistant took eight seconds. Which part was slow?"
  - Show: Face-to-camera, then a stopwatch-style text overlay '8.0 s'.
- **Point 1:** "One request crosses the API, retrieval, rerank, the LLM and tools."
  - Show: The waterfall diagram appearing line by line.
- **Point 2:** "A trace ID plus child spans link every step together."
  - Show: Diagram: highlight the trace_id line.
- **Point 3:** "Pass the ID downstream, including queues and background jobs, or traces break."
  - Show: Overlay of an HTTP header carrying the trace ID.
- **Example:** "Nested timers show retrieval taking 50 ms inside a 150 ms request."
  - Show: The span code block running in a terminal, printing three timings.
- **Takeaway:** "One request, one trace ID, many spans; trace the whole path."
  - Show: Face-to-camera with the Remember line as a text overlay.
