# Why "It Looks Good" Is Not an LLM Evaluation Strategy

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#151)
- **Why it matters:** LLM outputs vary run to run, so eyeballing a few answers hides regressions until users find them.

## Overview
LLM output is free text that shifts with every prompt edit and model update, so a demo of three good answers proves little. A repeatable evaluation turns "looks good" into a number you compare on every change.

## Diagram
```text
change prompt/model --> run fixed eval set --> score each output
        ^                                            |
        |                                    pass rate per criterion
        +------- fail: fix and re-run <--- gate (CI) +
```
*Evaluation as a loop: fixed inputs, a scoring rule, a number you compare every time.*

## How It Works
- Define "good" per feature: correct, grounded, right format, safe.
- Collect representative inputs, including hard ones.
- Score each output with a rule, a human or an LLM judge, and report a pass rate per criterion.
- Re-run on every change and treat a drop like a failed build.

## Example
```python
cases = [("Refund window?", "30 days"), ("Who approves leave?", "manager")]
def assistant(q):  # stand-in for your real pipeline
    return {"Refund window?": "Refunds within 30 days."}.get(q, "I don't know")
passed = sum(exp in assistant(q).lower() for q, exp in cases)
print(f"{passed}/{len(cases)} passed")   # 1/2 passed
```
- A demo of the first question looks fine; the number exposes the gap.

## Watch Out
- Testing only the examples you wrote the prompt with overfits to your demo.
- One overall score can hide a drop in an important category.

## Key Takeaways
- LLM output changes constantly, so you need a repeatable test, not a feeling.
- Fixed inputs plus a scoring rule give you a number to compare.
- Track pass rate per criterion and re-run on every change.

## Remember
If you cannot put a number on "better," you cannot know whether you made it worse.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Hamel Husain: Your AI Product Needs Evals (eval loop diagram)](https://hamel.dev/blog/posts/evals/) · credit: Hamel Husain
