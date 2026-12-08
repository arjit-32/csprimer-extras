# Multi-Agent Systems: When Multiple Agents Help

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#128)
- **Why it matters:** Multiple agents add cost and failure modes; knowing the few cases where they pay off saves you from over-engineering.

## Overview
A multi-agent system splits work across agents with focused roles. One agent with many tools and a long task hits limits: a crowded tool list, bloated context and no parallelism. Splitting helps, at a price.

## Diagram
```text
 task --> Orchestrator --+--> Worker A --+
                         +--> Worker B --+--> short results
                         +--> Worker C --+        |
                         (parallel, fresh contexts) v
                                 Orchestrator merges --> answer
```
*Orchestrator-worker: delegate, run in parallel, merge short results.*

## How It Works
- Orchestrator-worker is the most common pattern: a lead agent splits the task and combines results.
- Other patterns: handoff to a specialist, or one agent producing while another critiques.
- Each sub-agent has its own prompt, tool subset and fresh context, and returns only a short result.
- Cost: many more LLM calls and tokens, coordination latency, and errors that compound across handoffs.

## Example
"Compare our contracts across 5 cloud vendors":
- One agent: five long contracts in one cluttered context.
- Orchestrator-worker: five workers each return a 10-line summary in parallel; the lead compares.
- Not worth it: one HR question.

## Watch Out
- Try a single agent or workflow first; add agents only for a problem you can name.
- Give each agent a structured contract and only the tools it needs, with limits per agent.

## Key Takeaways
- Multiple agents help with context, parallelism and focus.
- They cost tokens, latency and compounding errors.
- Start with one agent or a workflow.

## Remember
Add agents only for a named problem, because every extra agent costs tokens, latency and compounding errors.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Anthropic Engineering: How we built our multi-agent research system (lead agent and subagents diagram)](https://www.anthropic.com/engineering/multi-agent-research-system) · credit: Anthropic
