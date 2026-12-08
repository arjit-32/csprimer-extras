# How to Design a Clean AI Backend

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#5)
- **Why it matters:** Passing the model in as a dependency makes AI code testable without network calls or cost.

## Overview
AI code tends to become one long script mixing HTTP, prompts, database access and model calls, so every test needs a real model. The fix is the usual one for web backends: treat the model as an outside system and pass it in.

## How It Works
- Routes: parse the request, call a service, return a response. No prompts here.
- Services: business logic such as `answer_question()`, taking its LLM and search clients as arguments.
- Clients: thin wrappers for the LLM gateway, vector store and database.
- Prompts, schemas and settings live in their own files, not hardcoded in handlers.

## Example
```python
def answer_question(q, llm, search):
    docs = search(q)
    return llm(f"Context: {docs}\nQuestion: {q}")

fake_llm = lambda p: "30 days"          # test with fakes
print(answer_question("leave?", fake_llm, lambda q: ["30 days leave"]))
```
- Prints `30 days`: no network, no cost, instant test.

## Watch Out
- Calling the provider SDK directly inside route handlers couples every test to the real API.
- Don't over-engineer: a few modules is enough to start.

## Key Takeaways
- Thin routes, logic in services, outside systems behind clients.
- Pass dependencies in so tests can swap in fakes.
- Version prompts and keep model names in config.

## Remember
The model is just another client: pass it in, don't hardwire it.
