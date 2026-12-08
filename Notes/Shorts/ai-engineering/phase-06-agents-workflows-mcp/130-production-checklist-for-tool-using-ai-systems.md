# Production Checklist for Tool-Using AI Systems

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#130)
- **Why it matters:** Tool-using systems fail in ways plain chatbots do not; a checklist catches the common ones before users do.

## Overview
Once a model can act, mistakes have consequences: wrong data changes, runaway cost, leaked information. Demos hide this; production exposes it. Check five areas before launch.

## How It Works
- Safety: validate arguments, enforce permissions in code with the real user identity, approve risky actions, treat tool and retrieved text as untrusted.
- Reliability: step, token, cost and time limits, bounded retries, idempotent side effects, persisted state.
- Quality: evals for tool choice, argument correctness and task success, rerun when prompts, tools or models change.
- Observability: trace every step (prompt, call, arguments, result, latency, tokens) with alerts.
- Operations: pin model and prompt versions, per-user rate limits and spend caps, retention rules for memory and logs.

## Example
Audit of an assistant with a "send summary email" tool:
- Email needs human approval: yes.
- Recipient checked against company domain: yes.
- Loop capped at 8 steps: yes.
- Tool-selection eval: no, add one.
- Traces stored: yes.

One gap, fixed before launch.

## Watch Out
- Start with the highest risks: permissions, approvals, limits.
- Re-run the checklist for every new tool, since each is attack surface.

## Key Takeaways
- Safety, reliability, quality, observability, operations: check all five.
- Every failure becomes a new eval case.
- Never ship on demo quality alone.

## Remember
A tool-using system is production-ready only when its permissions, limits, evals and traces exist.
