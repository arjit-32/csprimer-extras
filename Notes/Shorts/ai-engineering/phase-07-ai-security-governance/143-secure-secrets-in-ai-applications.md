# Secure Secrets in AI Applications

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#143)
- **Why it matters:** AI apps hold provider API keys, database credentials and tool tokens, and leaked keys mean abuse, cost and data loss.

## Overview
Keys get hardcoded, committed to git, put in frontend code, pasted into prompts or printed in logs. A leaked LLM key can rack up large bills quickly, and a leaked database token exposes data. Secrets belong in a secrets manager, read only by backend code, and never travel through the model.

## How It Works
- Keep secrets out of source control; inject them at runtime from a secrets manager or platform secret store.
- Call the LLM provider from your backend only; never ship the key to a browser or mobile app.
- Never put secrets in prompts or tool results; the model could echo them or an injection could extract them.
- Scope keys per environment and service, with minimal permissions and spend limits where supported.
- Rotate regularly and on any suspicion; scan repos and logs for leaked keys.

## Example
Output with the variable set: `key loaded: abcd...`. The key never appears in code or prompts, and never in full in logs.

```python
import os
API_KEY = os.environ.get("LLM_API_KEY")
if not API_KEY:
    raise RuntimeError("LLM_API_KEY not set")
print("key loaded:", API_KEY[:4] + "...")
```

## Watch Out
- Use a secrets manager with audit trails and automatic rotation where possible.
- Add a secret scanner in CI and pre-commit hooks.
- Give tools short-lived scoped credentials rather than the app's master key.
- Common mistake: an API key in frontend JavaScript or a system prompt.

## Remember
Secrets live in the backend environment, never in git, the browser, the prompt or the logs.

## Script Overview
- **Hook:** "One leaked LLM key can run up a huge bill overnight."
  - Show: Face-to-camera, then a git history showing a committed key.
- **Point 1:** "Keep secrets out of git and inject them at runtime from a secrets manager."
  - Show: Text overlay: '.env in git' crossed out, 'secrets manager' ticked.
- **Point 2:** "Call the provider from your backend only, never from a browser or mobile app."
  - Show: Text overlay: browser -> backend -> provider.
- **Point 3:** "Never put secrets in prompts or logs, and rotate keys regularly."
  - Show: Text overlay: prompts, logs, tool results with crosses.
- **Example:** "The key is read from the environment and only its first four characters are printed."
  - Show: The Python code block and its printed output.
- **Takeaway:** "Secrets live in the backend environment, never in git, the browser, prompt or logs."
  - Show: Face-to-camera with the Remember line as a text overlay.
