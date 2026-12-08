# Machine Learning Explained with a Real Example

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#11)
- **Why it matters:** Every modern AI model, including LLMs, is built on the idea of learning patterns from data instead of hand-written rules.

## Overview
Some problems, like spam detection or price prediction, are too messy for hand-written if/else rules. Machine learning lets the computer find the rules from examples. Traditional programming is rules + data → answers; ML is data + answers → rules (the model).

## How It Works
- Collect examples: inputs (features) with known correct outputs (labels).
- Pick a model type: a flexible formula with adjustable numbers called parameters.
- Training adjusts the parameters so outputs match the known answers as closely as possible.
- The result is the formula plus the learned parameter values; feed it new input to predict.
- Quality depends heavily on the quality and amount of data.

## Example
```python
from sklearn.linear_model import LinearRegression

sizes = [[50], [80], [100], [120]]       # features (m2)
prices = [150, 240, 300, 360]            # labels (thousands)
model = LinearRegression().fit(sizes, prices)
print(model.predict([[90]]))
```
Output: `[270.]`. The model learned roughly price = 3 x size and applied it to a size it never saw.

## Watch Out
- Most real work is preparing data, not choosing the model.
- Pretrained models and APIs mean you often use ML rather than train it.
- Common mistake: assuming more complex models are always better.
- Common mistake: ignoring data quality; garbage examples produce a garbage model.

## Remember
Machine learning learns the rules from examples instead of being handed them.

## Script Overview
- **Hook:** "What if you never wrote the rules and the computer found them?"
  - Show: Face-to-camera, then a crossed-out if/else block.
- **Point 1:** "Show it inputs with correct answers; training adjusts parameters to fit."
  - Show: Text overlay: data + answers -> rules.
- **Point 2:** "The trained model then predicts on new inputs."
  - Show: Code: the fit and predict lines.
- **Point 3:** "Data quality matters more than model fanciness."
  - Show: Text overlay: garbage in, garbage model.
- **Example:** "Four houses teach price is about 3 times size, so 90 predicts 270."
  - Show: Terminal running the Example code and showing the output.
- **Takeaway:** "Machine learning learns the rules from examples instead of being handed them."
  - Show: Face-to-camera, Remember line as a text overlay.
