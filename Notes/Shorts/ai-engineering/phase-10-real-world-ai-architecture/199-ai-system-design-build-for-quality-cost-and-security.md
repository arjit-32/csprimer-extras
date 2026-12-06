# AI System Design: Build for Quality, Cost and Security

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#199)
- **Why it matters:** Every AI design decision trades off quality, cost, latency and security; good engineers make those trades explicitly.

## Overview
There is no free lunch: a bigger model improves quality but costs more and is slower, more context helps but raises cost and leak surface, and more guardrails add latency. System design is choosing the right trade-offs for the use case. Quality, cost and security (plus latency) are dials set per feature by risk and value.

## How It Works
- **Clarify:** users, task, risk level, volume, latency expectations, data sensitivity.
- **Simplest approach that works:** prompt only, then RAG, then tools, then agents; add complexity only when evaluation shows a need.
- **Quality levers:** better retrieval, prompts, evaluation, a stronger model only where needed (routing).
- **Cost levers:** caching, smaller models for easy tasks, shorter context and outputs, batching.
- **Security levers:** least privilege, tenant isolation, entitlements, input and output checks, approval gates, audit logs.
- **Operate:** evaluation, monitoring, rollback; write down assumptions and revisit them.

## Example
- **Public FAQ bot**: Small model, strong caching, light checks, low cost
- **HR policy assistant**: Stronger model, strict entitlements, citations, no caching of personal data, audit logs

Same building blocks, different settings, because the cost of being wrong differs.

## Watch Out
- Start simple and measure; most failures come from poor data and retrieval, not from needing a bigger model.
- Write a short design doc: goals, non-goals, risks, failure behaviour, metrics.
- Review security early; retrofitting isolation is painful.
- Do not jump to multi-agent designs for problems a prompt plus retrieval would solve; revisit as models, prices and usage change.

## Remember
Every AI design trades quality, cost and security, so set the dials deliberately for the risk of each feature.

## Script Overview
- **Hook:** "Every AI design decision costs you something somewhere else."
  - Show: face-to-camera with a text overlay: quality, cost, latency, security
- **Point 1:** "Quality, cost, latency and security pull against each other."
  - Show: hand-drawn four dials or sliders
- **Point 2:** "Choose the simplest approach: prompt, then RAG, then tools, then agents."
  - Show: text overlay: the four-step ladder
- **Point 3:** "Pull the cost, quality and security levers based on risk."
  - Show: text overlay: lever lists for each dial
- **Example:** "A public FAQ bot versus an HR assistant: same blocks, different settings."
  - Show: the two-row Example list side by side
- **Takeaway:** "Set the dials deliberately for each feature's risk."
  - Show: face-to-camera with the Remember line as text overlay
