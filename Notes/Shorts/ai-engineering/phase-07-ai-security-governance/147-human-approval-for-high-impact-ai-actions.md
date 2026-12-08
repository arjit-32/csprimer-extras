# Human Approval for High-Impact AI Actions

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#147)
- **Why it matters:** Some actions are too costly or irreversible to trust to a model alone; a human checkpoint caps the worst case.

## Overview
An autonomous agent can delete data, send external emails or move money after one wrong inference or injection. Classify actions by impact and reversibility: low-impact and reversible runs automatically, high-impact or irreversible pauses for a human.

## Diagram
```text
agent proposes action
  -> classify
       low impact / reversible  -> auto-run
       high impact / irreversible -> pending + human review
            approve (exact payload) -> re-check policy -> execute -> audit
            reject / timeout        -> dropped
```
*Only high-impact actions wait for a person to approve the exact payload.*

## How It Works
- Tier actions: read-only, reversible write, irreversible or external or financial.
- The top tier is stored as pending, not executed.
- Show the reviewer the real action (recipient, amount, diff) and its source, not a model-written summary.
- Approval is tied to the exact payload: change it and approval is void. Log approver, time and payload.

## Example
```python
HIGH_IMPACT = {"send_email", "issue_refund", "delete_record"}
pending = []

def request_action(tool, args):
    if tool in HIGH_IMPACT:
        pending.append((tool, args))
        return "queued for approval"
    return f"ran {tool}"
```
- `search_docs` returns `ran search_docs`. `issue_refund` returns `queued for approval`.

## Watch Out
- Approval fatigue: if everything needs approval, people click through. Reserve it for what matters.
- Approval does not replace authorization or validation; run those too.

## Key Takeaways
- Pause what you cannot undo.
- Show the exact payload, not a summary.
- Keep approvals rare so they stay meaningful.

## Remember
Pause irreversible actions for a human, and show the exact payload they are approving.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [OWASP LLM06:2025 Excessive Agency (human-in-the-loop for high-impact actions)](https://genai.owasp.org/llmrisk/llm062025) · credit: OWASP GenAI Security Project
