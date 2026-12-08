# Model Routing: Choosing the Right LLM for a Task

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#64)
- **Why it matters:** Using your biggest model for every request wastes money and time; routing matches task difficulty to model cost.

## Overview
Models differ widely in price, speed and capability. Simple tasks (classification, extraction) rarely need a flagship model; hard reasoning might. Routing sends each task to a suitable model.

## Diagram
```text
                    +--> small-model  (classify, extract)
request --> router -+--> mid-model    (summarize)
                    +--> large-model  (hard analysis)

cascade: small --> validation or confidence check
                       |
                       fails --> escalate to a larger model
```
*A router matches task difficulty to model cost.*

## How It Works
- Define task types or difficulty by endpoint, feature, input length, or a classifier, and map each to a model.
- Rule-based routing is simple and predictable; a classifier is more flexible but adds cost and a failure point.
- Cascade: try the cheap model first and escalate if confidence or validation fails.
- Evaluate each route on a test set; do not assume the cheaper model is good enough.
- Keep routing config outside the code.

## Example
```python
ROUTES = {"classify": "small-model", "summarize": "mid-model", "analyse": "large-model"}

def pick_model(task: str) -> str:
    return ROUTES.get(task, "mid-model")

print(pick_model("classify"))
```

Output: `small-model`. Model names are placeholders; a dictionary is often all the routing you need at first.

## Watch Out
- Routing without evals silently lowers quality.
- Cascades save cost but raise latency when escalation is frequent.
- Re-evaluate when new models appear; prices and quality change often.
- Log which route served each request.

## Remember
Pay for intelligence only when the task needs it.

## Script Overview
- **Hook:** "Every request hits your biggest model. Why is the bill huge and the app slow?"
  - Show: Face-to-camera, then a mock bill with a big number as an overlay.
- **Point 1:** "Classifying or extracting rarely needs a flagship model."
  - Show: Diagram: the small-model branch.
- **Point 2:** "Start with simple rules per feature. Later, try a cascade that escalates on failure."
  - Show: Diagram: the cascade lines.
- **Point 3:** "Test every route on real examples before you trust it."
  - Show: Text overlay: 'Routing without evals = silent quality loss'.
- **Example:** "A dictionary maps each task to a model, and unknown tasks get the mid model."
  - Show: Code block from Example with the printed output small-model.
- **Takeaway:** "Pay for intelligence only when the task needs it."
  - Show: Face-to-camera with the Remember line as a text overlay.
