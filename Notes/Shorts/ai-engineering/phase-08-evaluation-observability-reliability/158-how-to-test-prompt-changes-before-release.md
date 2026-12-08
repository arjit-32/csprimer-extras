# How to Test Prompt Changes Before Release

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#158)
- **Why it matters:** A prompt edit is a code change that can silently break behaviour you did not touch.

## Overview
Fixing one failing question by editing the prompt often breaks others. The fix is the same as for code: keep the old prompt as a baseline, run the new one on the same inputs, and compare case by case.

## Diagram
```text
frozen dataset + model + temperature
     |                      |
 baseline prompt v6    candidate prompt v7
     +------> score <-------+
               |
   newly fixed: q3     newly broken: q2
```
*Only the prompt differs; compare per case.*

## How It Works
- Freeze the dataset, model and sampling settings.
- Score both versions with the same checks and judge.
- List newly broken and newly fixed cases, not just the total.
- Output is noisy, so use low temperature or repeat runs, and set your pass rule beforehand (critical cases never fail).

## Example
```python
old = {"q1": True, "q2": True, "q3": False}
new = {"q1": True, "q2": False, "q3": True}
fixed  = [q for q in old if not old[q] and new[q]]   # ['q3']
broken = [q for q in old if old[q] and not new[q]]   # ['q2']
```
- Both score 2/3, so the totals look identical, but the new prompt broke q2.

## Watch Out
- Changing the prompt and the model at once hides which caused the change.
- Gate safety and refusal cases separately from the average.

## Key Takeaways
- Treat prompts like code: baseline, candidate, diff.
- Look at the cases that flipped, not just the total.
- Decide the pass rule before you run.

## Remember
Change one thing at a time, decide your pass rule beforehand, and look at the cases that flipped.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MLflow: prompt diffing, how to review a prompt change](https://mlflow.org/articles/prompt-diffing/) · credit: MLflow
- [Braintrust: what is prompt testing](https://www.braintrust.dev/articles/what-is-prompt-testing) · credit: Braintrust
