# Why Explicit Workflows Beat Unbounded Agent Loops

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#116)
- **Why it matters:** For most business tasks the steps are known; encoding them gives reliability the model's free choice cannot.

## Overview
Open agent loops are hard to predict, test and cost-control, and early errors compound. If you know the steps, do not make the model rediscover them every run. Write the recipe in code and use the model for the judgment parts.

## How It Works
- Break the task into named steps with clear inputs and outputs.
- Code handles control flow: sequence, branches, retries, bounded loops.
- Each LLM call does one narrow job with structured output.
- Add checks between steps: validation, verification, or a human gate.

## Example
```python
category = classify(ticket)              # LLM, enum output
docs = search_docs(category, ticket)     # plain code
draft = write_reply(ticket, docs)        # LLM
return validate(draft)                   # check before sending
```
A support-ticket assistant: each step is unit-testable and traceable, and cost per ticket is nearly constant.

## Watch Out
- Add a small agent loop only inside a step that truly needs open-ended exploration.
- Do not keep an agent because it demos well when the steps never vary.

## Key Takeaways
- Known steps belong in code, not in the model's discretion.
- Workflows give predictable cost, latency and per-step evals.
- Agents are for genuinely open-ended work.

## Remember
If you know the recipe, write the recipe; agents are for genuinely open-ended work.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Anthropic: Building effective agents (prompt chaining, routing, parallelization patterns)](https://www.anthropic.com/research/building-effective-agents) · credit: Anthropic
