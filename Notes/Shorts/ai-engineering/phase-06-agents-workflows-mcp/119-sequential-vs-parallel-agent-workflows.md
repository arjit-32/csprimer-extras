# Sequential vs Parallel Agent Workflows

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#119)
- **Why it matters:** The right pattern cuts latency without hurting quality; the wrong one adds cost or races.

## Overview
LLM and tool calls take seconds each, so running independent ones back to back wastes wall-clock time. Steps that depend on earlier output cannot be parallelized. Dependencies decide the shape.

## Diagram
```text
 SEQUENTIAL: A --> B --> C        time = A + B + C

 PARALLEL:  +--> search hr ------+
 question --+--> search finance -+--> summarize
            +--> search it ------+   time = slowest + merge
```
*Independent steps fan out, then merge.*

## How It Works
- Sequential: each step uses the previous result.
- Parallel: run independent sub-tasks concurrently, then merge. Uses `asyncio`, since calls are I/O-bound.
- Two common uses: sectioning (different parts at once) and voting (same task several times).
- Parallel costs the same tokens or more, but less time.

## Example
```python
hr, fin, it = await asyncio.gather(
    search("hr", q), search("finance", q), search("it", q))
return await summarize(q, [hr, fin, it])
```
`search` and `summarize` are placeholders. Time is about the slowest search plus the summary.

## Watch Out
- Cap concurrency for provider rate limits, set per-branch timeouts, and decide if one failed branch fails all.
- Do not parallelize steps that actually depend on each other.

## Key Takeaways
- Independent steps can run in parallel; dependent ones cannot.
- Parallel saves time, not tokens.
- Plan merging and failure rules up front.

## Remember
Dependencies decide the shape: parallel saves time, not tokens.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Anthropic: Building effective agents (parallelization: sectioning and voting)](https://www.anthropic.com/research/building-effective-agents) · credit: Anthropic
