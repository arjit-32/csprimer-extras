# How to Evaluate LLM Outputs with Deterministic Tests

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#153)
- **Why it matters:** Cheap, fast, repeatable checks catch a large share of failures without needing a judge model.

## Overview
Many requirements are checkable by plain code: valid JSON, a cited source, a length limit, no forbidden string. A judge model is slower, costlier and noisier for these, so use the cheapest check that answers the question.

## How It Works
- **Format:** valid JSON, matches a schema, required fields present.
- **Content:** keywords or numbers present or absent, regex, citations point to retrieved documents.
- **Constraints and behaviour:** length, language, no PII patterns, refused when it should, right tool with valid arguments.
- Each check returns pass or fail, so report the pass rate per check.

## Example
```python
import json, re
def checks(output: str):
    try: data = json.loads(output)
    except json.JSONDecodeError: return {"valid_json": False}
    return {"valid_json": True,
            "cites_source": bool(data.get("sources")),
            "no_email": not re.search(r"\S+@\S+", data.get("answer", ""))}
print(checks('{"answer": "25 days", "sources": ["hr.pdf"]}'))  # all True
```
- A failure tells you exactly which rule broke.

## Watch Out
- Exact sentence matching breaks on harmless rewording: check facts, not wording.
- Valid format does not mean a correct answer, so do not stop here.

## Key Takeaways
- If code can check it, do not pay a judge model to.
- Run these first: they take milliseconds and fail precisely.
- They prove format and rules, not correctness.

## Remember
Check wording loosely, check facts strictly, and never assume valid format means a correct answer.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Promptfoo docs: deterministic assertion types](https://promptfoo.dev/docs/configuration/expected-outputs/deterministic) · credit: Promptfoo
