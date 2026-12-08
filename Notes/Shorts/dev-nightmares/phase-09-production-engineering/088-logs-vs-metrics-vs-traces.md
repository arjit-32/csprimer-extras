# Logs vs Metrics vs Traces

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#88)
- **Why it matters:** Each signal answers a different question; using the wrong one wastes time during incidents.

## Overview
Logs, metrics and traces are three telemetry signals, each answering a different question. Using the wrong one wastes time during incidents.

## Diagram
```text
  METRICS               TRACES                LOGS
  "is it broken?"       "where is it slow?"   "why did it fail?"
  error rate up  --->   checkout->payment --> payment failed:
  since 14:02           took 4.8 s here       gateway timeout
```
*A typical incident moves from metrics to traces to logs.*

## How It Works
- Metrics: numbers aggregated over time (error rate, latency percentiles, CPU). Cheap, good for dashboards and alerts.
- Logs: timestamped records of individual events with detail.
- Traces: one request followed across services with per-step timing.
- Typical flow: a metric alert fires, a trace shows the slow service, its logs explain why.

## Example
```js
// metric: how many, how fast (prom-client)
const latency = new client.Histogram({ name: 'http_request_seconds', help: 'latency' });
// log: what happened
logger.error({ orderId, err }, 'payment failed');
// trace: span 'POST /checkout' -> 'db.query' -> 'payment-api'
```

## Watch Out
- Only logs means no trends; only metrics means no causes.
- High-cardinality labels (like user id) on metrics can explode storage cost.

## Key Takeaways
- Metrics say something is wrong.
- Traces say where.
- Logs say why.

## Remember
Metrics tell you something is wrong, traces tell you where, logs tell you why.
