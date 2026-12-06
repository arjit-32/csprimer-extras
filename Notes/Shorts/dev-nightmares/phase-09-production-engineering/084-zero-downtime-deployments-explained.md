# Zero-Downtime Deployments Explained

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#84)
- **Why it matters:** Shipping without a maintenance window needs a deployment strategy, not just a faster restart.

## Overview
Zero downtime means there is always a healthy instance serving traffic. It needs a deployment strategy, not just a faster restart.

## Diagram
```text
Rolling: [v1 v1 v1 v1] > [v2 v1 v1 v1] > [v2 v2 v1 v1] > [v2 v2 v2 v2]

Blue-green: blue (v1) gets 100%; green (v2) idle and tested
            switch --> green gets 100%; blue kept for rollback

Canary:     v1 95% ------------------> v1 0%
            v2  5% --(errors OK?)----> v2 100%
```
*Three ways to overlap old and new versions so someone always serves traffic.*

## How It Works
- Misconception: deploying means stopping the old version and starting the new one.
- Rolling: replace instances a few at a time; old and new run together briefly.
- Blue-green: run a full new environment beside the current one, test it, switch all traffic; rollback is switching back, but needs double capacity.
- Canary: send a small share of traffic to the new version, watch errors and latency, increase gradually.
- All need readiness checks, graceful shutdown and backward-compatible changes: old and new code share one database, so add a column first, deploy, remove the old one later.

## Example
```yaml
# Kubernetes rolling update (excerpt)
strategy:
  type: RollingUpdate
  rollingUpdate:
    maxUnavailable: 0
    maxSurge: 1
```
`maxSurge: 1` allows one extra new pod; `maxUnavailable: 0` never drops below the desired count, so a new pod must be ready before an old one goes.

## Watch Out
- Without a strategy, deploys cause error spikes or maintenance windows.
- Incompatible schema changes break the old version even in a "zero-downtime" deploy.

## Remember
Overlap old and new, and make every change safe for both.

## Script Overview
- **Hook:** "How do big companies deploy without going down?"
  - Show: Face-to-camera, then a text overlay: "0 seconds of downtime".
- **Point 1:** "Rolling replaces servers a few at a time."
  - Show: The Diagram: the rolling line, animating v1 boxes turning into v2.
- **Point 2:** "Blue-green builds a full copy, then switches all traffic over."
  - Show: Diagram: the blue-green lines with the switch arrow.
- **Point 3:** "Canary sends a small share to the new version first and watches."
  - Show: Diagram: the canary lines, 5% growing to 100%.
- **Example:** "Kubernetes `maxUnavailable: 0` and `maxSurge: 1` keep capacity during a rollout."
  - Show: The YAML block in Example; highlight the two settings.
- **Takeaway:** "Zero downtime is old and new versions living together safely."
  - Show: Face-to-camera with the Remember line as a text overlay.
