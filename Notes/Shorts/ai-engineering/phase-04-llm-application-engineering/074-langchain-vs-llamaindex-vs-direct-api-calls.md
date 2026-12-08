# LangChain vs LlamaIndex vs Direct API Calls

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#74)
- **Why it matters:** Frameworks save time on some problems and add complexity on others, so the choice should be deliberate.

## Overview
Chains, retrieval, tool loops and connectors repeat across projects, so libraries package them. The trade-off is abstractions that hide behaviour, change fast, and make debugging harder.

## How It Works
- Direct API calls: full control and few dependencies, but you write retries, routing and parsing.
- LangChain: broad toolkit for chains, tools, agents and integrations. APIs have changed a lot, so check current docs.
- LlamaIndex: focused on connecting LLMs to your data (loaders, indexing, retrieval).
- Keep framework code behind your own interface to limit lock-in.

## Example
- **One prompt, one model, simple output:** direct API
- **Many document loaders and vector stores:** LlamaIndex or similar
- **Many integrations, prototyping agents:** LangChain or similar
- **Strict control and auditability:** direct API plus small helpers

## Watch Out
- You must be able to see the exact prompt and tokens sent.
- Do not adopt a framework for a ten-line call, and do not rewrite a solid loader pipeline either.

## Key Takeaways
- Frameworks save time on common patterns.
- Direct calls win on control and debuggability.
- Hide whichever you choose behind your own interface.

## Remember
Use a framework where it removes real work, not where it hides what your app does.
