# LLM Observability: What Should You Trace?

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#162)
- **Why it matters:** When an answer is wrong or slow, you can only diagnose it if you recorded what happened.

## Overview
Normal logs show errors and status codes, but an LLM request can return 200 OK and still be a wrong, slow or expensive answer. Without traces you cannot reproduce a bad answer because the exact prompt and context are gone. Record enough about each request that you could replay it, like a flight recorder.

## How It Works
- **Identity and context:** trace ID, pseudonymous user/tenant, session, timestamp, app version.
- **Inputs:** user message, final rendered prompt, template version, retrieved chunk IDs and scores.
- **Model call and outputs:** model name and version, parameters, tool definitions; response, finish reason, tool calls and results, guardrail results.
- **Metrics and quality:** input/output tokens, cost, latency (time to first token if streaming), retries, errors; feedback and eval scores.
- Each step (retrieval, model call, tool call) is a span inside the trace (see #163).
- Prompts can contain personal data: redact, restrict access, set retention, or store hashes plus IDs.

## Example
```python
trace = {
    "trace_id": "t-123", "prompt_version": "v7", "model": "model-x",
    "retrieved": ["doc-4#2", "doc-9#1"],
    "tokens": {"in": 1850, "out": 210}, "latency_ms": 2400,
    "finish_reason": "stop", "feedback": None,
}
print(sorted(trace))
```
Output: the sorted field names. One record answers which prompt, model and sources, how big, how slow, how it ended.

## Watch Out
- Logging only the question and answer, with no retrieved context or prompt version.
- Storing raw sensitive prompts forever with wide access.
- Use a tracing tool or OpenTelemetry-style spans so records are structured and searchable.
- Sampling and retention keep storage cost under control.

## Remember
Trace everything you need to replay a request, and protect what is sensitive.

## Script Overview
- **Hook:** "Your AI returned 200 OK and a terrible answer. What do your logs say?"
  - Show: Face-to-camera, then a terminal showing a plain 200 OK log line.
- **Point 1:** "Status codes cannot show wrong, slow or expensive answers."
  - Show: Text overlay: 200 OK next to a wrong answer.
- **Point 2:** "Record prompt version, rendered prompt, retrieved chunks, model, tokens, latency and outcome."
  - Show: Overlay list of the four field groups.
- **Point 3:** "Redact and restrict access, because prompts hold sensitive data."
  - Show: Text overlay: 'redact, retain, restrict'.
- **Example:** "One trace record shows prompt v7, two sources, 2,400 ms and finish reason stop."
  - Show: The Example trace dictionary in an editor with fields highlighted.
- **Takeaway:** "Trace what you need to replay a request, and protect what is sensitive."
  - Show: Face-to-camera with the Remember line as a text overlay.
