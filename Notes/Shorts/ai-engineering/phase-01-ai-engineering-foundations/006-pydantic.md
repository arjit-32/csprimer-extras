# Pydantic: Validate Data Before AI Sees It

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#6)
- **Why it matters:** Bad input wastes tokens and produces garbage; Pydantic rejects it cheaply before any model call.

## Overview
Model calls cost money, and models will happily answer nonsense. Python doesn't enforce type hints at runtime, so Pydantic checks data against a declared shape and fails early with a clear error, like Zod in Node.

## How It Works
- Declare a class with typed fields and constraints such as max length.
- Pydantic converts raw data (dict, JSON) to the declared types where it can.
- Failures raise a `ValidationError` listing every problem.
- Success gives you a typed object you can trust downstream; FastAPI uses the same models for request bodies.

## Example
```python
from pydantic import BaseModel, Field, ValidationError

class Question(BaseModel):
    text: str = Field(min_length=3, max_length=500)
    top_k: int = Field(default=3, ge=1, le=10)

print(Question(text="Leave policy?", top_k="5"))  # "5" becomes 5
try: Question(text="hi", top_k=50)
except ValidationError as e: print(e.error_count(), "errors")
```
- Prints `text='Leave policy?' top_k=5` then `2 errors`.

## Watch Out
- Validate at the edge so bad data never reaches retrieval or the model; length limits also cap prompt cost.
- Pydantic checks shape, not truth, and coercion can hide bugs; use strict mode when exactness matters.

## Key Takeaways
- Declare the shape once; Pydantic enforces it everywhere.
- Reject bad input before it costs tokens.
- Shape-valid does not mean correct.

## Remember
Fail early and cheaply: validate the shape before the model ever sees it.

## Visuals to Pull Up
- [Pydantic official docs on BaseModel models, fields, nesting and validation helpers](https://pydantic.dev/docs/validation/latest/concepts/models/) · credit: Pydantic
