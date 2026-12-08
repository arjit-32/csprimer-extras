# Build a Bounded Research Agent

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#129)
- **Why it matters:** Research is the classic open-ended agent task; adding hard bounds is what makes it safe to ship.

## Overview
"Research this topic" has no natural end, so an unbounded agent keeps searching, drifts and writes unsupported answers. A bounded research agent gathers short notes within hard limits, then writes a cited answer only from those notes.

## Diagram
```text
 question -> Plan -> Search/Read -> Notes (+ source IDs)
               ^   bounds: steps, tokens, time, domains  |
               +------ loop until done or bound hit -----+
                                                         v
                                        Write cited answer from notes
```
*Gather notes in a bounded loop, then write only from them.*

## How It Works
- Plan a few focused queries; store short notes with source IDs, not full pages.
- Bounds: max steps, per-tool limits, token budget, timeout, allowed domains.
- Dedupe repeated queries and already-read sources.
- Synthesize from the notes only, citing a source ID per claim. If evidence is thin, say so.

## Example
`decide_next`, `run_search`, `summarize`, `write_answer` are placeholders.
```python
notes, seen = [], set()
for step in range(MAX_STEPS):               # e.g. 6
    action = decide_next(question, notes)
    if action.get("done") or action["query"] in seen: break
    seen.add(action["query"])
    notes.append(summarize(run_search(action["query"])))
return write_answer(question, notes)        # cited, only from notes
```

## Watch Out
- Fetched content is untrusted and can carry injected instructions. Restrict domains where you can.
- Tell users when a bound stopped the run, since results may be partial.

## Key Takeaways
- Give the agent a budget and a stop rule.
- Keep compact notes with source IDs.
- Answer only from the notes, not model memory.

## Remember
Give a research agent a budget and a stop rule, and make it answer only from cited notes.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [NVIDIA AI-Q blueprint: Shallow Researcher agent (bounded tool loop with budget)](https://docs.nvidia.com/aiq-blueprint/2.2.1/architecture/agents/shallow-researcher.html) · credit: NVIDIA
