# The Anatomy of an AI Application

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#3)
- **Why it matters:** Knowing the standard building blocks lets you debug any AI app by asking which block failed.

## Overview
An AI app looks like a chat box, but behind it are cooperating parts. Without a mental map every bug looks like "the AI is bad" when it is really retrieval, a prompt or validation.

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
- Orchestration: decides the order (build prompt, retrieve, call, retry).
- Model access and knowledge/tools: the LLM call, plus document search, databases and external APIs.
- Validation, state and observability: check outputs, store history, log tokens and cost.

## Example
"What is our leave policy?" and the block that handles each step:

- **Receive and check the user**: API layer
- **Find policy text**: Retrieval
- **Build prompt, call model**: Orchestration, model access
- **Ensure the answer cites a source**: Validation
- **Record tokens and latency**: Observability

Wrong answer? Check each row in order to find the failing block.

## Watch Out
- Prompts, retrieval and HTTP handling in one giant function make every block impossible to test alone.
- No observability means failures are unexplainable; measure each block separately.

## Key Takeaways
- An AI app is a system of blocks, not just a model.
- Orchestration connects them; each can fail independently.
- Debug by finding which block failed, not by blaming the model.

## Remember
Don't ask "why is the AI wrong?" Ask "which block failed?"

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [a16z: reference stack for LLM apps (data, embeddings, orchestration, APIs, logging)](https://a16z.com/emerging-architectures-for-llm-applications/) · credit: Andreessen Horowitz
- [LangChain docs: component architecture of an LLM app](https://docs.langchain.com/oss/python/langchain/component-architecture/index.html) · credit: LangChain
