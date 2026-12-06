# Turn Production Failures into Regression Tests

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#161)
- **Why it matters:** Each real failure you capture becomes permanent protection against repeating it.

## Overview
A synthetic dataset cannot predict everything users will ask; real failures show the gaps. If you fix a failure without capturing it, it can quietly return after the next prompt or model change. It is the same as writing a failing test when you find a bug, then fixing the bug.

## Diagram
```text
 production failure (feedback, alert, escalation)
          |
          v
  pull the trace --> triage cause --> expert labels expected result
                                              |
                                              v
        +------------------------------ add test case, tag it
        v
  fails on current system? --> fix --> passes --> CI guards it forever
```
*Every captured failure becomes a permanent regression case.*

## How It Works
- **Detect:** negative feedback, escalations, alerts, guardrail triggers or sampled review.
- **Retrieve the trace:** exact input, retrieved chunks, prompt version, model and output (needs tracing, see #162).
- **Triage the cause:** retrieval, prompt, model, tool, data or an unanswerable question.
- **Label and sanitise:** an expert writes the expected behaviour; remove personal or confidential data.
- **Add and verify:** the case should fail on the current system and pass after the fix. Tag the failure category.

## Example
```python
trace = {"id": "t-981", "question": "Is Friday a company holiday this year?",
         "answer": "Yes, Friday is a holiday.", "sources": []}

case = {"id": "reg-" + trace["id"], "q": trace["question"],
        "expected": "decline or cite calendar doc", "tag": "no-grounding",
        "status": "needs_expert_review"}
print(case)
```
Output: the new case dictionary with status `needs_expert_review`. An answer with no sources becomes a categorised case awaiting expert confirmation.

## Watch Out
- Auto-adding unreviewed feedback as ground truth.
- Leaking personal data from logs into the repo.
- Make capturing a failure a one-click action from the trace viewer.
- Keep a separate "regression" slice and require it to pass before release.

## Remember
Never fix a production failure without leaving a test behind.

## Script Overview
- **Hook:** "Fix a bad production answer and it is fixed once. Test it and it is fixed forever."
  - Show: Face-to-camera, then a text overlay of a bad answer screenshot mock-up.
- **Point 1:** "Real failures reveal gaps your synthetic dataset missed."
  - Show: Overlay: 'no one wrote this question'.
- **Point 2:** "Pull the trace, triage the cause, and have an expert label the expected behaviour."
  - Show: The diagram, top row, left to right.
- **Point 3:** "Add the case, confirm it fails, fix it, and let CI guard it."
  - Show: The diagram, bottom row.
- **Example:** "An ungrounded answer that Friday is a holiday becomes a tagged case awaiting review."
  - Show: The Example code block and the printed case dictionary.
- **Takeaway:** "Never fix a production failure without leaving a test behind."
  - Show: Face-to-camera with the Remember line as a text overlay.
