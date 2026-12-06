# Why Models Fail on Data They Haven't Seen

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#13)
- **Why it matters:** A model is only useful if it works on new data, which is the only data that exists after you ship.

## Overview
We don't train models to score well on data they've seen; we need them to handle future data. Generalization is that ability. A student who memorizes past exam answers aces those papers and fails a new one.

## How It Works
- The model learns patterns from training data, including accidental quirks and noise.
- On new data only the real, repeating patterns help; the quirks don't.
- Generalization is measured on data held out from training.
- Failures come from too little or unrepresentative data, learning quirks, or real-world data shifting away from training data.

## Example
```python
from sklearn.tree import DecisionTreeRegressor

X = [[1], [2], [3], [4]]; y = [2, 4, 6, 8]
m = DecisionTreeRegressor().fit(X, y)
print(m.predict([[3]]), m.predict([[10]]))
```
Output: `[6.] [8.]`. Seen input 3 is perfect, but unseen 10 gives 8 since a tree can only repeat values it saw; the true pattern gives 20. Doing well on seen data told us little.

## Watch Out
- Test data must resemble production data; a mismatch is called distribution shift.
- Production data changes over time, so monitor and re-evaluate.
- LLM apps tested on tidy questions may fail on typos, abbreviations or other languages.
- Common mistake: evaluating only on data the model or prompt was tuned on.

## Remember
Performance on data it has seen tells you little; only unseen data tells the truth.

## Script Overview
- **Hook:** "It scored 100% in testing and still failed in production. Why?"
  - Show: Face-to-camera, then a test dashboard showing 100%.
- **Point 1:** "Generalization means working on data the model has not seen."
  - Show: Text overlay: seen data vs unseen data.
- **Point 2:** "Models also learn quirks and noise that never repeat."
  - Show: Text overlay: pattern + noise.
- **Point 3:** "Test on data that looks like production, and keep re-checking."
  - Show: Text overlay: distribution shift.
- **Example:** "A tree nails input 3 but predicts 8 for 10, not 20."
  - Show: Terminal running the Example code and showing the output.
- **Takeaway:** "Only unseen data tells the truth about your model."
  - Show: Face-to-camera, Remember line as a text overlay.
