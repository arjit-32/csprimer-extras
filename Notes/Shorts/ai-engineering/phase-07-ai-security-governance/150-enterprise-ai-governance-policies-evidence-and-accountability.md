# Enterprise AI Governance: Policies, Evidence and Accountability

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#150)
- **Why it matters:** Organizations must show who owns each AI system, what rules apply and the evidence that controls actually work.

## Overview
Without governance, teams ship AI features ad hoc: no inventory, inconsistent data rules, no owner when something goes wrong, and no evidence for auditors, customers or regulators. Governance turns good engineering habits into written policy, named owners and proof. Policy without evidence is just a document.

## Diagram
```text
+-----------+   +-----------+   +------------+   +-----------+
| Inventory |-->|Risk tiers |-->| Policies + |-->| Evidence  |
| every AI  |   | low/med/  |   | controls + |   | logs,tests|
| system    |   | high      |   | owners     |   | approvals |
+-----------+   +-----------+   +------------+   +-----+-----+
      ^                                                |
      |            Review cycle (changes, audits)      |
      +------------------------------------------------+
```
*Governance is a loop: inventory, tier, control, prove, review.*

## How It Works
- **Inventory:** a registry of every AI system with purpose, owner, model/provider, data and users.
- **Risk tiering:** classify use cases by impact (internal summarizer vs customer-facing decision support) and scale requirements accordingly.
- **Policies and controls:** acceptable use, data handling (#142), access control, human oversight (#147), vendor review, incident response, with technical controls mapped to each and an owner.
- **Evidence:** audit logs, security test results, access reviews, approval records and eval reports, kept and retrievable.
- **Review cycle:** periodic reassessment and change management for model, prompt and tool changes. Align with applicable laws and frameworks (for example NIST AI RMF or the EU AI Act where relevant); confirm specifics with legal and compliance.

## Example
Output: `kb-assistant medium 3 controls`. Each system has an owner, risk tier, controls and evidence pointers, so an auditor's question has a findable answer.

```python
registry = [{
  "system": "kb-assistant", "owner": "platform-team", "risk": "medium",
  "data": ["internal docs"], "controls": ["acl-filter", "audit-log", "pii-redaction"],
  "evidence": ["ci-security-suite", "quarterly-access-review"],
}]
for s in registry:
    print(s["system"], s["risk"], len(s["controls"]), "controls")
```

## Watch Out
- Start light: an inventory and owners beat a perfect framework nobody uses.
- Automate evidence collection (CI results, log exports) so audits are not a scramble.
- Make governance part of the launch checklist and change process, not a separate bureaucracy.
- Common mistake: policies that no control enforces and no evidence supports.

## Remember
Governance is policy plus owners plus evidence: a rule nobody enforces or proves is only a document.

## Script Overview
- **Hook:** "An auditor asks which AI systems you run and who owns them. Can you answer?"
  - Show: Face-to-camera, then a blank spreadsheet titled 'AI systems'.
- **Point 1:** "Start with an inventory, then tier each system by impact."
  - Show: The Diagram, highlighting Inventory and Risk tiers.
- **Point 2:** "Write policies, map technical controls to them, and name an owner for each."
  - Show: The Diagram, highlighting Policies + controls + owners.
- **Point 3:** "Keep evidence, and review again whenever a model, prompt or tool changes."
  - Show: The Diagram, highlighting Evidence and the review loop arrow.
- **Example:** "A registry entry lists owner, risk, controls and evidence for kb-assistant."
  - Show: The Python registry code block and its printed output.
- **Takeaway:** "Governance is policy plus owners plus evidence."
  - Show: Face-to-camera with the Remember line as a text overlay.
