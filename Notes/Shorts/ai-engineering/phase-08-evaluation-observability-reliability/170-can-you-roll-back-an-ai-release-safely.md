# Can You Roll Back an AI Release Safely?

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#170)
- **Why it matters:** Rolling back code is easy, but AI releases also involve prompts, models, indexes and stored data that may not roll back cleanly.

## Overview
AI changes can degrade quality in ways tests missed, visible only on real traffic, and a slow or impossible rollback turns a bad release into a prolonged incident. For each component ask: if this is bad, can I go back in minutes? A prompt file yes; a retired model, a re-embedded index with no snapshot, or conversation history in a new format maybe not.

## Diagram
```text
 shadow         canary          gradual           full
 (copy of  -->  1-10% of   -->  25% -> 50%  -->  100%
  traffic,      users           watching quality,
  unseen)                       errors, cost, latency
    |             |                  |
    +-------------+------------------+
                  | bad metric? set percent = 0 (flag), no redeploy
                  v
        old prompt + index snapshot + model still warm
```
*Staged rollout with a flag lets you roll back by changing a number.*

## How It Works
- **Make components switchable:** prompt version, model and retrieval config chosen by config or feature flag, not hard-coded.
- **Staged rollout:** shadow mode (new version on copies of traffic, users do not see it), then canary, then gradual increase, monitoring quality, errors, cost and latency.
- **Automatic rollback triggers** on alerts, with agreed success metrics.
- **Keep the old version warm:** old prompt, index snapshot and model during the rollout window.
- **Watch the non-reversible parts:** stored-data format changes, re-embedding the corpus (keep the old index until the new is proven), provider deprecations, and side effects agents already performed.
- Rehearse rollback and write a runbook saying who decides.

## Example
```python
import hashlib

def use_new_prompt(user_id: str, percent: int) -> bool:
    bucket = int(hashlib.md5(user_id.encode()).hexdigest(), 16) % 100
    return bucket < percent

print(use_new_prompt("alice", 10), use_new_prompt("alice", 0))
```
Output: the second value is always `False`; the first depends on alice's hash bucket. A stable per-user bucket gives a consistent canary group, and rolling back is setting percent to 0 with no redeploy.

## Watch Out
- Changing prompt, model and index in one release, so you cannot isolate the cause.
- Assuming a retired model version can be restored.
- Index changes are the classic trap: build the new index alongside, switch an alias, keep the old one for a while.
- Agent side effects (emails sent, records changed) cannot be reverted by rolling back the release.

## Remember
Keep the old prompt, model and index available, change one thing at a time, and remember that side effects already performed by agents cannot be undone.

## Script Overview
- **Hook:** "You shipped a new prompt and quality dropped. Can you undo it in five minutes?"
  - Show: Face-to-camera, then a text overlay of a countdown timer.
- **Point 1:** "Make prompt, model and retrieval config switchable by flag, not hard-coded."
  - Show: Editor showing a config flag.
- **Point 2:** "Roll out in stages: shadow, canary, gradual, with rollback criteria set beforehand."
  - Show: The rollout diagram, left to right.
- **Point 3:** "Keep the old prompt, index snapshot and model, because some things cannot be undone."
  - Show: Overlay: 'emails already sent'.
- **Example:** "Hash-bucket users into a canary percentage; rollback means setting it to zero."
  - Show: The Example code block and its output.
- **Takeaway:** "Keep old versions, change one thing at a time, and remember agent side effects stay done."
  - Show: Face-to-camera with the Remember line as a text overlay.
