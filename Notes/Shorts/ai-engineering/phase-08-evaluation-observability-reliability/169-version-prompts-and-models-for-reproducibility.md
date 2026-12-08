# Version Prompts and Models for Reproducibility

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#169)
- **Why it matters:** You cannot debug, compare or roll back what you cannot identify.

## Overview
Behaviour changes when the prompt, model, retrieval settings, index or tools change, and if none of it is recorded "it worked last week" is unanswerable. Providers may update or retire models, and aliases like "latest" can silently point to a new one. An AI release is a bundle, so version the bundle and stamp it on every request.

## Diagram
```text
  prompt   support-v7 --+
  model    model-x-2025 -+
  params   temp 0.2 -----+--> hash --> release_id: 3fa9c1d2
  index    kb-2026-03 ---+                  |
  embedder embed-v2 -----+                  v
                                  stamped on every trace,
                                  linked to eval results
```
*An AI release is a bundle; hash it into one ID and attach it everywhere.*

## How It Works
- **Prompts as files** in the repo (or a prompt registry) with version numbers and review, not dashboard strings with no history.
- **Pin model versions** where the provider offers dated or fixed ones rather than floating aliases; check provider docs for availability and deprecation schedules.
- **Record parameters:** temperature, max tokens, top-p, system prompt, tool schemas.
- **Version the data side:** embedding model, chunking settings, index snapshot ID, corpus version.
- **Compose a release ID** (hash or tag of all of this), attach it to every trace, and link eval results to it.
- LLMs are not fully deterministic even with fixed settings, so this gives traceability, not guaranteed identical output.

## Example
```python
import hashlib, json

release = {"prompt": "support-v7", "model": "model-x-2025-06-01",
           "temperature": 0.2, "index": "kb-2026-03-01", "embedder": "embed-v2"}
release_id = hashlib.sha256(json.dumps(release, sort_keys=True).encode()).hexdigest()[:8]
print(release_id)
```
Output: an 8-character hash, the same every time for the same config. Change any field and it changes (the model name is made up).

## Watch Out
- Pointing at a floating "latest" model alias.
- Re-indexing with a new embedding model without versioning the index, so queries and vectors mismatch.
- Review prompt changes in pull requests with eval results attached.
- Keep old versions available so rollback is possible (#170).

## Remember
If you cannot identify a release, you cannot compare it, debug it or roll it back.

## Script Overview
- **Hook:** "It worked last week. Can you prove what was different?"
  - Show: Face-to-camera, then a text overlay '???' over two identical-looking configs.
- **Point 1:** "An AI release is prompt, model, parameters, retrieval config, index and tools."
  - Show: The bundle diagram, left column.
- **Point 2:** "Store prompts in git and pin model versions instead of latest."
  - Show: Editor showing a prompt file and a pinned model name.
- **Point 3:** "Hash the bundle into a release ID and attach it to every trace."
  - Show: Diagram: the hash arrow and the stamped-on-traces line.
- **Example:** "Hash a config dictionary into an eight-character ID that changes when any field does."
  - Show: The Example code block and the printed hash.
- **Takeaway:** "If you cannot identify a release, you cannot compare, debug or roll it back."
  - Show: Face-to-camera with the Remember line as a text overlay.
