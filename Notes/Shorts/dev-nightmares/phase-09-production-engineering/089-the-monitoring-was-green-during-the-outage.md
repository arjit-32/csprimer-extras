# The Monitoring Was Green During the Outage

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#89)
- **Why it matters:** Dashboards that watch machines instead of user experience can look healthy while users are failing.

## Overview
Dashboards that watch machines instead of user experience can stay green while users fail. Monitor what users feel, not just what servers feel.

## How It Works
- A service can be up yet return errors, respond too slowly, or have a dead background queue, all with normal CPU.
- Start with the golden signals: latency, traffic, errors, saturation. Alert on error rate and tail latency (p95/p99), since averages hide slow outliers.
- Add synthetic probes that run real flows from outside; alert on queue depth and job age.
- Keep alerts actionable to avoid alert fatigue.

## Example
```text
alert: HighErrorRate
expr: rate(http_requests_total{status=~"5.."}[5m])
      / rate(http_requests_total[5m]) > 0.05
for: 5m
```
- Fires when over 5% of responses are 5xx for 5 minutes. It measures user-facing failure, not CPU.

## Watch Out
- Customers report the outage before your monitoring does.
- Noisy alerts train people to ignore them.

## Key Takeaways
- Healthy machines do not mean healthy users.
- Alert on error rate and tail latency.
- Keep every alert actionable.

## Remember
Alert on what users experience, not just on what servers feel.
