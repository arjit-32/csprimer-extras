# Threat Modeling an LLM Application

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#131)
- **Why it matters:** You can't defend an LLM app until you know what can go wrong, where, and who the attacker is.

## Overview
Threat modeling maps how an LLM app can be attacked before you build defenses. Classic models assume code follows fixed logic, but in an LLM app text is both data and instructions, creating new paths: injected prompts, poisoned documents, tool abuse, data leaks. Without a model you bolt on random filters and miss the real holes.

## Diagram
```text
+------+  1  +-----+  2  +-----------+  3  +-----+  4  +-------+
| User |---->| API |---->| Retriever |---->| LLM |---->| Tools |
+------+     +--+--+     +-----------+     +--+--+     +-------+
  untrusted     |          untrusted docs      |
                v                              v
             +------+                      +--------+
             | Logs |                      |Provider|
             +------+                      +--------+
Each arrow crossing to more trust = a trust boundary.
Per boundary: STRIDE + injection, exfiltration, excessive agency.
```
*Draw the app, mark the boundaries, then walk threats at each one.*

## How It Works
- Draw the app as boxes and arrows (user, API, retrieval, LLM, tools, logs, provider). Each arrow where data crosses from less to more trusted is a trust boundary.
- List assets (customer data, internal docs, API keys, tool powers) and actors (anonymous user, employee, malicious document author, compromised third-party tool, insider).
- User input, retrieved content, tool results and model output are untrusted. Your server code and policy engine are trusted.
- At each boundary, walk a checklist like STRIDE (spoofing, tampering, repudiation, information disclosure, denial of service, elevation of privilege) plus LLM items: prompt injection, exfiltration, excessive agency, cost abuse.
- Rank by impact times likelihood, assign a mitigation and owner, and revisit when you add a tool or data source.

## Example
A threat table is often enough. Output: three lines, each with risk, boundary, threat and mitigation. A row with no mitigation is a gap to fix before launch.

```python
threats = [
  ("Retriever -> LLM", "Poisoned doc injects instructions", "high", "Treat as data, strip tool grants"),
  ("LLM -> Email tool", "Model emails data to attacker",    "high", "Allowlist recipients + approval"),
  ("API -> Logs",       "PII stored in prompts",            "med",  "Redact before logging"),
]
for boundary, threat, risk, fix in threats:
    print(f"{risk:5} {boundary:18} {threat} => {fix}")
```

## Watch Out
- Do it at design time and again whenever you add a tool, data source or tenant.
- Focus on what the model can do (tools, data reach), not only what it can say.
- Keep it a living doc tied to tickets and tests, not a one-off slide.
- Common mistake: modeling only the chat box and forgetting retrieval, logs and third-party providers.

## Remember
Threat model every boundary where untrusted text meets power, before you pick defenses.

## Script Overview
- **Hook:** "Which arrow in your LLM app is the one an attacker will use?"
  - Show: Face-to-camera, then the Diagram drawn arrow by arrow.
- **Point 1:** "Draw boxes and arrows, and mark every trust boundary."
  - Show: The Diagram, circling the arrows where data crosses trust levels.
- **Point 2:** "User input, retrieved text, tool results and model output are all untrusted."
  - Show: Text overlay listing the four untrusted sources.
- **Point 3:** "At each boundary, walk STRIDE plus injection, exfiltration and excessive agency."
  - Show: Text overlay: 'S T R I D E + LLM risks'.
- **Example:** "A three-row threat table; any row without a mitigation is a launch blocker."
  - Show: The Python threats list, highlighting the mitigation column.
- **Takeaway:** "Threat model every boundary where untrusted text meets power."
  - Show: Face-to-camera with the Remember line as a text overlay.
