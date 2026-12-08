# Overfitting: When a Model Memorizes

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#14)
- **Why it matters:** Overfitting is the most common reason a model looks great in testing and fails in production.

## Overview
Generalization means working on data the model hasn't seen, which is the only data that exists after you ship. A flexible model can instead fit the random noise in its training data and do worse on new data, like a student who memorizes past exam answers and fails a new paper.

## How It Works
- Track two scores: training data and held-out validation data.
- Early on both improve together.
- Overfitting begins when training keeps improving but validation stalls or drops.
- A big train/validation gap is the warning sign; both poor means underfitting.
- Remedies: more or better data, a simpler model, regularization, early stopping, dropout.

## Example
```python
for depth in (2, None):
    m = DecisionTreeRegressor(max_depth=depth).fit(Xtr, ytr)
    print(depth, round(m.score(Xtr, ytr), 2), round(m.score(Xva, yva), 2))
```
- On noisy data, depth 2 gives similar train and validation scores; unlimited depth gets train 1.0 but a clearly lower validation score (exact numbers vary). That gap is overfitting.

## Watch Out
- Never judge by training score alone; "fixing" a gap by training longer makes it worse.
- You can also overfit your evaluation set by tweaking prompts until it looks perfect, and over-training a fine-tune on a small dataset memorizes it.

## Key Takeaways
- High training score plus low validation score means memorization.
- Always compare training and validation metrics.
- Evaluate on data the model and prompts never tuned on.

## Remember
A near-perfect training score with a weak validation score means memorization, not learning.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Google ML Crash Course: interpreting loss curves (training vs validation)](https://developers.google.com/machine-learning/crash-course/overfitting/interpreting-loss-curves) · credit: Google for Developers
- [Baeldung: loss vs epoch graphs for each fit case](https://www.baeldung.com/cs/loss-vs-epoch-graphs) · credit: Baeldung
