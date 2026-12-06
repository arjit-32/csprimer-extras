# How to Design a Clean AI Backend

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#5)
- **Why it matters:** Clean separation keeps AI code testable and lets you change prompts, models and data sources safely.

## Overview
AI code tends to become one long script mixing HTTP, prompts, database access and model calls. That is hard to change and hard to test, since every test would need a real model. Same fix as clean web backends: the model is just another outside system.

## How It Works
- Routes: parse the request, call a service, return a response. No prompts here.
- Services: business logic, such as `answer_question()` orchestrating retrieval and the model call.
- Clients/adapters: wrappers for the LLM gateway, vector store and database.
- Schemas, prompts and config get their own homes: Pydantic models, template files, settings (not hardcoded model names or keys).
- Tests swap in fake clients, so they need no real API.

## Example
```python
# service depends on an interface, not a real provider
def answer_question(q: str, llm, search) -> str:
    docs = search(q)
    prompt = f"Context: {docs}\nQuestion: {q}"
    return llm(prompt)

# test with fakes: no network, no cost
fake_llm = lambda p: "30 days"
print(answer_question("leave?", fake_llm, lambda q: ["30 days leave"]))
```
Output: `30 days`. Passing dependencies in makes the logic testable instantly.

## Watch Out
- Common mistake: calling the provider SDK directly inside route handlers.
- Common mistake: hardcoding model names and keys.
- Keep prompts versioned alongside code.
- Don't over-engineer: a few modules is enough to start.

## Remember
Thin routes, logic in services, outside systems behind clients, and the model is just another client.

## Script Overview
- **Hook:** "Can you test your AI backend without calling a real model?"
  - Show: Face-to-camera, then a terminal running a test with no network.
- **Point 1:** "Routes stay thin, logic lives in services, outside systems sit behind clients."
  - Show: Text overlay: routes, services, clients, revealed one layer at a time.
- **Point 2:** "Pass dependencies in, so tests can fake the model."
  - Show: Code: the answer_question signature with llm and search parameters.
- **Point 3:** "Prompts, schemas and config each get their own home."
  - Show: Text overlay: prompts/, schemas.py, settings.py.
- **Example:** "answer_question runs against a fake llm and prints 30 days."
  - Show: Terminal running the Example code and showing the output.
- **Takeaway:** "The model is just another client; keep it behind an interface."
  - Show: Face-to-camera, Remember line as a text overlay.
