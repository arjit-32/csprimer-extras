# Production Readiness: Reliability, Cost and Capacity

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#190)
- **Why it matters:** A launch checklist across reliability, cost and capacity prevents the predictable failures of a first release.

## Overview
Teams demo an AI feature, then discover missing timeouts, no budget and unknown limits only after launch. A readiness review is a pre-flight checklist: five questions, and any "we don't know" means not ready.

## How It Works
- **Reliability:** timeouts, backoff retries, circuit breakers, fallbacks, health checks, tested rollback.
- **Cost:** per-request and per-tenant token tracking, budgets, alerts, output limits.
- **Capacity:** known provider limits, concurrency caps, load-test results, autoscaling rules.
- **Security and ops:** least-privilege IAM, tenant isolation, log hygiene, dashboards, alerts with owners, runbooks.

## Example
```text
Reliability: what if the provider is down for an hour?
Cost:        max daily spend, and what alerts at 80%?
Capacity:    what load did we test, what broke first?
Security:    can tenant A reach tenant B's data?
Ops:         who is paged, and what is the rollback?
```

## Watch Out
- Launch gradually (internal users, then a small percentage) with a kill switch and budget cap for runaway spend or agent loops.
- Re-run the review after major changes and as usage grows.

## Key Takeaways
- Review reliability, cost, capacity, security and ops before launch.
- "We don't know" is a no-go.
- Always keep a kill switch.

## Remember
If you cannot say what happens when it fails, costs too much or overloads, you are not ready.
