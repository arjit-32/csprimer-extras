# Secure Secrets in AI Applications

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#143)
- **Why it matters:** AI apps hold provider API keys, database credentials and tool tokens, and leaked keys mean abuse, cost and data loss.

## Overview
Keys get hardcoded, committed to git, shipped in frontend code, pasted into prompts or printed in logs. A leaked LLM key can run up a large bill fast. Secrets belong in a secrets manager, read only by backend code, and never travel through the model.

## How It Works
- Keep secrets out of source control; inject them at runtime from a secrets manager or platform secret store.
- Call the LLM provider from your backend only, never from a browser or mobile app.
- Never put secrets in prompts or tool results: the model could echo them, or an injection could extract them.
- Scope keys per environment and service with spend limits, rotate them, and scan repos and logs for leaks.

## Example
```python
import os
API_KEY = os.environ.get("LLM_API_KEY")
if not API_KEY:
    raise RuntimeError("LLM_API_KEY not set")
print("key loaded")   # never print the key, even partly
```
- The key lives in the environment, not in code, prompts or logs.

## Watch Out
- A key in frontend JavaScript or a system prompt is public.
- Add a secret scanner to CI and pre-commit hooks, and give tools short-lived scoped credentials, not the master key.

## Key Takeaways
- Backend only, injected at runtime.
- Never in git, browser, prompt or logs.
- Scope, cap and rotate every key.

## Remember
Secrets live in the backend environment, never in git, the browser, the prompt or the logs.
