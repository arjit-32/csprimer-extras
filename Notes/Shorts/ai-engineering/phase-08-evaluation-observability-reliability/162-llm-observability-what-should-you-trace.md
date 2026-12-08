# LLM Observability: What Should You Trace?

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#162)
- **Why it matters:** When an answer is wrong or slow, you can only diagnose it if you recorded what happened.

## Overview
An LLM request can return 200 OK and still be wrong, slow or expensive. Without the exact prompt and context you cannot reproduce a bad answer. Record enough per request to replay it, like a flight recorder.

## How It Works
- **Identity:** trace ID, pseudonymous user or tenant, timestamp, app version.
- **Inputs:** user message, rendered prompt, template version, retrieved chunk IDs and scores.
- **Model call:** model name and version, parameters, response, finish reason, tool calls and results.
- **Metrics:** input and output tokens, cost, latency, retries, errors, feedback.
- Prompts can hold personal data: redact, restrict access, set retention.

## Example
```python
trace = {"trace_id": "t-123", "prompt_version": "v7", "model": "model-x",
         "retrieved": ["doc-4#2", "doc-9#1"],
         "tokens": {"in": 1850, "out": 210}, "latency_ms": 2400,
         "finish_reason": "stop"}
```
- One record answers: which prompt, model and sources, how big, how slow, how it ended.

## Watch Out
- Logging only question and answer, with no retrieved context or prompt version.
- Keeping raw sensitive prompts forever with wide access.

## Key Takeaways
- A 200 OK tells you nothing about answer quality.
- Trace the prompt, context, model, tokens and latency.
- Protect sensitive data while you log it.

## Remember
Trace everything you need to replay a request, and protect what is sensitive.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Datadog: core LLM Observability concepts (traces and spans)](https://docs.datadoghq.com/ja/llm_observability/core_concepts) · credit: Datadog
- [Braintrust: LLM tracing guide](https://www.braintrust.dev/articles/llm-tracing-guide) · credit: Braintrust
