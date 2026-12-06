# Version Your Prompts Like Application Code

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#53)
- **Why it matters:** Prompts change behaviour as much as code does, so they need history, review and rollback.

## Overview
Prompts change behaviour as much as code does, but prompts edited in a dashboard or hard-coded as strings have no history. Without versioning you cannot tell what changed when quality dropped, and rollback means guessing. Treat a prompt as configuration that behaves like code.

## How It Works
- Keep prompts in files (text or YAML) in the repo, with a name and version.
- Review changes through pull requests, with tests (#52) running in CI.
- Log the prompt version with every request to link a bad answer to a version.
- Load prompts by name and version, so rollback is a config change.
- Track the model name alongside the prompt; the same prompt can behave differently on a new model.
- Separate templates from variables to avoid string-concatenation bugs and injection surprises.

## Example
```python
PROMPTS = {
    "qa@v2": "Answer only from Context.\nContext: {context}\nQ: {question}",
}

def render(name, **vars):
    return PROMPTS[name].format(**vars), name

text, version = render("qa@v2", context="Leave: 24 days", question="Leave days?")
```
The version name travels with the request so you can log it, and rollback is switching the config to `qa@v1`.

## Watch Out
- Prompts in the repo suit most teams; a prompt registry helps when non-engineers edit them.
- Log prompt version plus model for every call.
- Roll out changes gradually and compare with the old version.
- Common mistake: editing production prompts live with no tests.

## Remember
Version prompts like code so every behaviour change has a history, a review and a rollback.

## Script Overview
- **Hook:** "Quality dropped last week; which prompt change caused it?"
  - Show: face-to-camera with a dashboard text overlay showing a dip.
- **Point 1:** "Keep prompts in files with names and versions, reviewed through pull requests."
  - Show: a repo file tree with a prompts folder.
- **Point 2:** "Log the prompt version and model with every request."
  - Show: a sample log line with qa@v2 highlighted.
- **Point 3:** "Load by version so rollback is a config change."
  - Show: text overlay: qa@v2 to qa@v1.
- **Example:** "A prompt dictionary keyed qa@v2 returns its version for logging."
  - Show: the code block on screen.
- **Takeaway:** "Prompts need history, review and rollback, like code."
  - Show: face-to-camera with the Remember line overlaid.
