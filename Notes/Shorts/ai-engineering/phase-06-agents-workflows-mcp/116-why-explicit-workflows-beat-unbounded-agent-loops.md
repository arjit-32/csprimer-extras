# Why Explicit Workflows Beat Unbounded Agent Loops

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#116)
- **Why it matters:** For most business tasks the steps are known; encoding them gives reliability the model's free choice cannot.

## Overview
Open agent loops are hard to predict, test and cost-control, and small early errors compound. If you already know the steps, having the model rediscover them every run is waste and risk. Encode the recipe in code and use the model for the judgment parts.

## How It Works
- Break the task into named steps with clear inputs and outputs.
- Use code for control flow: sequence, branches, retries, loops with limits.
- Use the LLM per step for a narrow job with a narrow prompt and structured output.
- Add checks between steps: validation, a verification call, or a human gate.
- Common patterns: prompt chaining, routing, parallel calls, evaluator-and-retry; add a small agent loop only for a step that truly needs open-ended exploration.

## Example
```python
category = classify(ticket)               # LLM, enum output
if category == "billing":
    docs = search_billing_docs(ticket)    # plain code
    draft = write_reply(ticket, docs)     # LLM
else:
    draft = write_reply(ticket, search_general_docs(ticket))
return validate(draft)                    # checks before sending
```
A support-ticket assistant: each step can be unit-tested and traced, and cost per ticket is nearly constant.

## Watch Out
- Workflows give predictable latency and cost, and easier SLAs.
- Failures localise to a step; per-step evals are possible, unlike with a free-form loop.
- Smaller, cheaper models can handle simple steps.
- Common mistake: keeping an agent because it demos well, when the steps never actually vary.

## Remember
If you know the recipe, write the recipe; agents are for genuinely open-ended work.

## Script Overview
- **Hook:** "If you already know the steps, why let the model rediscover them every run?"
  - Show: Face to camera, then a text overlay: known steps, unknown cost.
- **Point 1:** "Open agent loops are hard to predict, test and cost-control."
  - Show: Text overlay: small early errors compound.
- **Point 2:** "Put control flow in code, and use the model for narrow judgment steps."
  - Show: The Python code block, highlighting classify and write_reply.
- **Point 3:** "Add checks between steps, and use a small agent only where exploration is needed."
  - Show: Text overlay: validate, verify, human gate.
- **Example:** "A support-ticket assistant where every step is unit-testable and cost per ticket is nearly constant."
  - Show: The code block from top to bottom.
- **Takeaway:** "If you know the recipe, write the recipe; agents are for genuinely open-ended work."
  - Show: Face to camera with the line as a text overlay.
