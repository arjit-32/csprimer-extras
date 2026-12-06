# Why "It Looks Good" Is Not an LLM Evaluation Strategy

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#151)
- **Why it matters:** LLM outputs vary run to run, so eyeballing a few answers hides regressions until users find them.

## Overview
Traditional code is deterministic, so a unit test can assert its output. LLM output is free text that shifts between runs, prompt edits and model updates. Without a repeatable evaluation you demo three good answers, ship, and never learn that a tweak broke 15% of other questions.

## Diagram
```text
+--------+   +-----------+   +---------+   +-----------+   +------+
| change |-->| run fixed |-->| score   |-->| pass rate |-->| gate |
| prompt |   | eval set  |   | each    |   | per       |   | CI   |
| / model|   | (inputs)  |   | output  |   | criterion |   | pass |
+--------+   +-----------+   +---------+   +-----------+   +------+
     ^                                                        |
     +------------- fail: fix and re-run <--------------------+
```
*Evaluation as a loop: fixed inputs, a scoring rule, a number you compare on every change.*

## How It Works
- Define what "good" means for the feature: correct, grounded, right format, safe, polite.
- Collect representative inputs, including hard and adversarial ones.
- Score each output with a rule: exact checks, a human reviewer or an LLM judge.
- Aggregate to a pass rate per criterion, not one vague overall feeling.
- Re-run on every change and treat a drop as a failed build.

## Example
```python
cases = [("Refund window?", "30 days"), ("Who approves leave?", "manager")]
def fake_assistant(q):  # stand-in for your real pipeline
    return {"Refund window?": "Refunds within 30 days."}.get(q, "I don't know")

passed = sum(exp in fake_assistant(q).lower() for q, exp in cases)
print(f"{passed}/{len(cases)} passed")
```
Output: `1/2 passed`. A casual demo of the first question would have looked fine; a number makes the gap visible and trackable.

## Watch Out
- Only testing the examples you used while writing the prompt overfits to your demo.
- One aggregate score can hide a drop in an important category, so evaluate per criterion.
- Eval runs call the model, so size the set sensibly and run bigger sets less often.
- Keep the eval set versioned alongside code and prompts.

## Remember
If you cannot put a number on "better," you cannot know whether you made it worse.

## Script Overview
- **Hook:** "You changed one prompt line, tried three questions, and shipped. What did you just break?"
  - Show: Face-to-camera, then a text overlay of the three happy questions with green ticks.
- **Point 1:** "LLM output shifts with every prompt edit and model update, so demos prove nothing."
  - Show: Text overlay: 'same question, different answer' with two outputs side by side.
- **Point 2:** "An eval is fixed inputs, a scoring rule, and one number you can compare."
  - Show: The loop diagram, highlighting each box in turn.
- **Point 3:** "Run it on every change, like tests, and treat a drop as a failed build."
  - Show: The gate box of the diagram turning red.
- **Example:** "Three questions looked fine, but twenty saved ones showed the leave answers broke."
  - Show: The Example code block running in a terminal, printing 1/2 passed.
- **Takeaway:** "If you cannot put a number on better, you cannot know whether you made it worse."
  - Show: Face-to-camera with the Remember line as a text overlay.
