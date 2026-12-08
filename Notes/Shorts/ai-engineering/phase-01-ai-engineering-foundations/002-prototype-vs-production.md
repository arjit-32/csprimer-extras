# From LLM Demo to Production Application

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#2)
- **Why it matters:** Most AI demos work on five handpicked inputs; production means thousands of messy ones, forever.

## Overview
A demo proves it can work once. Production must work repeatedly, for different users, at acceptable cost, while failing safely. Teams that skip this meet failures in front of customers: wrong answers, outages, surprise bills.

## Diagram
```text
+--------+   +----------+   +----------+   +--------+   +-------+
| input  |-->| retrieve |-->| LLM call |-->| verify |-->|  log  |
| checks |   | (allowed |   | + retry  |   | output |   | cost  |
|        |   |  docs)   |   | + timeout|   |        |   |       |
+--------+   +----------+   +----------+   +--------+   +-------+
   demo = only the middle box; production = every box
```
*Each extra box guards against a real failure mode.*

## How It Works
- Inputs are empty, huge, hostile or off-topic, so validate them.
- Timeouts and rate limits happen, so add timeouts, retries and fallbacks.
- You can't eyeball quality, so build an evaluation set and measure.
- Set cost budgets and auth limits, then log and monitor every request.

## Example
```python
answer = llm(question)                      # demo

def handle(question, user):                 # production shape
    check_input(question)
    docs = retrieve(question, user)         # only what user may see
    answer = call_with_retry(llm, question, docs, timeout=20)
    verify(answer); log_metrics(user, answer)
    return answer
```
- Same core call, plus guards around it.

## Watch Out
- No timeout on the model call means one slow response ties up your server.
- Judging quality by a few manual tries; define "good" with an evaluation set before launch.

## Key Takeaways
- Production work is mostly guards around the model call.
- Each guard answers a real failure: bad input, outage, bad answer, cost.
- Track tokens, latency, errors and cost per request from day one.

## Remember
A demo proves it's possible; production proves it's dependable.
