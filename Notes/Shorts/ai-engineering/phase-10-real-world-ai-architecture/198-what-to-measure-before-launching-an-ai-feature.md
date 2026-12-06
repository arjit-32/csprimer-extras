# What to Measure Before Launching an AI Feature

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#198)
- **Why it matters:** You cannot tell if an AI feature works, costs too much or harms users without defined metrics and baselines.

## Overview
Demos succeed on hand-picked examples; production traffic is messier. Without agreed metrics and thresholds, launch decisions become opinion and regressions go unnoticed. Measure before launch to set baselines and go/no-go criteria.

## How It Works
- **Quality:** accuracy on a curated evaluation set from real questions; for RAG, retrieval hit rate, groundedness and citation correctness.
- **Safety and security:** policy violation rate, leakage tests, injection tests, refusal appropriateness.
- **Performance:** p50/p95/p99 latency, time to first token, error and timeout rates.
- **Cost:** tokens and spend per request, user and tenant; cost per successful task.
- **User value:** adoption, task completion, acceptance or edit rate, thumbs feedback, support impact; compare with a baseline or control where possible.
- Set go/no-go thresholds and rollback triggers before launch.

## Example
- **Answer correct on eval set**: Target: at least X%; Source: offline eval
- **Grounded with valid citation**: Target: at least Y%; Source: LLM or human grading
- **p95 latency**: Target: under Z seconds; Source: tracing
- **Cost per request**: Target: under budget; Source: usage logs
- **Suggestion accepted**: Target: rising vs. week 1; Source: product analytics

X, Y and Z are yours to set from business need; the point is to decide them before launch.

## Watch Out
- Keep an offline evaluation set and re-run it on every prompt, model or retrieval change.
- Sample real conversations for human review, respecting privacy.
- Track quality drift over time, as data and user behaviour change.
- Include a user-value metric, not only technical ones, and pre-agree the rollback trigger.

## Remember
Define your metrics and thresholds before launch, so go or no-go is data, not opinion.

## Script Overview
- **Hook:** "How do you know your AI feature is ready to launch?"
  - Show: face-to-camera with a text overlay: ready?
- **Point 1:** "Measure five dials: quality, safety, speed, cost and user value."
  - Show: text overlay: five dials as icons or words
- **Point 2:** "Build an offline evaluation set, and re-run it on every change."
  - Show: text overlay: eval set, prompt change, re-run
- **Point 3:** "Set go/no-go thresholds and rollback triggers in advance."
  - Show: text overlay: go, no-go, rollback trigger
- **Example:** "A scorecard with targets for correctness, grounding, p95 latency and cost."
  - Show: the Example scorecard list on screen
- **Takeaway:** "Decide metrics before launch, so the decision is data."
  - Show: face-to-camera with the Remember line as text overlay
