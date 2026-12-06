# Chatbot vs AI Agent vs Workflow

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#106)
- **Why it matters:** Picking the wrong shape (agent when a workflow would do) is the most common and most expensive design mistake in LLM apps.

## Overview
Teams say "agent" for everything, but a chat reply, a fixed pipeline and an open-ended loop differ hugely in cost, risk and debuggability. Choosing an agent when a workflow would do builds a slow, unpredictable system for a job a 3-step pipeline handles reliably.

## Diagram
```text
 CHATBOT          WORKFLOW                 AGENT
 prompt           step A                   +--> model picks tool
   |                |                      |         |
   v                v  (your if/else)      |         v
 model            step B or C              |    run tool, read
   |                |                      |         |
   v                v                      +---------+
 text             result                   ... until done

 steering wheel:  none     your code       the model
```
*The three shapes differ in who decides the next step.*

## How It Works
- Chatbot: prompt (plus history) in, text out, one turn. Can use RAG, but retrieval is a fixed step.
- Workflow: a predefined graph; branches are `if` statements in your code, possibly conditioned on an LLM output.
- Agent: the LLM gets tools, picks one, sees the result and picks again; step count is not known up front.
- Rule of thumb: who holds the steering wheel, your code or the model?
- More autonomy means more flexibility but less predictability, higher latency and cost, harder testing.

## Example
For "What is our parental leave policy?":
- Chatbot: answers from memory; may be wrong or outdated.
- Workflow: always retrieves policy chunks, then answers with citations.
- Agent: decides whether to search HR docs, the wiki, or ask a clarifying question, possibly several times.
- For this question the workflow is usually the right pick.

## Watch Out
- Default to a workflow; use an agent only where the steps genuinely cannot be known in advance.
- Every agent loop iteration is another LLM call, multiplying cost and latency.
- Hybrid is common: a workflow with one small agent step inside.
- Common mistake: calling a fixed prompt chain an "agent" and adding complexity you do not need.

## Remember
Use the simplest shape that works; most problems need a workflow, not an agent.

## Script Overview
- **Hook:** "Is everything called an agent really an agent?"
  - Show: Face to camera, then the Diagram's three columns.
- **Point 1:** "A chatbot is one turn: prompt in, text out."
  - Show: The Diagram's chatbot column.
- **Point 2:** "A workflow is a predefined graph, where your code holds the steering wheel."
  - Show: The Diagram's workflow column.
- **Point 3:** "An agent gets tools and loops, and the model decides the next step."
  - Show: The Diagram's agent column.
- **Example:** "For a parental leave question, a workflow that retrieves then answers with citations is usually enough."
  - Show: Text overlay of the three answers from the Example section.
- **Takeaway:** "Use the simplest shape that works; most problems need a workflow, not an agent."
  - Show: Face to camera with the line as a text overlay.
