# What a Loss Function Actually Measures

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#16)
- **Why it matters:** The loss is the single number training tries to shrink; it defines what "good" means to the model.

## Overview
A model can't improve unless it can tell how wrong it is. A loss function turns "wrong" into one number, like a golf score where lower is better, giving training something to minimize.

## How It Works
- For each example, compare the prediction to the true answer and turn the difference into a penalty.
- Average the penalties into one loss number; training adjusts parameters to reduce it.
- Regression often uses mean squared error (MSE); classification uses cross-entropy, which punishes confident wrong answers heavily.
- LLMs are trained with cross-entropy on next-token prediction.

## Example
MSE is the average of (prediction - truth) squared.
```python
truth = [3, 5, 7]
pred  = [2, 5, 10]
errors = [(p - t) ** 2 for p, t in zip(pred, truth)]   # [1, 0, 9]
print(sum(errors) / len(errors))                        # 3.33...
```
- Squaring makes errors positive, and the single big miss (3 off) dominates.

## Watch Out
- Loss is not accuracy; loss can fall while accuracy barely moves.
- If the loss doesn't match what you actually care about, the model optimizes the wrong thing.

## Key Takeaways
- Loss is one number: how wrong the model is.
- Training is the search for parameters that minimize it.
- The model learns to care about whatever the loss measures.

## Remember
The model learns to care about whatever the loss measures.
