# How to Design Useful AI Alerts

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#168)
- **Why it matters:** Too many noisy alerts get ignored, and too few let quality or cost problems run for days.

## Overview
AI systems fail in unusual ways: quality drops quietly, cost spikes, a provider degrades. Standard CPU and error alerts miss these, yet alert fatigue means a noisy channel hides the important one. An alert should mean "a human needs to act soon"; otherwise it belongs on a dashboard.

## How It Works
- **Signals:** error, timeout and 429 rates, breaker open; p95/p99 latency above target for several minutes; spend rate or tokens per request jumping, runaway loops, agents stuck calling tools.
- **Quality proxies:** sampled judge scores, guardrail trigger rate, refusal rate, empty retrievals, negative feedback spikes, answers with no citations.
- **Safety and drift:** spikes in prompt-injection or PII detections; changes after a model or prompt release.
- Alert on user impact and symptoms, not every internal cause, using a sustained window and a baseline.
- Route by severity (page for outage, ticket for slow degradation), and include what, since when, dashboard and trace links, and a runbook.

## Example
- Provider errors: 5xx + timeouts > 5% for 5 min, page and trigger fallback.
- Cost spike: hourly spend > 3x same hour last week, page and check loops.
- Quality drift: judge pass rate on sampled traffic < 85% for a day, ticket and review traces.
- Empty retrieval: zero chunks on > 10% of queries, ticket and check the index.
- These numbers are examples; set yours from your own baseline.

## Watch Out
- Alerting on a single failed request.
- No owner or runbook, so the alert wakes someone who cannot act.
- Quality alerts rely on sampling and judges and are noisier, so prefer trends over single points.
- Review alerts regularly and delete ones nobody acts on.

## Remember
If nobody would act on an alert, it is not an alert, so make it a dashboard.

## Script Overview
- **Hook:** "Your AI got worse for three days with no alert. Or you ignore fifty a day."
  - Show: Face-to-camera with a text overlay of a muted noisy channel.
- **Point 1:** "AI fails quietly: quality drift, cost spikes and degraded providers."
  - Show: Overlay list of the three failure types.
- **Point 2:** "Alert on user-impact symptoms over a sustained window, against a baseline."
  - Show: Overlay of the example rules from the Example list.
- **Point 3:** "Route by severity and attach traces and a runbook."
  - Show: Overlay: page versus ticket with a link to a trace.
- **Example:** "Page when errors exceed 5 percent for 5 minutes; ticket when the judge pass rate falls."
  - Show: The four example alert rules on screen, each tagged page or ticket.
- **Takeaway:** "If nobody would act on it, make it a dashboard."
  - Show: Face-to-camera with the Remember line as a text overlay.
