# Build a Bounded Research Agent

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#129)
- **Why it matters:** Research is the classic open-ended agent task; adding hard bounds is what makes it safe to ship.

## Overview
A bounded research agent searches, reads and writes up a cited answer within hard limits. "Research this topic" has no natural end, so an unbounded agent keeps searching, drifts off-topic and returns long unsupported answers. Bounds give predictable cost and a defined finish.

## Diagram
```text
question
   |
   v
+------+   query   +----------+   note + source id   +-------+
| Plan |---------->| Search / |--------------------->| Notes |
+------+  (deduped)|  Read    |                      +---+---+
   ^               +----------+                          |
   |   bounds: max steps, tokens, time, domains          |
   +------------ loop until done or bound hit <----------+
                                                         |
                                           +-------------v----+
                                           | Write cited answer|
                                           +------------------+
```
*A bounded loop gathers notes, then writes only from those notes.*

## How It Works
- **Plan:** the model proposes a few focused queries. **Gather loop:** call search and read tools, storing short notes with source IDs, not full pages.
- **Bounds:** max steps, tool calls per type, token budget, wall-clock timeout and allowed sources/domains.
- **Dedupe:** skip repeated queries and already-read sources.
- **Stop:** when the model has enough or a bound hits. **Synthesize:** the final call uses only the notes, and every claim cites a source ID.
- Optionally verify that cited sources support the claims. If evidence is thin, say so rather than fill gaps.

## Example
`decide_next`, `run_search`, `summarize` and `write_answer` are placeholders. Result: at most 6 searches, then one cited write-up.

```python
notes, seen = [], set()
for step in range(MAX_STEPS):               # e.g. 6
    action = decide_next(question, notes)   # {"query": ...} or {"done": true}
    if action.get("done") or action["query"] in seen:
        break
    seen.add(action["query"])
    notes.append(summarize(run_search(action["query"])))  # short note + source id
return write_answer(question, notes)        # cited, only from notes
```

## Watch Out
- Treat fetched content as untrusted; it can contain injected instructions.
- Restrict domains or use your own index (e.g. company wiki) for internal assistants.
- Keep notes compact to protect context, with raw pages in storage for audit.
- Report when a bound stopped the run, so users know results may be partial. Common mistake: letting the answer draw on model memory instead of the notes.

## Remember
Give a research agent a budget and a stop rule, and make it answer only from cited notes.

## Script Overview
- **Hook:** "'Research this' has no natural end, so an unbounded agent never stops."
  - Show: Face-to-camera, then a terminal with a runaway search counter.
- **Point 1:** "Plan a few queries, then gather short notes with source IDs."
  - Show: The Diagram, highlighting Plan, Search and Notes.
- **Point 2:** "Hard bounds: max steps, token budget, timeout, allowed domains, deduped queries."
  - Show: The Diagram's bounds line, with a text overlay of the limits.
- **Point 3:** "The final answer uses only the notes, with every claim cited."
  - Show: The Diagram's last box, highlighting 'cited answer'.
- **Example:** "A loop capped at six searches, then one cited write-up."
  - Show: The Python code block, highlighting MAX_STEPS and the seen set.
- **Takeaway:** "Budget, stop rule, and answers only from cited notes."
  - Show: Face-to-camera with the Remember line as a text overlay.
