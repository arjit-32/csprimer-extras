# Chatbot vs AI Agent vs Workflow

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#106)
- **Why it matters:** Picking the wrong shape (agent when a workflow would do) is the most common and most expensive design mistake in LLM apps.

## Overview
A chat reply, a fixed pipeline and an open-ended loop differ hugely in cost, risk and debuggability. The question is simple: who decides the next step, you or the model?

## Diagram
```text
 CHATBOT        WORKFLOW              AGENT
 prompt         step A                +--> model picks tool
   |              |  (your if/else)   |         |
 model          step B or C           |    run tool, read result
   |              |                   +---------+
 text           result                ... until done
 steering:  none      your code            the model
```
*The three shapes differ in who decides the next step.*

## How It Works
- Chatbot: prompt (plus history) in, text out, one turn.
- Workflow: a predefined graph; branches are `if` statements in your code, even if an LLM fills in a step.
- Agent: the model gets tools, picks one, reads the result and picks again; step count is unknown up front.
- More autonomy means more flexibility, but also more cost, latency and unpredictability.

## Example
"What is our parental leave policy?"
- Chatbot: answers from memory, maybe outdated.
- Workflow: always retrieves policy chunks, then answers with citations. Usually the right pick.
- Agent: chooses between HR docs, wiki or a clarifying question, possibly several times.

## Watch Out
- Default to a workflow; use an agent only when the steps genuinely cannot be known in advance.
- Every agent iteration is another LLM call. A fixed prompt chain is not an agent.

## Key Takeaways
- The shapes differ by who steers: nobody, your code, or the model.
- Autonomy costs predictability, speed and money.
- Start with the simplest shape that works.

## Remember
Use the simplest shape that works; most problems need a workflow, not an agent.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Anthropic: Building effective agents (workflows vs agents, pattern diagrams)](https://www.anthropic.com/research/building-effective-agents) · credit: Anthropic
