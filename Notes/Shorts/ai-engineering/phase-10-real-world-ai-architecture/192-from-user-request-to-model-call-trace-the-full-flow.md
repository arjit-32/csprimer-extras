# From User Request to Model Call: Trace the Full Flow

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#192)
- **Why it matters:** Knowing every hop between a click and a model response is how you debug latency, cost and wrong answers.

## Overview
An AI answer is the result of many steps: auth, validation, retrieval, prompt building, the model call, safety checks and logging. A bug or delay can hide in any of them, and without a map you can only blame the model. Trace the request like a package with a tracking number at each stop.

## Diagram
```text
 User --> Gateway/Auth --> Validate + limits --> Retrieve context
                                                      |
                                                      v
 Log <-- Respond <-- Output checks <-- Model call <-- Build prompt
   one trace ID across every hop: latency, tokens, errors
```
*Every hop gets a timeout, a failure behaviour and a trace span.*

## How It Works
- **Entry:** authenticate, identify tenant and user, apply rate limits and input validation.
- **Context:** load history; retrieve documents filtered by the user's permissions.
- **Prompt assembly:** system instructions, retrieved context, history and question, trimmed to the token budget.
- **Model call:** with timeout, retries and fallback; stream tokens if supported.
- **Post-processing:** validate structured output, check safety and groundedness, attach citations.
- **Observability:** one trace ID across all steps; log latency, tokens, retrieval hits and errors, not raw private content.

## Example
```
User -> gateway/auth -> validate + limits -> retrieve context
     -> build prompt -> model call -> output checks -> respond -> log
```
Illustrative, not measured: auth and validation take tiny time, retrieval small to moderate, the model call usually the largest, post-checks small. Per-step timings in a trace show whether a slow answer came from retrieval or the model.

## Watch Out
- Propagate one trace ID through every hop and into logs.
- Set a timeout budget for the whole request and each step.
- Define failure behaviour per hop (skip retrieval, fallback model, safe message).
- Do not log only the final answer; cost is driven by prompt size (context and history) and output length.

## Remember
Trace every hop between click and response, because the model is rarely the only suspect.

## Script Overview
- **Hook:** "The answer was slow and wrong, but which step was to blame?"
  - Show: face-to-camera with a text overlay: slow and wrong
- **Point 1:** "A request passes auth, retrieval, prompt building, the model call and output checks."
  - Show: the diagram, tracing the path with a highlighter
- **Point 2:** "Use one trace ID, with per-step timings, tokens and errors."
  - Show: the diagram, highlighting the trace ID line
- **Point 3:** "Give every hop a timeout and a defined failure behaviour."
  - Show: text overlay: timeout and fallback per hop
- **Example:** "A trace shows the delay was retrieval, not the model."
  - Show: a mock trace waterfall with a long retrieval bar
- **Takeaway:** "Trace every hop, because the model is rarely the only suspect."
  - Show: face-to-camera with the Remember line as text overlay
