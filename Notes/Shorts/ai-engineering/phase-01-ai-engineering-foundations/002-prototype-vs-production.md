# From LLM Demo to Production Application

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#2)
- **Why it matters:** Most AI demos work on five handpicked inputs; production means thousands of messy ones, forever.

## Overview
A demo proves it can work once. Production must work repeatedly, for different users, at acceptable cost, while failing safely. Teams that skip this discover failures in front of customers: wrong answers, outages, surprise bills, leaked data.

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
- Inputs: production gets empty, huge, hostile or off-topic ones, so validate.
- Failures: timeouts and rate limits happen, so add timeouts, retries and fallbacks.
- Quality: you can't eyeball it, so build an evaluation set and measure.
- Cost, latency and security: set budgets and limits, enforce auth, avoid leaking other users' data.
- Operations: deploy, observe, version prompts and roll back.

## Example
```python
# Demo
answer = llm(question)

# Production shape (sketch)
def handle(question, user):
    check_input(question)            # validate size, content
    docs = retrieve(question, user)  # only what user may see
    answer = call_with_retry(llm, question, docs, timeout=20)
    verify(answer)                   # schema + sanity checks
    log_metrics(user, answer)        # tokens, latency, cost
    return answer
```
Same core call, five extra steps, each guarding against a real failure mode.

## Watch Out
- Production work is mostly guards around the call, not the call itself.
- Common mistake: no timeout on the model call, so one slow response ties up your server.
- Common mistake: judging quality by a few manual tries; define "good" with an evaluation set before launch.
- Track tokens, latency, errors and cost per request from day one.

## Remember
A demo proves it's possible; production proves it's dependable.

## Script Overview
- **Hook:** "Your AI demo worked five times. Production will try five thousand."
  - Show: Face-to-camera, then text overlay: 5 vs 5,000 inputs.
- **Point 1:** "The model call is the easy part; the guards around it are the work."
  - Show: The diagram, with the middle LLM box highlighted and the others fading in.
- **Point 2:** "Validate inputs, add timeouts and retries, measure quality on an evaluation set."
  - Show: The diagram, pointing at the input checks and verify boxes.
- **Point 3:** "Track cost, latency and security from day one."
  - Show: The log box in the diagram, with text overlay: tokens, latency, cost.
- **Example:** "Same llm call, wrapped in five guards."
  - Show: Split screen: the two-line demo versus the handle function from the Example code.
- **Takeaway:** "A demo proves it is possible; production proves it is dependable."
  - Show: Face-to-camera, Remember line as a text overlay.
