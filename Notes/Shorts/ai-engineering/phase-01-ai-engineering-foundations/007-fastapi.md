# FastAPI Patterns for AI Applications

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#7)
- **Why it matters:** FastAPI is the standard way to put an AI feature behind a typed, documented, async HTTP API in Python.

## Overview
An AI feature needs an HTTP interface so a frontend or other service can use it. FastAPI gives routing, Pydantic request validation, auto-generated docs and async support with little code. If you know Express, it's similar, but type hints do the validation and documentation.

## How It Works
- Decorate functions with route paths and methods.
- Pydantic models as parameters validate the JSON body automatically; invalid requests get a 422.
- A `response_model` filters and validates what you return.
- `Depends` injects shared things like the LLM client or the current user.
- `async def` endpoints let the server handle other requests while waiting on the model; docs appear at `/docs`.

## Example
```python
from fastapi import FastAPI, Depends
from pydantic import BaseModel

app = FastAPI()
class Ask(BaseModel): text: str
class Answer(BaseModel): answer: str

def get_llm(): return lambda t: f"echo: {t}"   # swap for real client

@app.post("/ask", response_model=Answer)
async def ask(body: Ask, llm=Depends(get_llm)):
    return Answer(answer=llm(body.text))
```
Run with `uvicorn main:app`. POST `{"text":"hi"}` returns `{"answer":"echo: hi"}`; a missing `text` returns 422. `Depends` makes the client replaceable in tests.

## Watch Out
- A blocking call inside `async def` stalls the whole server; use async clients.
- Common mistake: slow synchronous model calls inside async routes.
- Common mistake: returning raw model text without a response schema.
- Streaming responses are supported for token-by-token output.

## Remember
FastAPI turns typed Python functions into validated, documented endpoints, and `Depends` keeps them testable.

## Script Overview
- **Hook:** "How do you put an LLM behind an API in ten lines?"
  - Show: Face-to-camera, then the finished code on screen.
- **Point 1:** "Declare routes as functions; Pydantic types validate requests and responses."
  - Show: Code: the Ask and Answer models and the route decorator.
- **Point 2:** "Depends injects the LLM client, so tests can swap it."
  - Show: Code: highlight Depends(get_llm).
- **Point 3:** "Keep endpoints async and never block the event loop."
  - Show: Text overlay: blocking call inside async def = stalled server.
- **Example:** "Post a question and get a validated answer, or a 422."
  - Show: Terminal with two curl calls: valid body and missing text.
- **Takeaway:** "Typed functions become validated, documented endpoints."
  - Show: Browser showing the /docs page, Remember line as overlay.
