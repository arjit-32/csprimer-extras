# Multi-Agent Systems: When Multiple Agents Help

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#128)
- **Why it matters:** Multiple agents add cost and failure modes; knowing the few cases where they pay off saves you from over-engineering.

## Overview
A multi-agent system splits work across several agents with focused roles. One agent with many tools and a long task hits limits: a crowded tool list, bloated context, mixed instructions and no parallelism. Splitting can fix that, at a price.

## Diagram
```text
            +--------------+
 task ----->| Orchestrator |
            +--+---+---+---+
               |   |   |      (parallel, fresh contexts)
         +-----+   |   +-----+
         v         v         v
     +--------+ +--------+ +--------+
     |Worker A| |Worker B| |Worker C|
     +---+----+ +---+----+ +---+----+
         |  short   |  short   |  short
         +----------+----------+
                    v
          Orchestrator merges --> answer
```
*Orchestrator-worker: delegate, run in parallel, merge short results.*

## How It Works
- **Orchestrator-worker:** a lead agent splits the task, delegates to workers and combines results. The most common pattern.
- **Handoff / routing:** one agent passes the conversation to a specialist. **Peer review:** one produces, another critiques.
- Each sub-agent gets its own prompt, tool subset and often a fresh context, returning only a short result. This keeps the lead's context clean.
- Workers can run in parallel.
- Costs: more LLM calls and tokens, coordination latency, and errors compounding across handoffs.

## Example
"Compare our contracts across 5 cloud vendors":
- One agent: reads five long contracts in one context, slow and cluttered.
- Orchestrator-worker: five workers each read one contract and return a 10-line summary in parallel; the orchestrator compares them.
- Not worth it: "answer this one HR question". A single call or workflow is enough.

## Watch Out
- Try a single agent or workflow first; add agents only when you can name the problem they solve.
- Define clear contracts for what each agent receives and returns (structured output), and give each only the tools it needs.
- Apply limits (#113) per agent and overall, and trace across agents.
- Common mistake: many chatty agents with vague roles passing errors and assumptions to each other.

## Remember
Add agents only for a named problem, because every extra agent costs tokens, latency and compounding errors.

## Script Overview
- **Hook:** "Is a team of AI agents better than one? Usually not."
  - Show: Face-to-camera, then a text overlay: 'more agents = more cost'.
- **Point 1:** "One overloaded agent hits limits: crowded tools, bloated context, no parallelism."
  - Show: Text overlay listing those three limits.
- **Point 2:** "Orchestrator-worker fixes that: a lead delegates and merges short results."
  - Show: The Diagram, tracing tasks down and summaries back up.
- **Point 3:** "The price is more tokens, more latency and errors compounding across handoffs."
  - Show: Text overlay: 'tokens, latency, compounding errors'.
- **Example:** "Five workers each summarize one vendor contract; the orchestrator compares them."
  - Show: The Example bullets, then the Diagram with five workers sketched.
- **Takeaway:** "Start with one agent or workflow; split only for a named problem."
  - Show: Face-to-camera with the Remember line as a text overlay.
