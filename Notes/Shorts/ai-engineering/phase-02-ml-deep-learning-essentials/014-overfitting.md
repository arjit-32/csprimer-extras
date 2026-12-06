# Overfitting: When a Model Memorizes

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#14)
- **Why it matters:** Overfitting is the most common reason a model looks great in testing and fails in production.

## Overview
A flexible model can fit not only the real pattern but also the random noise in its training data, then perform worse on new data. A straight line through points captures the trend; a wild squiggle touching every point also captures every measurement error.

## How It Works
- Train the model and watch two scores: training data and separate validation data.
- Early on both improve together.
- Overfitting begins when the training score keeps improving but the validation score stalls or drops.
- A big gap (high training, low validation) is the warning sign; underfitting is when both are poor.
- Remedies: more or better data, a simpler model, regularization (penalizing complexity), early stopping, dropout in neural networks.

## Example
```python
import numpy as np
from sklearn.tree import DecisionTreeRegressor

rng = np.random.default_rng(0)
X = rng.uniform(0, 10, (40, 1)); y = X[:, 0] + rng.normal(0, 2, 40)
Xtr, ytr, Xva, yva = X[:30], y[:30], X[30:], y[30:]
for depth in (2, None):
    m = DecisionTreeRegressor(max_depth=depth).fit(Xtr, ytr)
    print(depth, round(m.score(Xtr, ytr), 2), round(m.score(Xva, yva), 2))
```
Expected pattern (exact numbers vary): depth 2 has similar train and validation scores; unlimited depth gets train 1.0 but a clearly lower validation score. That gap is overfitting.

## Watch Out
- Always compare training and validation metrics, never training alone.
- Fine-tuning LLMs too: too many epochs on a small dataset makes the model memorize examples.
- You can also overfit your evaluation set by tweaking prompts until the test set looks perfect.
- Common mistake: celebrating a near-perfect training score, or "fixing" it by training longer.

## Remember
A near-perfect training score with a weak validation score means memorization, not learning.

## Script Overview
- **Hook:** "Your model scores 100% in training. That is a red flag."
  - Show: Face-to-camera with a 100% training score on screen.
- **Point 1:** "Overfitting means memorizing noise, so new data suffers."
  - Show: Text overlay: straight line vs squiggle through points.
- **Point 2:** "Spot it by a high training score and a much lower validation score."
  - Show: Terminal output of the Example showing the gap.
- **Point 3:** "Fix it with more data, simpler models, regularization or early stopping."
  - Show: Text overlay listing the four remedies.
- **Example:** "An unlimited-depth tree gets train 1.0 but a lower validation score."
  - Show: Terminal running the Example code, circling the gap.
- **Takeaway:** "Perfect training and weak validation means memorization, not learning."
  - Show: Face-to-camera, Remember line as a text overlay.
