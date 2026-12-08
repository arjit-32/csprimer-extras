# Can You Roll Back an AI Release Safely?

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#170)
- **Why it matters:** Rolling back code is easy, but AI releases also involve prompts, models, indexes and stored data that may not roll back cleanly.

## Overview
Quality problems often show only on real traffic, so for each component ask: if this is bad, can I go back in minutes? A prompt file, yes. A retired model, a re-embedded index with no snapshot, or conversation history in a new format, maybe not.

## Diagram
```text
shadow --> canary 1-10% --> 25% --> 50% --> 100%
  bad metric at any step? set percent = 0 (flag), no redeploy
  old prompt + index snapshot + model kept warm
```
*A staged rollout behind a flag rolls back by changing a number.*

## How It Works
- Make prompt version, model and retrieval config switchable by config or flag.
- Roll out in stages: shadow (copies of traffic, users do not see it), canary, gradual, watching quality, errors, cost and latency.
- Keep the old prompt, index and model available during the rollout window.
- Rehearse the rollback and write a runbook saying who decides.

## Example
```python
import hashlib
def use_new_prompt(user_id: str, percent: int) -> bool:
    bucket = int(hashlib.md5(user_id.encode()).hexdigest(), 16) % 100
    return bucket < percent
```
- A stable per-user bucket gives a consistent canary group; `percent = 0` is the rollback.

## Watch Out
- Changing prompt, model and index in one release hides the cause.
- Agent side effects (emails sent, records changed) and retired model versions cannot be rolled back.

## Key Takeaways
- Make every AI component switchable.
- Roll out in stages and keep the old version warm.
- Some things, like side effects, cannot be undone.

## Remember
Keep the old prompt, model and index available, change one thing at a time, and remember that side effects already performed by agents cannot be undone.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MLflow: canary deployment for AI models guide](https://mlflow.org/articles/tags/ai-in-deployment-strategies/) · credit: MLflow
