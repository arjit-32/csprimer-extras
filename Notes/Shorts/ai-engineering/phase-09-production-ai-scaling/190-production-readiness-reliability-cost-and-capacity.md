# Production Readiness: Reliability, Cost and Capacity

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#190)
- **Why it matters:** A launch checklist across reliability, cost and capacity prevents the predictable failures of a first release.

## Overview
Teams demo an AI feature, then discover missing timeouts, no budgets, unknown limits and no on-call plan only after launch. A readiness review turns scattered lessons into a repeatable gate before going live, like a pre-flight checklist pilots run every time.

## How It Works
- **Reliability:** timeouts, retries with backoff, circuit breakers, fallbacks (second model or graceful degradation), health checks, graceful shutdown, tested rollback.
- **Cost:** per-request and per-tenant token tracking, budgets and alerts, caching, model routing, output length limits.
- **Capacity:** known provider limits, concurrency caps, load-test results, autoscaling rules, queue and worker limits.
- **Safety and security:** least-privilege IAM, secrets handling, tenant isolation, log hygiene.
- **Operations:** dashboards (p95 latency, error rate, spend), alerts with owners, runbooks, an incident process.

## Example
- **Reliability**: What happens if the model provider is down for an hour?
- **Cost**: What is our max daily spend, and what alerts at 80%?
- **Capacity**: What load did we test, and what breaks first?
- **Security**: Can tenant A reach tenant B's data?
- **Ops**: Who gets paged and what is the rollback?

If any answer is "we don't know", it is not ready.

## Watch Out
- Run the review before launch and after major changes.
- Pair every alert with an owner and a runbook step.
- Launch gradually (internal users, small percentage) with the ability to turn the feature off.
- Have a kill switch and budget cap for runaway spend or agent loops, and revisit capacity assumptions as usage grows.

## Remember
If you cannot answer what happens when it fails, costs too much or overloads, you are not ready to launch.

## Script Overview
- **Hook:** "Most AI launches fail in ways a checklist would have predicted."
  - Show: face-to-camera, holding up a checklist
- **Point 1:** "Check reliability: timeouts, retries, fallbacks and a tested rollback."
  - Show: text overlay: the reliability items
- **Point 2:** "Check cost and capacity: budgets, alerts, known limits and load tests."
  - Show: text overlay: the cost and capacity items
- **Point 3:** "Check security and operations: isolation, least privilege, owners and runbooks."
  - Show: text overlay: the security and operations items
- **Example:** "Ask what happens if the provider is down for an hour."
  - Show: the Example question list on screen
- **Takeaway:** "Any we-don't-know answer means not ready."
  - Show: face-to-camera with the Remember line as text overlay
