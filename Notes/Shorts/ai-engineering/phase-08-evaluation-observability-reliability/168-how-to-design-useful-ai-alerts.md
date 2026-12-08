# How to Design Useful AI Alerts

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#168)
- **Why it matters:** Too many noisy alerts get ignored, and too few let quality or cost problems run for days.

## Overview
AI systems fail quietly: quality drops, cost spikes, a provider degrades, and CPU or error alerts miss it. An alert should mean "a human must act soon"; anything else belongs on a dashboard.

## How It Works
- **Reliability:** error, timeout and 429 rates; p95 latency above target for several minutes; breaker open.
- **Cost:** spend rate or tokens per request jumping, runaway agent loops.
- **Quality proxies:** sampled judge scores, empty retrievals, refusal rate, answers with no citations.
- Alert on user-facing symptoms over a sustained window against a baseline, and route by severity with a runbook and trace links.

## Example
- 5xx + timeouts > 5% for 5 min: page, trigger fallback.
- Hourly spend > 3x the same hour last week: page, check for loops.
- Judge pass rate on sampled traffic < 85% for a day: ticket, review traces.
- Zero chunks retrieved on > 10% of queries: ticket, check the index.
- These numbers are examples; set yours from your own baseline.

## Watch Out
- Alerting on a single failed request.
- No owner or runbook, so the alert wakes someone who cannot act.

## Key Takeaways
- Alert on symptoms users feel, over a window.
- Cover reliability, cost and quality.
- Delete alerts nobody acts on.

## Remember
If nobody would act on an alert, it is not an alert, so make it a dashboard.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Grafana: monitoring LLMs in production with OpenLIT and OpenTelemetry](https://grafana.com/blog/ai-observability-llms-in-production) · credit: Grafana Labs
