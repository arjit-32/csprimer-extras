# How to Test Prompt Changes Before Release

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#158)
- **Why it matters:** A prompt edit is a code change that can silently break behaviour you did not touch.

## Overview
Fixing one failing question by editing the prompt often breaks others: a regression. Without a check you learn about it from user complaints. The fix is the same as for code: keep the old behaviour as a baseline, run the new version on the same inputs, compare per case.

## Diagram
```text
            frozen dataset + model + temperature
                   |                  |
           +-------+-------+  +-------+-------+
           | baseline      |  | candidate     |
           | prompt v6     |  | prompt v7     |
           +-------+-------+  +-------+-------+
                   |                  |
                   +-----> score <----+
                            |
              newly fixed: q3     newly broken: q2
```
*Same inputs, same settings, only the prompt differs; compare case by case.*

## How It Works
- Freeze the dataset, the model and sampling settings (e.g. temperature) so only the prompt differs.
- Run baseline and candidate, scoring both with the same checks and judge.
- Compare overall, per category and case by case: list newly broken and newly fixed cases.
- Output is noisy, so run multiple times or use low temperature, and treat tiny differences as noise.
- Set the rule beforehand (e.g. no category drops more than a few points, critical cases never fail), then read the changed cases manually.

## Example
```python
old = {"q1": True, "q2": True, "q3": False}
new = {"q1": True, "q2": False, "q3": True}

fixed  = [q for q in old if not old[q] and new[q]]
broken = [q for q in old if old[q] and not new[q]]
print("fixed:", fixed, "broken:", broken)
```
Output: `fixed: ['q3'] broken: ['q2']`. Both score 2/3, so totals look identical, but the new prompt broke q2.

## Watch Out
- Comparing on different datasets or settings.
- Changing the prompt and the model at once, so you cannot tell which caused the change.
- Gate on critical cases (safety, refusals) separately from the average.
- Keep prompts as versioned files in the repo, reviewed like code.

## Remember
Change one thing at a time, decide your pass rule beforehand, and look at the cases that flipped.

## Script Overview
- **Hook:** "You fixed one bad answer by editing the prompt. What did you just break?"
  - Show: Face-to-camera holding a text overlay of the one-line prompt diff.
- **Point 1:** "Keep a baseline and run old and new prompts on the same frozen dataset."
  - Show: The diagram: baseline and candidate boxes sharing one input.
- **Point 2:** "Compare per case, not just totals: list what broke and what got fixed."
  - Show: Diagram: the bottom line with fixed and broken lists.
- **Point 3:** "Decide the pass rule before you look at the results."
  - Show: Text overlay: 'no critical case may fail'.
- **Example:** "Both prompts score two of three, yet q2 broke and q3 got fixed."
  - Show: The Example code block and its output, fixed q3, broken q2.
- **Takeaway:** "Change one thing at a time and inspect the cases that flipped."
  - Show: Face-to-camera with the Remember line as a text overlay.
