# AI System Design: Build for Quality, Cost and Security

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#199)
- **Why it matters:** Every AI design decision trades off quality, cost, latency and security; good engineers make those trades explicitly.

## Overview
A bigger model improves quality but costs more and is slower. More context helps but raises cost and leak surface. Guardrails add latency. These are dials, set per feature by risk and value.

## How It Works
- **Clarify first:** users, task, risk, volume, latency, data sensitivity.
- **Simplest thing that works:** prompt only, then RAG, then tools, then agents. Add complexity only when evaluation shows a need.
- **Cost levers:** caching, smaller models for easy tasks, shorter context and outputs, batching.
- **Security levers:** least privilege, tenant isolation, entitlements, input and output checks, approval gates, audit logs.

## Example
```text
Public FAQ bot:  small model, heavy caching, light checks
HR assistant:    stronger model, strict entitlements, citations,
                 no caching of personal data, audit logs
```
- Same building blocks, different settings, because the cost of being wrong differs.

## Watch Out
- Most failures come from poor data and retrieval, not from needing a bigger model.
- Retrofitting security and isolation is painful, so review them early.

## Key Takeaways
- Quality, cost, latency and security trade off against each other.
- Set the dials by the risk of each feature.
- Start simple, measure, then add complexity.

## Remember
Same building blocks, different dials, set by the cost of being wrong.
