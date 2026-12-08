# Sequential vs Parallel Agent Workflows

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#119)
- **Why it matters:** The right pattern cuts latency without hurting quality; the wrong one adds cost or races.

## Overview
LLM and tool calls are slow, often seconds each, so running independent ones back to back wastes wall-clock time. But some steps truly depend on earlier output and cannot be parallelised. Dependencies decide the shape.

## Diagram
```text
 SEQUENTIAL: A --> B --> C          time = A + B + C

 PARALLEL (fan-out / fan-in):
          +--> search hr ------+
 question +--> search finance --+--> summarize
          +--> search it ------+
                                   time = slowest + merge
```
*Dependencies decide the shape: independent steps can fan out.*

## How It Works
- Sequential (chaining): each step uses the previous result; total time is A + B + C.
- Parallel (fan-out/fan-in): split into independent sub-tasks, run concurrently, then merge; total is the slowest branch plus merge.
- Common parallel uses: sectioning (different parts at once) and voting (same task several times, compare).
- Use `asyncio` or a worker pool, since calls are I/O-bound.
- Parallel costs the same tokens or more, but less time.
- Decide whether one failed branch fails everything or is skipped; cap concurrency for provider rate limits.

## Example
```python
import asyncio
async def main(question):
    hr, finance, it = await asyncio.gather(
        search("hr", question), search("finance", question), search("it", question)
    )
    return await summarize(question, [hr, finance, it])
```
Three independent searches run at once, then one summarize merges them (`search` and `summarize` are placeholders). Time is about the slowest search plus the summary.

## Watch Out
- Cap concurrency with a semaphore and set per-branch timeouts.
- Decide merge rules up front (concatenate, rank, or let a model reconcile).
- Beware shared mutable state and parallel writes to the same resource.
- Common mistake: parallelising steps that actually depend on each other.

## Remember
Dependencies decide the shape: parallel saves time, not tokens.

## Script Overview
- **Hook:** "Three independent searches ran one after another. Why are you waiting three times as long?"
  - Show: Face to camera, then the Diagram's sequential line.
- **Point 1:** "Sequential steps each use the previous result, so time adds up."
  - Show: The Diagram's top line.
- **Point 2:** "Independent steps can fan out, run together, then merge."
  - Show: The Diagram's parallel branches.
- **Point 3:** "Parallel saves time, not tokens, so cap concurrency and set timeouts."
  - Show: Text overlay: same tokens, less time.
- **Example:** "Three searches run at once with asyncio.gather, then one summarize merges them."
  - Show: The Python code block, highlighting asyncio.gather.
- **Takeaway:** "Dependencies decide the shape: parallel saves time, not tokens."
  - Show: Face to camera with the line as a text overlay.
