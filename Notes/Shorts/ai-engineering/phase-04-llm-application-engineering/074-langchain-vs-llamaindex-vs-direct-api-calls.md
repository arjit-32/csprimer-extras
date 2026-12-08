# LangChain vs LlamaIndex vs Direct API Calls

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#74)
- **Why it matters:** Frameworks save time on some problems and add complexity on others, so the choice should be deliberate.

## Overview
Common tasks (chains, retrieval, tool loops, connectors) repeat in every project, so libraries package them. But abstractions can hide behaviour, change quickly and make debugging harder.

## How It Works
- Direct API calls: maximum control and transparency, minimal dependencies, more code for retries, routing and parsing.
- LangChain: a broad toolkit for chains, tools, agents and integrations; its APIs have evolved a lot, so check current docs.
- LlamaIndex: focused on connecting LLMs to data, with loaders, indexing and retrieval for RAG.
- Frameworks help most for prototypes, many connectors and standard patterns; direct calls plus small helpers suit simple apps and full control.
- Keep framework code behind your own interface (#47) to limit lock-in.

## Example
A decision table:

- **One prompt, one model, simple output**: Direct API
- **Many document loaders and vector stores**: LlamaIndex or similar
- **Many integrations, prototyping agents**: LangChain or similar
- **Strict control, auditability, minimal dependencies**: Direct API plus small helpers

These are leanings, not rules. Prototype with a framework if it is faster, then decide what to keep.

## Watch Out
- Check you can see the exact prompt and tokens sent; debugging needs it.
- Pin versions, and watch dependency size and security updates.
- Do not adopt a framework for a ten-line function call.
- Equally, do not rewrite a solid document-loading pipeline from scratch.

## Remember
Use a framework where it removes real work, not where it hides what your app does.

## Script Overview
- **Hook:** "LangChain, LlamaIndex or plain API calls? The choice matters more than it looks."
  - Show: Face-to-camera with three logo-free text cards: LangChain, LlamaIndex, Direct.
- **Point 1:** "Direct calls give control and transparency, but you write the plumbing."
  - Show: Text overlay: 'Control vs plumbing'.
- **Point 2:** "LangChain is broad; LlamaIndex focuses on connecting models to your data."
  - Show: Text overlay: two short labels side by side.
- **Point 3:** "Hide any framework behind your own interface, and pin versions."
  - Show: Text overlay: 'Own interface + pinned versions'.
- **Example:** "A simple prompt means direct API; many loaders means LlamaIndex or similar."
  - Show: The decision list from Example on screen, one line at a time.
- **Takeaway:** "Use a framework where it removes real work, not where it hides what your app does."
  - Show: Face-to-camera with the Remember line as a text overlay.
