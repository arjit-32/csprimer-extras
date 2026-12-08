# The Train, Validation and Test Split

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#15)
- **Why it matters:** Splitting data correctly gives an honest measure of quality; leaking data between splits gives false confidence.

## Overview
To know how a model does on unseen data, you must hide some from it. Because you also make choices (settings, prompts), you need a separate untouched set for the final check: study (train), practice exam (validation), real final seen once (test).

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
- Train: the model learns from this, usually the largest share.
- Validation: compare settings and catch overfitting while building.
- Test: used once at the end for the final honest estimate.
- Typical splits are 70/15/15 or 80/10/10; split by date for time-based data.

## Example
```python
from sklearn.model_selection import train_test_split

train, rest = train_test_split(list(range(100)), test_size=0.3, random_state=42)
val, test = train_test_split(rest, test_size=0.5, random_state=42)
print(len(train), len(val), len(test))   # 70 15 15
```
- `random_state` makes the split repeatable.

## Watch Out
- Tuning repeatedly on the test set turns it into a validation set; so does preprocessing with statistics from all the data before splitting.
- Deduplicate first; duplicates across splits leak answers. LLM apps need the same: a tuning set and a held-out final set.

## Key Takeaways
- Train to learn, validate to tune, test once to judge.
- Leakage between splits gives false confidence.
- Time-based data splits by date, not randomly.

## Remember
Train to learn, validate to tune, test once, and never peek at the final exam.

## Visuals to Pull Up
- [Workflow of training, validation and a final test-set check on a divided dataset](https://developers.google.com/machine-learning/crash-course/overfitting/dividing-datasets) · credit: Google ML Crash Course
- [Interactive visual explainer of train, validation and test sets](https://mlu-explain.github.io/train-test-validation) · credit: MLU-Explain
