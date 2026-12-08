# Production Checklist for Tool-Using AI Systems

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#130)
- **Why it matters:** Tool-using systems fail in ways plain chatbots do not; a checklist catches the common ones before users do.

## Overview
Once a model can act, mistakes have consequences: wrong data changes, runaway cost, leaked information. Demos hide this and production exposes it. A pre-flight checklist across design, safety, reliability, quality, observability and operations catches the repeat offenders.

## How It Works
- **Design:** is an agent really needed, or would a workflow do (#116)? Are tools few, distinct and well described (#109, #110)?
- **Safety:** validate arguments (#111), enforce permissions in code with real user identity (#112, #126), gate risky actions with human approval (#120), treat retrieved and tool text as untrusted, keep secrets out of prompts, logs and outputs.
- **Reliability:** step, token, cost and time limits with repeat detection (#113); timeouts, bounded retries, idempotent side effects (#118); graceful failures; persisted state.
- **Quality:** evals for tool selection, argument correctness and task success, plus regression tests when prompts, tools or models change.
- **Observability and operations:** trace every step (prompt, call, arguments, result, latency, tokens) with alerts; pin model and prompt versions, roll out gradually, set per-user rate limits and spend caps, define retention and deletion for memory and logs.

## Example
Audit of an assistant with a "send summary email" tool:

- **Email tool needs approval**: Yes
- **Recipient validated against company domain**: Yes
- **Loop capped at 8 steps**: Yes
- **Tool-selection eval exists**: No, add one
- **Traces stored**: Yes

One gap found, fixed before launch.

## Watch Out
- Start with the highest-risk items: permissions, approvals, limits.
- Re-run the checklist for every new tool, not just at launch; every tool is attack surface.
- Run incident reviews from traces and turn each failure into a new eval case.
- Common mistake: shipping on demo quality with no evals or traces.

## Remember
A tool-using system is production-ready only when its permissions, limits, evals and traces exist.

## Script Overview
- **Hook:** "Your agent demo works. What will production find that the demo hid?"
  - Show: Face-to-camera, then a text overlay: 'demo vs production'.
- **Point 1:** "Safety: validate arguments, enforce permissions in code, gate risky actions."
  - Show: Text overlay checklist: validate, permit, approve.
- **Point 2:** "Reliability: step limits, timeouts, bounded retries and idempotent side effects."
  - Show: Text overlay checklist: limits, timeouts, retries, idempotency.
- **Point 3:** "Quality and observability: evals for tool use, traces for every step."
  - Show: Text overlay checklist: evals, traces, alerts.
- **Example:** "Auditing an email assistant finds one gap: no tool-selection eval."
  - Show: The Example checklist, with the 'No' line highlighted.
- **Takeaway:** "Ship only with permissions, limits, evals and traces in place."
  - Show: Face-to-camera with the Remember line as a text overlay.
