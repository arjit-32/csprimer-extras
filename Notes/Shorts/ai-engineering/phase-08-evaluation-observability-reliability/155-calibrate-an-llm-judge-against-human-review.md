# How to Calibrate an LLM Judge Against Human Review

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#155)
- **Why it matters:** An uncalibrated judge gives confident numbers you cannot trust.

## Overview
A judge is itself an LLM and can be wrong or biased. If it disagrees with your reviewers, its scores mislead you and you optimise against a broken ruler. Calibration is like checking a new thermometer against one you trust: humans and judge label the same sample, then you compare.

## Diagram
```text
  50 items --> experts label ----------+
     |                                  v
     |                         +----------------+
     +--> judge labels ------> | compare labels |
                               +----------------+
                                       |
         agreement rate + confusion table (false pass / false fail)
                                       |
                 fix rubric / add examples, then re-run
```
*Humans and judge label the same sample; the disagreements tell you how to fix the judge.*

## How It Works
- Domain experts label 50-100 items with the same rubric; ideally two people, to check they agree with each other first.
- Run the judge on the same items.
- **Agreement rate** = matches / total, e.g. 40 of 50 is 80%. Also read the confusion table: judge pass when humans fail (false pass) and the reverse. Mostly false passes means the judge is too lenient.
- Read the disagreements, fix the rubric or add examples to the judge prompt, and re-run.
- Cohen's kappa is a stricter measure that discounts chance agreement; agreement plus the confusion table is enough to start.

## Example
```python
human = ["pass", "fail", "pass", "fail", "pass"]
judge = ["pass", "pass", "pass", "fail", "pass"]

agree = sum(h == j for h, j in zip(human, judge)) / len(human)
false_pass = sum(h == "fail" and j == "pass" for h, j in zip(human, judge))
print(agree, false_pass)
```
Output: `0.8 1`. 80% agreement, and the one miss is a false pass: the judge let a bad answer through.

## Watch Out
- Measuring agreement on an easy, imbalanced set where "pass" dominates.
- Never re-calibrating after swapping the judge model or prompt.
- Humans are not perfect either, so check inter-reviewer agreement.
- Keep a small human-labelled golden set just for validating the judge, and watch false passes.

## Remember
Never trust a judge you have not checked, and check again whenever you change the model or the prompt.

## Script Overview
- **Hook:** "Your AI judge says 92 percent of answers are good. Do you believe it?"
  - Show: Face-to-camera with a text overlay '92%'.
- **Point 1:** "A judge is just another model, so it can be wrong or biased."
  - Show: Text overlay: 'a ruler you never checked'.
- **Point 2:** "Experts label fifty examples, the judge labels the same fifty, then you compare."
  - Show: The calibration diagram, tracing both label paths.
- **Point 3:** "Read the disagreements: false passes mean the judge is too lenient."
  - Show: Overlay of the confusion table with the false-pass cell highlighted.
- **Example:** "Forty of fifty matches is 80 percent, and the one miss in the code is a false pass."
  - Show: The Example code block and its output, 0.8 1.
- **Takeaway:** "Never trust an unchecked judge, and re-check when the model or prompt changes."
  - Show: Face-to-camera with the Remember line as a text overlay.
