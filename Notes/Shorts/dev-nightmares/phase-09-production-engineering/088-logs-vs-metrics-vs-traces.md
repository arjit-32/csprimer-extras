# Logs vs Metrics vs Traces

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#88)
- **Why it matters:** Each signal answers a different question; using the wrong one wastes time during incidents.

## Overview
Logs, metrics and traces are three telemetry signals, each answering a different question. Using the wrong one wastes time during incidents.

## Diagram
```text
  METRICS                TRACES                 LOGS
  "is it broken?"        "where is it slow?"    "why did it fail?"
  error rate up  ----->  checkout->payment ---> payment failed:
  since 14:02            took 4.8 s here        gateway timeout
  (alert fires)          (one request's path)   (event detail)
```
*A typical incident moves from metrics to traces to logs.*

## How It Works
- Misconception: they are three names for the same thing.
- Metrics: numbers aggregated over time (rates, error rate, latency percentiles, CPU). Cheap, good for dashboards and alerts: "is something wrong, and since when?"
- Logs: timestamped records of individual events with detail: "what exactly happened?"
- Traces: one request followed across services with per-step timing: "where was the time spent or where did it fail?"
- Typical flow: metric alert fires, a trace shows the slow service, its logs explain why.

## Example
```js
// metric: how many, how fast (prom-client)
const latency = new client.Histogram({ name: 'http_request_seconds', help: 'latency' });

// log: what happened
logger.error({ orderId, err }, 'payment failed');

// trace: where the time went (OpenTelemetry span)
// span 'POST /checkout' -> 'db.query' -> 'payment-api'
```
The histogram counts durations with no per-request detail, the log keeps one failure's detail, and the trace links one request's steps with timing.

## Watch Out
- Only logs means no trends; only metrics means no causes.
- High-cardinality labels (like user id) on metrics can explode storage cost.

## Remember
Metrics tell you something is wrong, traces tell you where, logs tell you why.

## Script Overview
- **Hook:** "Logs, metrics, traces: three tools, three different questions."
  - Show: Face-to-camera with three words appearing as text overlays.
- **Point 1:** "Metrics are numbers over time; they tell you something is broken."
  - Show: The Diagram: the metrics column with the alert highlighted.
- **Point 2:** "Traces follow one request across services; they show where it's slow."
  - Show: Diagram: the traces column, tracing the arrow from checkout to payment.
- **Point 3:** "Logs hold event details; they tell you why it failed."
  - Show: Diagram: the logs column with the error message highlighted.
- **Example:** "A histogram, an error log and a trace span for one checkout."
  - Show: The code block in Example; highlight the three comment labels.
- **Takeaway:** "Metrics say something's wrong, traces say where, logs say why."
  - Show: Face-to-camera with the Remember line as a text overlay.
