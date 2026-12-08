# Threat Modeling an LLM Application

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#131)
- **Why it matters:** You can't defend an LLM app until you know what can go wrong, where, and who the attacker is.

## Overview
Threat modeling maps how your app can be attacked before you build defenses. In an LLM app, text is both data and instructions, so new paths appear: injected prompts, poisoned documents, tool abuse, data leaks.

## Diagram
```text
+------+     +-----+     +-----------+     +-----+     +-------+
| User |---->| API |---->| Retriever |---->| LLM |---->| Tools |
+------+     +--+--+     +-----------+     +--+--+     +-------+
 untrusted      |        untrusted docs        |
                v                              v
             +------+                      +--------+
             | Logs |                      |Provider|
             +------+                      +--------+
Each arrow where data moves to more trust = a trust boundary.
```
*Draw the app, mark the boundaries, then walk threats at each one.*

## How It Works
- Draw boxes and arrows: user, API, retrieval, LLM, tools, logs, provider. Mark each trust boundary.
- Treat user input, retrieved content, tool results and model output as untrusted. Your server code and policy engine are trusted.
- At each boundary, walk STRIDE (spoofing, tampering, repudiation, information disclosure, denial of service, elevation of privilege) plus injection, exfiltration and excessive agency.
- Rank by impact times likelihood, assign a mitigation and owner.

## Example
```python
threats = [
  ("Retriever -> LLM", "Poisoned doc injects instructions", "high", "Treat as data, no tool grants"),
  ("LLM -> Email tool", "Model emails data to attacker",    "high", "Recipient allowlist + approval"),
  ("API -> Logs",       "PII stored in prompts",            "med",  "Redact before logging"),
]
```
- A row with no mitigation is a gap to fix before launch.

## Watch Out
- Do not model only the chat box: retrieval, logs and third-party providers are boundaries too.
- Redo it whenever you add a tool, data source or tenant.

## Key Takeaways
- Find where untrusted text meets power.
- Model what the app can do, not just what it can say.
- Keep it living: tied to tickets and tests.

## Remember
Threat model every boundary where untrusted text meets power, before you pick defenses.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [AI Village: threat modeling LLM applications (data flow diagram with trust boundaries)](https://aivillage.org/blog/threat-modeling-llm/) · credit: AI Village
- [AWS: threat modeling a generative AI workload (dataflow diagram)](https://aws.amazon.com/blogs/security/threat-modeling-your-generative-ai-workload-to-evaluate-security-risk) · credit: AWS Security Blog
