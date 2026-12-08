# Pydantic: Validate Data Before AI Sees It

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#6)
- **Why it matters:** Bad input wastes tokens and produces garbage; Pydantic rejects it cheaply before any model call.

## Overview
Model calls cost money and time, and models will happily answer nonsense. Python doesn't enforce type hints at runtime, so a string where you expected an int slips through. Pydantic checks data against a declared shape and fails early with a clear error, like Zod in Node.

## How It Works
- Declare a class with typed fields and optional constraints such as max length.
- Pydantic takes raw data (dict, JSON) and tries to convert each field to its declared type.
- If conversion or a constraint fails, it raises a `ValidationError` listing every problem.
- If it passes, you get a typed object you can trust downstream.
- The same models can validate model outputs later, and FastAPI uses them to validate request bodies.

## Example
```python
from pydantic import BaseModel, Field, ValidationError

class Question(BaseModel):
    text: str = Field(min_length=3, max_length=500)
    top_k: int = Field(default=3, ge=1, le=10)

print(Question(text="Leave policy?", top_k="5"))   # "5" -> 5
try:
    Question(text="hi", top_k=50)
except ValidationError as e:
    print(e.error_count(), "errors")
```
Output: `text='Leave policy?' top_k=5` then `2 errors`. "5" is coerced to an int; the bad input is rejected before any model call.

## Watch Out
- Validate at the edge (API input) so bad data never reaches retrieval or the model.
- Length limits protect you from huge, expensive prompts.
- Pydantic checks shape and type, not whether content is true or sensible.
- Coercion can hide bugs; use strict settings when exactness matters.

## Remember
Fail early and cheaply: validate the shape before the model ever sees it.

## Script Overview
- **Hook:** "Python type hints do not actually stop bad data."
  - Show: Terminal: a string passed where an int was declared, no error.
- **Point 1:** "Pydantic checks data against a declared shape and raises clear errors."
  - Show: Code: the Question model.
- **Point 2:** "Reject bad input before you spend tokens on a model call."
  - Show: Text overlay: bad input -> rejected -> no model cost.
- **Point 3:** "It checks structure, not truth."
  - Show: Face-to-camera with text overlay: shape is not truth.
- **Example:** "The string 5 becomes the number 5, and two bad fields are rejected."
  - Show: Terminal running the Example code, showing both outputs.
- **Takeaway:** "Fail early and cheaply: validate the shape before the model sees it."
  - Show: Face-to-camera, Remember line as a text overlay.
