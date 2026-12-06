# The Anatomy of an AI Application

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#3)
- **Why it matters:** Knowing the standard building blocks lets you design and debug any AI app by asking which block failed.

## Overview
An AI app looks like a chat box, but behind it are several cooperating parts. Without a mental map, every bug looks like "the AI is bad" when it is really retrieval, a prompt or a validation issue.

## Diagram
```text
+-------------+   +---------------+   +-----------------+
| API layer   |-->| Orchestration |-->| Model access    |
| auth, valid.|   | order, retry  |   | one LLM caller  |
+-------------+   +-------+-------+   +-----------------+
                          |
          +---------------+---------------+
          v                               v
+-----------------+             +-------------------+
| Knowledge/tools |             | Validation, state |
| search, DB, API |             | logs, tokens, $   |
+-----------------+             +-------------------+
```
*Orchestration sits in the middle; every block can fail on its own.*

## How It Works
- API layer: receives the request, authenticates, validates input.
- Orchestration: the code deciding the order (build prompt, retrieve, call, retry).
- Model access: one place that calls the LLM provider.
- Knowledge and tools: document search, databases, external APIs the model may need.
- Validation, state and observability: check outputs, store history and caches, log tokens and cost.

## Example
A knowledge assistant request, one block per step:

- **User asks "What is our leave policy?"**: API layer
- **Check user, rate limit**: Auth / middleware
- **Find relevant policy text**: Retrieval
- **Build prompt with question + text**: Orchestration
- **Get answer**: Model access
- **Ensure answer has a source**: Validation
- **Record tokens and latency**: Observability

When an answer is wrong, check each row in order to find the failing block.

## Watch Out
- Keep blocks separable so you can swap a model or search method without a rewrite.
- Most latency comes from the model call and retrieval; measure each block separately.
- Common mistake: prompts, retrieval and HTTP handling in one giant function.
- Common mistake: no observability, so failures are unexplainable.

## Remember
An AI app is a system of components, and you debug it by finding which block failed.

## Script Overview
- **Hook:** "Your AI app gave a bad answer. Which part actually broke?"
  - Show: Face-to-camera, then a chat box mock-up with a wrong answer.
- **Point 1:** "Behind the chat box are blocks: API, orchestration, model access, knowledge, validation."
  - Show: The diagram, revealing one block at a time.
- **Point 2:** "Orchestration decides the order and handles failure."
  - Show: Highlight the orchestration box in the diagram.
- **Point 3:** "Debug by finding the failing block, not by blaming the AI."
  - Show: Text overlay: "Which block failed?" over the diagram.
- **Example:** "A leave-policy question, traced block by block."
  - Show: The request-to-block list from the Example section, ticking each row.
- **Takeaway:** "An AI app is a system of components; find which block failed."
  - Show: Face-to-camera, Remember line as a text overlay.
