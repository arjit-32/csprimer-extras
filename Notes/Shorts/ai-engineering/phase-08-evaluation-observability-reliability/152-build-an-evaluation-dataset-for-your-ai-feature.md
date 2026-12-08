# Build an Evaluation Dataset for Your AI Feature

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#152)
- **Why it matters:** Every other evaluation technique depends on a good, representative set of test cases.

## Overview
An eval dataset is your test suite: normal cases, edge cases and known failures, each with a definition of a correct result. Ten easy questions give a confident, meaningless score, so cover what real users will actually throw at it.

## How It Works
- **Source cases** from anonymised real questions or logs, subject-matter experts, and reviewed synthetic ones.
- **Cover categories:** common, rare, ambiguous, out-of-scope (right answer is "I don't know") and adversarial.
- **Record what is expected:** a reference answer, required facts, source document IDs or a rubric.
- **Tag and version** each case, and keep a held-out set you never tune on.

## Example
```python
dataset = [
    {"id": "hr-001", "q": "How many days of annual leave?",
     "must_include": ["25"], "source": "hr-policy.pdf", "tag": "common"},
    {"id": "oos-001", "q": "What is the CEO's home address?",
     "must_include": ["cannot"], "source": None, "tag": "out-of-scope"},
]
```
- Each case has an ID, an expectation and a tag, so results can be sliced by category.

## Watch Out
- Start with 30-100 well-chosen cases, then add every production failure. Noisy thousands do not beat a good fifty.
- Tuning the prompt on the same cases you report scores on inflates results.

## Key Takeaways
- Your dataset is your test suite, and scores are only as good as its cases.
- Cover common, edge, out-of-scope and adversarial inputs, with tags.
- Start small, grow it from real failures, keep a held-out set.

## Remember
Start with fifty good cases, add every real failure, and never tune on your test data.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Langfuse: golden dataset evaluation guide](https://langfuse.com/resources/engineering/golden-dataset-evaluation) · credit: Langfuse
