# The Engineering Lifecycle of an AI Feature

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#10)
- **Why it matters:** AI features need a measure-and-iterate loop; without it you can't tell if changes help or hurt.

## Overview
Traditional code passes tests or it doesn't. AI output varies and can drift after launch, so quality must be measured on sample data. The lifecycle is a loop, not a line.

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
- Define the feature and what a good answer looks like.
- Collect real questions with expected answers, including hard cases.
- Prototype the simplest thing, then evaluate: run the set, score, read failures, change one thing, re-run.
- Deploy with logging and limits; feed real production failures back into the set.

## Example
```python
cases = [("leave days?", "30"), ("notice period?", "60")]
score = lambda app: sum(exp in app(q) for q, exp in cases) / len(cases)

print(score(lambda q: "You get 30 days"))   # 0.5
```
- Change the app, re-run `score`, and ship only if the number improves.

## Watch Out
- Tweaking prompts by feel, with no fixed examples, is guessing.
- Launch isn't the end: production inputs differ from your test inputs.

## Key Takeaways
- Evaluation is the test suite for AI behavior.
- Re-run the same fixed set after every change.
- Production failures become new test cases.

## Remember
Measure on a fixed example set before and after every change.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Microsoft Learn: development lifecycle of an LLM app (initialization, experimentation, evaluation, production)](https://learn.microsoft.com/en-us/training/modules/get-started-prompt-flow/2-understand-lifecycle) · credit: Microsoft Learn
