# Version Your Prompts Like Application Code

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#53)
- **Why it matters:** Prompts change behaviour as much as code does, so they need history, review and rollback.

## Overview
Prompts change behaviour as much as code, yet prompts hard-coded or edited in a dashboard have no history. Treat a prompt as versioned configuration: reviewed, tested, and rollback-able.

## How It Works
- Keep prompts in files in the repo with a name and version.
- Review changes in pull requests, with the prompt tests running in CI.
- Log the prompt version and model name with every request.
- Load prompts by name and version, so rollback is a config change.

## Example
```python
PROMPTS = {"qa@v2": "Answer only from Context.\nContext: {context}\nQ: {question}"}

def render(name, **vars):
    return PROMPTS[name].format(**vars), name   # version travels with it
```
- Quality dropped? The logs show which version served each answer. Roll back by switching to `qa@v1`.

## Watch Out
- The same prompt can behave differently on a new model, so track both.
- Never edit production prompts live without tests.

## Key Takeaways
- Prompts need history, review and rollback like code.
- Log prompt version and model per call.
- Rollback should be a config switch.

## Remember
Version prompts like code so every behaviour change has a history.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Braintrust: prompt management reference architecture](https://www.braintrust.dev/articles/what-is-prompt-management) · credit: Braintrust
