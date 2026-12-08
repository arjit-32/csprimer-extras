# Zero-Downtime Deployments Explained

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#84)
- **Why it matters:** Shipping without a maintenance window needs a deployment strategy, not just a faster restart.

## Overview
Zero downtime means there is always a healthy instance serving traffic. It needs a deployment strategy, not just a faster restart.

## Diagram
```text
Rolling: [v1 v1 v1 v1] > [v2 v1 v1 v1] > [v2 v2 v1 v1] > [v2 v2 v2 v2]

Blue-green: blue (v1) 100%; green (v2) idle, tested
            switch --> green 100%; blue kept for rollback

Canary:     v1 95%  --(errors OK?)-->  v1 0%
            v2  5%                     v2 100%
```
*Three ways to overlap old and new versions so someone always serves traffic.*

## How It Works
- Rolling: replace instances a few at a time; old and new run together briefly.
- Blue-green: run a full new environment, test it, switch all traffic; rollback is switching back but needs double capacity.
- Canary: send a small share of traffic to the new version, watch errors and latency, increase gradually.
- All need readiness checks, graceful shutdown and backward-compatible changes, since old and new code share one database.

## Example
```yaml
strategy:
  type: RollingUpdate
  rollingUpdate:
    maxUnavailable: 0
    maxSurge: 1
```
- `maxSurge: 1` adds one extra new pod; `maxUnavailable: 0` means a new pod must be ready before an old one goes.

## Watch Out
- Without a strategy, deploys cause error spikes or maintenance windows.
- Incompatible schema changes break the old version even mid-rollout.

## Key Takeaways
- Zero downtime means old and new versions overlap.
- Pick rolling, blue-green or canary.
- Every change must work with both versions.

## Remember
Overlap old and new, and make every change safe for both.
