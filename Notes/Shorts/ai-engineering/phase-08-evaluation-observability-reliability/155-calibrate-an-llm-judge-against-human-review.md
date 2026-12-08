# How to Calibrate an LLM Judge Against Human Review

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#155)
- **Why it matters:** An uncalibrated judge gives confident numbers you cannot trust.

## Overview
A judge is an LLM and can be wrong or biased, so you may be optimising against a broken ruler. Calibration is checking a new thermometer against one you trust: humans and judge label the same sample, then you compare.

## Diagram
```text
50 items --> experts label ----+
   |                           v
   +--> judge labels --> compare labels
                              |
       agreement rate + confusion table (false pass / false fail)
                              |
              fix rubric / add examples, re-run
```
*Disagreements tell you how to fix the judge.*

## How It Works
- Experts label 50-100 items with the same rubric; two people if possible, to check they agree with each other first.
- Run the judge on the same items.
- Agreement = matches / total (40 of 50 is 80%). Also read false passes (judge passes what humans fail): many means the judge is too lenient.
- Read the disagreements, fix the rubric or add examples, and re-run.

## Example
```python
human = ["pass", "fail", "pass", "fail", "pass"]
judge = ["pass", "pass", "pass", "fail", "pass"]
agree = sum(h == j for h, j in zip(human, judge)) / len(human)   # 0.8
false_pass = sum(h == "fail" and j == "pass" for h, j in zip(human, judge))  # 1
```
- 80% agreement, but the one miss is a false pass: a bad answer got through.

## Watch Out
- On an easy set where "pass" dominates, raw agreement looks great while hiding failures.
- Re-calibrate whenever you change the judge model or prompt.

## Key Takeaways
- Compare the judge with human labels on the same sample.
- Watch false passes, not just the agreement number.
- Re-check after every judge change.

## Remember
Never trust a judge you have not checked, and check again whenever you change the model or the prompt.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MLflow: LLM judge calibration, measure, correct and report](https://mlflow.org/articles/llm-judge-calibration/) · credit: MLflow
- [Arize: how to measure human-LLM judge alignment](https://arize.com/blog/measuring-human-llm-judge-alignment/) · credit: Arize
