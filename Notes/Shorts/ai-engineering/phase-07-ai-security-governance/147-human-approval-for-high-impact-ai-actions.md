# Human Approval for High-Impact AI Actions

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#147)
- **Why it matters:** Some actions are too costly or irreversible to trust to a model alone; a human checkpoint caps the worst case.

## Overview
Fully autonomous agents can delete data, send external emails or move money after one wrong inference or injection. Classify actions by impact and reversibility: low-impact and reversible runs automatically, high-impact or irreversible pauses for a human to approve.

## Diagram
```text
agent proposes action
        |
        v
  +-----------+  low impact / reversible   +-----------+
  |  Classify |--------------------------->| Auto-run  |
  +-----+-----+                            +-----------+
        | high impact / irreversible
        v
  +-----------+   approve (exact payload)  +-----------+
  |  Pending  |--------------------------->|  Execute  |
  |  + human  |                            | re-check  |
  |  review   |--- reject / timeout ---> dropped        |
  +-----------+                            +-----+-----+
                                                 v
                                            audit log
```
*Only high-impact actions wait for a person to approve the exact payload.*

## How It Works
- Tier actions: read-only, reversible write, irreversible or external or financial.
- For the top tier, the agent produces a proposed action, stored as pending, not an executed one.
- Show the reviewer the concrete action (recipient, amount, diff), the reasoning and source documents, not just "approve?".
- Execute only on explicit approval tied to the exact payload; if the payload changes, approval is void.
- Record who approved, when and what in the audit log, with timeouts and escalation for unanswered requests.

## Example
Output: `ran search_docs` then `queued for approval`. A human or approval service later releases the queued item, and the executor re-checks policy at that moment.

```python
HIGH_IMPACT = {"send_email", "issue_refund", "delete_record"}
pending = []

def request_action(tool, args):
    if tool in HIGH_IMPACT:
        pending.append((tool, args))
        return "queued for approval"
    return f"ran {tool}"

print(request_action("search_docs", {"q": "policy"}))
print(request_action("issue_refund", {"order_id": 55, "amount": 40}))
```

## Watch Out
- Beware approval fatigue: if everything needs approval, people click through. Reserve it for what matters.
- Show the real parameters and diffs, not a summary the model wrote.
- Approval does not replace authorization or validation; run those too.
- Common mistake: letting the model describe the action to the approver.

## Remember
Pause irreversible actions for a human, and show the exact payload they are approving.

## Script Overview
- **Hook:** "Should your agent be allowed to send emails and move money alone?"
  - Show: Face-to-camera, then a text overlay: 'one wrong inference'.
- **Point 1:** "Tier actions by impact and reversibility: read, reversible write, irreversible."
  - Show: The Diagram, highlighting the Classify box and its two exits.
- **Point 2:** "High-impact actions become pending, and the reviewer sees the concrete payload."
  - Show: The Diagram's Pending box, with a mock approval card showing recipient and amount.
- **Point 3:** "Approval is tied to the exact payload, recorded, and re-checked at execution."
  - Show: The Diagram's Execute and audit log boxes.
- **Example:** "search_docs runs at once; issue_refund is queued for approval."
  - Show: The Python code block and its two printed lines.
- **Takeaway:** "Pause irreversible actions for a human, and show the exact payload."
  - Show: Face-to-camera with the Remember line as a text overlay.
