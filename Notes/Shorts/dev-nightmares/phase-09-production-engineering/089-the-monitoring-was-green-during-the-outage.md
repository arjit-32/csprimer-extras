# The Monitoring Was Green During the Outage

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#89)
- **Why it matters:** Dashboards that watch machines instead of user experience can look healthy while users are failing.

## Overview
Dashboards that watch machines instead of user experience can stay green while users fail. Monitor what users feel, not just what servers feel.

## How It Works
- Misconception: CPU and memory are fine and the server is up, so the system is healthy.
- A service can be up yet return errors, respond too slowly, or have a dead background queue, all with normal CPU.
- Start with the "golden signals": latency, traffic, errors, saturation. Alert on error rate and tail latency (p95/p99), since averages hide slow outliers.
- Add synthetic probes that run real flows from outside; alert on queue depth and job age.
- Keep alerts actionable to avoid alert fatigue.
- In an incident: confirm impact, check recent changes, mitigate first (rollback, scale, disable a feature), find root cause after, write a blameless postmortem.

## Example
```text
# Prometheus-style alert idea (pseudo-config)
alert: HighErrorRate
expr: rate(http_requests_total{status=~"5.."}[5m])
      / rate(http_requests_total[5m]) > 0.05
for: 5m
```
Computes the share of 5xx responses over 5 minutes and fires if above 5% for 5 minutes, avoiding pages on brief blips. It measures user-facing failure, not CPU.

## Watch Out
- Customers report the outage before your monitoring does.
- Too many noisy alerts train people to ignore them.

## Remember
Alert on what users experience, not just on what servers feel.

## Script Overview
- **Hook:** "Every dashboard was green, and the site was down."
  - Show: Face-to-camera with a screenshot of green CPU and memory graphs.
- **Point 1:** "CPU was fine, but half the requests returned 500."
  - Show: Text overlay: "CPU 20%" next to "5xx: 50%".
- **Point 2:** "Alert on symptoms: error rate, latency, traffic and saturation."
  - Show: Text overlay listing the four golden signals.
- **Point 3:** "Add an outside check that tries a real user flow, and mitigate first during incidents."
  - Show: Text overlay: "Mitigate first, root cause later".
- **Example:** "An alert that fires when the 5xx rate stays above 5% for 5 minutes."
  - Show: The code block in Example; highlight `> 0.05` and `for: 5m`.
- **Takeaway:** "Monitor the user's experience, not just the server's health."
  - Show: Face-to-camera with the Remember line as a text overlay.
