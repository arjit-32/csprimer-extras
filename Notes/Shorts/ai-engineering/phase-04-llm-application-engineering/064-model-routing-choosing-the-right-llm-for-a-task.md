# Model Routing: Choosing the Right LLM for a Task

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#64)
- **Why it matters:** Using your biggest model for every request wastes money and time; routing matches task difficulty to model cost.

## Overview
Models differ widely in price, speed and capability. Classification or extraction rarely needs a flagship model. Routing sends each task to a model that is good enough.

## Diagram
```text
                +-> small-model (classify, extract)
request -> router +-> mid-model   (summarise)
                +-> large-model (hard analysis)
cascade: small -> check fails -> escalate to larger
```
*Match task difficulty to model cost.*

## How It Works
- Map task types to models by endpoint, feature or input length.
- Rule-based routing is simple and predictable. A classifier is flexible but adds cost and a failure point.
- Cascade: try cheap first, escalate if validation or confidence fails.
- Evaluate each route on a test set, and keep the mapping in config.

## Example
```python
ROUTES = {"classify": "small-model", "summarise": "mid-model",
          "analyse": "large-model"}
pick = lambda task: ROUTES.get(task, "mid-model")   # pick("classify") -> small-model
```
- Model names are placeholders. A dictionary is often all the routing you need at first.

## Watch Out
- Routing without evals silently lowers quality.
- Frequent escalation makes cascades slower, not cheaper. Log the route used.

## Key Takeaways
- Do not use your biggest model for everything.
- Start with a simple task-to-model map.
- Prove each route with evals.

## Remember
Pay for intelligence only when the task needs it.
