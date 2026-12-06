# How to Evaluate LLM Outputs with Deterministic Tests

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#153)
- **Why it matters:** Cheap, fast, repeatable checks catch a large share of failures without needing a judge model.

## Overview
Many requirements are checkable by code: valid JSON, a cited source, a length limit, no forbidden string. An LLM judge is slower, costlier and less reliable than a plain assertion for these. Use the cheapest tool that can answer the question and leave nuance to judges and humans.

## How It Works
- **Format checks:** valid JSON, matches a Pydantic/JSON schema, required fields present.
- **Content checks:** keywords or numbers present or absent, regex, citations point to really retrieved documents.
- **Constraint and behaviour checks:** length, language, no PII patterns, refused when it should, right tool called with valid arguments.
- Each check returns pass/fail; report the pass rate per check.
- Exact string match is brittle for free text, so check facts, not wording.

## Example
```python
import json, re

def checks(output: str):
    try:
        data = json.loads(output)
    except json.JSONDecodeError:
        return {"valid_json": False}
    return {
        "valid_json": True,
        "has_answer": bool(data.get("answer")),
        "cites_source": bool(data.get("sources")),
        "no_email": not re.search(r"\S+@\S+", data.get("answer", "")),
    }

print(checks('{"answer": "25 days", "sources": ["hr.pdf"]}'))
```
Output: all four checks `True`. Each is cheap and exact, and a failure tells you which rule broke.

## Watch Out
- Asserting an exact sentence breaks on harmless rewording.
- Passing format checks does not mean the answer is correct; do not stop here.
- Run them on every test case and, where cheap, on live traffic as guardrails.
- They run in milliseconds, so put them first in the pipeline.

## Remember
Check wording loosely, check facts strictly, and never assume valid format means a correct answer.

## Script Overview
- **Hook:** "Before paying another model to grade your model, can a few lines of code do it?"
  - Show: Face-to-camera, then a text overlay: 'JSON valid? cites source? leaks email?'.
- **Point 1:** "JSON validity, schema, citations, length and leaks are all checkable in plain code."
  - Show: Overlay list of the three check groups: format, content, constraints.
- **Point 2:** "Deterministic checks are fast, free and repeatable, so run them before any judge."
  - Show: Terminal showing the checks finishing in milliseconds.
- **Point 3:** "Valid format never proves a correct answer."
  - Show: Text overlay: valid JSON, wrong number.
- **Example:** "Parse the JSON, assert answer and sources exist, regex for emails: four checks, all true."
  - Show: The Example code block, then the printed dictionary of four True values.
- **Takeaway:** "Check wording loosely, check facts strictly, and never equate valid format with correct."
  - Show: Face-to-camera with the Remember line as a text overlay.
