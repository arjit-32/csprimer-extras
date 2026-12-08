# FastAPI Patterns for AI Applications

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#7)
- **Why it matters:** FastAPI is the standard way to put an AI feature behind a typed, documented, async HTTP API in Python.

## Overview
An AI feature needs an HTTP interface so a frontend or another service can use it. FastAPI gives routing, Pydantic validation, auto-generated docs and async support in a few lines. If you know Express, type hints here do the validation and documentation.

## How It Works
- Decorate functions with route paths and methods.
- A Pydantic model as a parameter validates the JSON body; invalid requests get a 422.
- `response_model` validates and filters what you return.
- `Depends` injects shared things like the LLM client, and `async def` lets the server handle other requests while waiting on the model. Docs appear at `/docs`.

## Example
```python
app = FastAPI()
class Ask(BaseModel): text: str
class Answer(BaseModel): answer: str

def get_llm(): return lambda t: f"echo: {t}"   # swap for real client

@app.post("/ask", response_model=Answer)
async def ask(body: Ask, llm=Depends(get_llm)):
    return Answer(answer=llm(body.text))
```
- POST `{"text":"hi"}` returns `{"answer":"echo: hi"}`; a missing `text` returns 422.
- Tests can replace `get_llm` with `app.dependency_overrides`.

## Watch Out
- A blocking call inside `async def` stalls the whole server; use async clients.
- Returning raw model text without a response schema leaves outputs unchecked.

## Key Takeaways
- Typed functions become validated, documented endpoints.
- `Depends` keeps the model client replaceable and testable.
- Never block the event loop inside an async route.

## Remember
FastAPI turns typed Python functions into validated endpoints, and `Depends` keeps them testable.

## Visuals to Pull Up
- [FastAPI home page and docs, including the built-in interactive Swagger UI at /docs](https://fastapi.tiangolo.com/) · credit: FastAPI (tiangolo)
