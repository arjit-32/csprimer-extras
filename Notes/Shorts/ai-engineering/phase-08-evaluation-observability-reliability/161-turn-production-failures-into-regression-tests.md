# Turn Production Failures into Regression Tests

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#161)
- **Why it matters:** Each real failure you capture becomes permanent protection against repeating it.

## Overview
A synthetic dataset cannot predict everything users ask. If you fix a failure without capturing it, it can return after the next prompt or model change. Do what you do for bugs: write the failing test first, then fix.

## Diagram
```text
failure (feedback, alert, escalation)
   --> pull trace --> triage cause --> expert labels expected result
   --> add tagged test case --> fails now? --> fix --> passes
   --> CI guards it from now on
```

## How It Works
- **Detect** via negative feedback, escalations, alerts or sampled review.
- **Pull the trace:** input, retrieved chunks, prompt version, model, output.
- **Label and sanitise:** an expert writes the expected behaviour; strip personal data.
- **Add and verify:** the case must fail on the current system and pass after the fix.

## Example
```python
case = {"id": "reg-t-981", "q": "Is Friday a company holiday this year?",
        "expected": "decline or cite calendar doc", "tag": "no-grounding",
        "status": "needs_expert_review"}
```
- An answer with no sources became a tagged case awaiting expert confirmation.

## Watch Out
- Auto-adding unreviewed feedback as ground truth.
- Leaking personal data from logs into the repo.

## Key Takeaways
- Every real failure is a free test case.
- A good regression case fails before the fix and passes after.
- Keep a regression slice that must pass before release.

## Remember
Never fix a production failure without leaving a test behind.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Braintrust: turn LLM production failures into regression tests](https://www.braintrust.dev/articles/turn-llm-production-failures-into-regression-tests) · credit: Braintrust
