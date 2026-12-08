# What to Measure Before Launching an AI Feature

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#198)
- **Why it matters:** You cannot tell if an AI feature works, costs too much or harms users without defined metrics and baselines.

## Overview
Demos succeed on hand-picked examples. Production traffic is messier. Agree on metrics and go/no-go thresholds before launch, so the decision is data, not opinion.

## How It Works
- **Quality:** accuracy on an evaluation set from real questions. For RAG, retrieval hit rate, groundedness and citation correctness.
- **Safety:** leakage, injection and policy-violation tests.
- **Performance and cost:** p50/p95/p99 latency, time-to-first-token, error rate, cost per successful task.
- **User value:** adoption, acceptance or edit rate, task completion, compared with a baseline.

## Example
```text
metric               target (example)   source
correct on eval set  >= 85%             offline eval
grounded + citation  >= 90%             LLM or human grading
p95 latency          < 5s               tracing
cost per request     < budget           usage logs
suggestion accepted  rising vs week 1   product analytics
```
- The numbers are examples. Set yours from business need, before launch.

## Watch Out
- Re-run the evaluation set on every prompt, model or retrieval change.
- Pre-agree the rollback trigger and track drift over time.

## Key Takeaways
- Measure quality, safety, performance, cost and user value.
- Set thresholds and rollback triggers before launch.
- Keep re-measuring after launch.

## Remember
Define metrics and thresholds before launch, so go or no-go is data, not opinion.
