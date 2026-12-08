# Prompt Engineering vs Context Engineering

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#50)
- **Why it matters:** Most answer-quality problems in real apps come from what information is in the context, not from the wording of the instruction.

## Overview
Prompt engineering is how you word the question. Context engineering is what you put on the desk first: documents, history, tool results. A perfect prompt still fails if the needed fact is not in the window.

## Diagram
```text
+------------------ context window ------------------+
| system rules | history | retrieved docs | tool results | question |
+------------------------------------------------------+
                          |
                          v   model sees only this box
```
*Everything the model knows for this request is inside the window.*

## How It Works
- The model sees only the window, nothing else.
- Decide what goes in: rules, relevant facts, recent history, tool definitions.
- Decide what stays out: stale, irrelevant or conflicting text hurts accuracy and costs tokens.
- Budget it: every token has a limit and a price.

## Example
```python
parts = ["Rules: answer only from Docs."]
parts += [f"Doc: {d}" for d in docs[:3]]   # which docs, how many
parts += history[-4:]                      # how much history
parts.append(f"Question: {question}")
```

## Watch Out
- Debug a bad answer by printing the exact final context first.
- More context is not better context: noise lowers accuracy.

## Key Takeaways
- Wrong answer? Check what the model was given.
- Choosing what goes in matters more than wording.
- Retrieval is context engineering.

## Remember
Before you rewrite what you asked, check what the model was given.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Elastic: context engineering vs prompt engineering comparison](https://www.elastic.co/search-labs/blog/context-engineering-vs-prompt-engineering) · credit: Elastic Search Labs
- [Neo4j: context engineering components diagram](https://neo4j.com/?p=404334) · credit: Neo4j
