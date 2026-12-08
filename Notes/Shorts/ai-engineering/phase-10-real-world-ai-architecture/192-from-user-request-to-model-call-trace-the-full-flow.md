# From User Request to Model Call: Trace the Full Flow

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#192)
- **Why it matters:** Knowing every hop between a click and a model response is how you debug latency, cost and wrong answers.

## Overview
An AI answer is many steps: auth, validation, retrieval, prompt building, the model call, output checks and logging. A bug or delay can hide in any of them. Trace the request like a package with a tracking number.

## Diagram
```text
 User -> auth -> validate + limits -> retrieve context
                                          |
 log <- respond <- output checks <- model call <- build prompt
        one trace ID across every hop
```
*Every hop gets a timeout, a failure behaviour and a trace span.*

## How It Works
- **Entry:** authenticate, identify tenant and user, rate limit, validate input.
- **Context:** load history and retrieve documents filtered by the user's permissions.
- **Model call:** assemble the prompt within the token budget, call with timeout, retries and fallback.
- **After:** validate output, check safety, attach citations, log latency, tokens and errors (not raw private content).

## Example
```text
trace 7f3a: total 4.1s
  auth+validate 0.05s | retrieval 0.6s | model 3.3s | checks 0.1s
```
- Illustrative numbers. Per-step timings tell you whether a slow answer came from retrieval or the model.

## Watch Out
- Set a timeout budget for the whole request and for each step, with defined failure behaviour per hop.
- Cost is driven by prompt size and output length, so log tokens, not just the final answer.

## Key Takeaways
- One trace ID follows the request through every hop.
- The model is rarely the only suspect.
- Each hop needs a timeout and a failure plan.

## Remember
Trace every hop between click and response.
