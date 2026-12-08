# The Engineering Lifecycle of an AI Feature

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#10)
- **Why it matters:** AI features need a measure-and-iterate loop; shipping without it means you can't tell if changes help or hurt.

## Overview
Traditional code is deterministic: it passes tests or it doesn't. AI output varies and can drift after launch, so quality must be measured on sample data. The lifecycle is a loop, not a line: define, prototype, evaluate, improve, deploy, monitor, repeat.

## Diagram
```text
+--------+   +-----------+   +----------+   +---------+
| define |-->| prototype |-->| evaluate |-->| improve |
+--------+   +-----------+   +----------+   +----+----+
    ^                             ^              |
    |                             +--------------+
    |       +--------+   +---------+
    +-------| monitor|<--| deploy  |  production failures
            +--------+   +---------+  become new test cases
```
*A loop, not a line: evaluation repeats after every change.*

## How It Works
- Define what the feature does, for whom, and what counts as a good answer.
- Collect real questions with expected answers, including hard and failure cases.
- Prototype the simplest thing that could work (often a prompt plus retrieval).
- Evaluate: run the examples, score, read failures; improve the prompt, retrieval, model or validation and re-run the same set.
- Deploy gradually with limits, logging and security; monitor quality, cost, latency and errors, and feed real failures back into the example set.

## Example
```python
cases = [("leave days?", "30"), ("notice period?", "60")]

def score(app):
    return sum(exp in app(q) for q, exp in cases) / len(cases)

print(score(lambda q: "You get 30 days"))   # 0.5
```
Output: `0.5`. Change the app, re-run `score`, and see whether the number goes up. That number, not gut feeling, decides whether a change ships.

## Watch Out
- Build the evaluation set early; it is your test suite for AI behavior.
- Version prompts and models so a regression can be traced and rolled back.
- Common mistake: tweaking prompts by feel with no fixed examples.
- Common mistake: treating launch as the end; production inputs differ from your test inputs.

## Remember
Measure on a fixed example set before and after every change, and let production failures become new test cases.

## Script Overview
- **Hook:** "You changed the prompt. Did the app get better or worse?"
  - Show: Face-to-camera, then a before-and-after prompt diff.
- **Point 1:** "AI development is a loop, not a line."
  - Show: The lifecycle diagram, tracing the loop with a cursor.
- **Point 2:** "Keep a fixed example set and score every change against it."
  - Show: Highlight the evaluate box; text overlay: same cases, every time.
- **Point 3:** "Production failures feed back in as new test cases."
  - Show: Diagram, tracing monitor back to define.
- **Example:** "A tiny score function returns 0.5 on two cases."
  - Show: Terminal running the Example code, then showing the number change.
- **Takeaway:** "Measure before and after every change; failures become tests."
  - Show: Face-to-camera, Remember line as a text overlay.
