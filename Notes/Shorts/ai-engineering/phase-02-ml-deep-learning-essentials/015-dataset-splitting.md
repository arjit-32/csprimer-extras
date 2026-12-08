# The Train, Validation and Test Split

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#15)
- **Why it matters:** Splitting data correctly is how you get an honest measure of quality; leaking data between splits gives false confidence.

## Overview
To know how a model performs on unseen data, you must hide some data from it. Because you also make choices (settings, prompts), you need a separate untouched set for the final check. Think study (train), practice exam (validation), real final seen once (test).

## Diagram
```text
all data
+--------------------------------+-----------+-----------+
|        TRAIN  (70%)            | VAL (15%) | TEST (15%)|
|        model learns            | tune, spot| judge     |
|                                | overfit   | once      |
+--------------------------------+-----------+-----------+
   never let information leak from the right boxes to the left
```
*Three sets, three jobs; the test set is touched once.*

## How It Works
- Train set: the model learns from this; usually the largest share.
- Validation set: used while building to compare settings and catch overfitting.
- Test set: used once at the end for the final honest estimate.
- Common splits are around 70/15/15 or 80/10/10, depending on dataset size.
- Split randomly (or by time for time-based data), stratify so class proportions stay similar, and never leak validation or test information into training.

## Example
```python
from sklearn.model_selection import train_test_split

data = list(range(100))
train, rest = train_test_split(data, test_size=0.3, random_state=42)
val, test = train_test_split(rest, test_size=0.5, random_state=42)
print(len(train), len(val), len(test))
```
Output: `70 15 15`. `random_state` makes the split repeatable so runs can be compared.

## Watch Out
- LLM apps need the same: an evaluation set you don't tune prompts on, plus a final held-out set.
- Split time-based data (logs, tickets) by date, not randomly, so the future doesn't predict the past.
- Duplicates across splits leak answers; deduplicate first.
- Common mistake: tuning repeatedly on the test set, which turns it into a validation set; or preprocessing with statistics from all the data before splitting.

## Remember
Train to learn, validate to tune, test once to judge, and never peek at the final exam.

## Script Overview
- **Hook:** "If you peek at the final exam, your grade means nothing."
  - Show: Face-to-camera, then a text overlay: test set = final exam.
- **Point 1:** "Train learns, validation tunes, test judges once."
  - Show: The split diagram, highlighting each box in turn.
- **Point 2:** "Typical splits are 70/15/15 or 80/10/10."
  - Show: Text overlay with both ratios over the diagram.
- **Point 3:** "Prevent leakage, including duplicates, and split time data by date."
  - Show: Text overlay: dedupe first, split by date.
- **Example:** "100 items split into 70, 15 and 15 with a fixed random_state."
  - Show: Terminal running the Example code and showing the output.
- **Takeaway:** "Train to learn, validate to tune, test once, and never peek."
  - Show: Face-to-camera, Remember line as a text overlay.
