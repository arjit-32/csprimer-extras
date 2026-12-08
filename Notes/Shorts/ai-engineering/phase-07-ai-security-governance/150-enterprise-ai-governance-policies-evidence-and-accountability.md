# Enterprise AI Governance: Policies, Evidence and Accountability

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#150)
- **Why it matters:** Organizations must show who owns each AI system, what rules apply and the evidence that controls actually work.

## Overview
Without governance, teams ship AI features ad hoc: no inventory, no owner when something breaks, no proof for auditors or customers. Governance turns good engineering habits into written policy, named owners and evidence.

## Diagram
```text
Inventory --> Risk tiers --> Policies + controls + owners --> Evidence
   ^                                                            |
   +------------------- review cycle ---------------------------+
```
*Governance is a loop: inventory, tier, control, prove, review.*

## How It Works
- Inventory: a registry of every AI system with purpose, owner, model, data and users.
- Risk tiering: an internal summarizer needs less than customer-facing decision support.
- Controls: acceptable use, data handling, access control, human oversight, vendor review, incident response, each with an owner.
- Evidence and review: audit logs, test results, access reviews and approvals, reassessed when models, prompts or tools change.

## Example
```python
registry = [{
  "system": "kb-assistant", "owner": "platform-team", "risk": "medium",
  "controls": ["acl-filter", "audit-log", "pii-redaction"],
  "evidence": ["ci-security-suite", "quarterly-access-review"],
}]
```
- An auditor's question now has a findable answer. Align with frameworks such as NIST AI RMF or the EU AI Act where relevant, and confirm specifics with legal.

## Watch Out
- Start light: an inventory and owners beat a perfect framework nobody uses.
- Automate evidence collection from CI and logs. A policy no control enforces is only a document.

## Key Takeaways
- Know every AI system and who owns it.
- Match controls to risk tier.
- Keep evidence, not just policy.

## Remember
Governance is policy plus owners plus evidence: a rule nobody enforces or proves is only a document.
