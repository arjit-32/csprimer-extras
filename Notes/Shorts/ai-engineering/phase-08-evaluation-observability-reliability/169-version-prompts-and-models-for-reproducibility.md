# Version Prompts and Models for Reproducibility

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#169)
- **Why it matters:** You cannot debug, compare or roll back what you cannot identify.

## Overview
Behaviour changes when the prompt, model, retrieval settings or index change. If none of it is recorded, "it worked last week" is unanswerable. An AI release is a bundle, so version the bundle and stamp it on every request.

## Diagram
```text
prompt support-v7 + model (pinned) + params + index snapshot + embedder
                         |
                      hash --> release_id 3fa9c1d2
                         |
          stamped on every trace, linked to eval results
```

## How It Works
- Keep prompts as files in the repo or a registry, reviewed like code.
- Pin a dated model version, not a floating alias like "latest".
- Record parameters (temperature, max tokens, tool schemas) and the data side (embedder, chunking, index snapshot).
- Hash it all into a release ID, attach it to every trace, link eval results to it.

## Example
```python
import hashlib, json
release = {"prompt": "support-v7", "model": "model-x-2025-06-01",
           "temperature": 0.2, "index": "kb-2026-03-01", "embedder": "embed-v2"}
blob = json.dumps(release, sort_keys=True).encode()
print(hashlib.sha256(blob).hexdigest()[:8])   # same config, same ID
```
- Change any field and the ID changes (model name is made up).

## Watch Out
- Floating "latest" aliases can silently change behaviour.
- Re-indexing with a new embedding model without versioning the index mismatches queries and vectors.

## Key Takeaways
- A release is prompt + model + params + data, not just code.
- Pin versions and stamp a release ID on every trace.
- This gives traceability, not guaranteed identical output.

## Remember
If you cannot identify a release, you cannot compare it, debug it or roll it back.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MLflow: prompt and eval dataset versioning, a practical guide](https://mlflow.org/articles/prompt-dataset-versioning/) · credit: MLflow
