# How to Design Prompts That Are Testable

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#52)
- **Why it matters:** A prompt you cannot test is a prompt you cannot safely change.

## Overview
Prompts behave like code but break silently: a small edit can fix one case and break five. Giving a prompt a contract (defined input, checkable output shape, example cases with expected results) makes changes safe.

## How It Works
- Make output checkable: fixed labels, a JSON schema or required fields rather than free prose.
- Separate fixed instructions from variable inputs using a template.
- Build a small test set: typical cases, edge cases and past failures.
- Write checks: exact match for labels, schema validity, contains/doesn't-contain for text, or a rubric for fuzzy qualities.
- Output is non-deterministic, so run important cases several times or use low temperature, and track pass rate rather than single results.
- Rerun the set whenever the prompt or model changes.

## Example
```python
cases = [("VPN password reset", "IT"), ("Payday date?", "Finance")]

def run_tests(classify):
    ok = sum(classify(t) == want for t, want in cases)
    print(f"{ok}/{len(cases)} passed")
```
With a fake classifier that gets one right, this prints `1/2 passed`. A label output makes the check one equality, and the same cases can run against a fake (CI) or the real model (nightly).

## Watch Out
- Store cases next to the prompt in version control (#53).
- Add every production failure as a new test case.
- Fuzzy outputs need rubrics or an LLM judge, covered in Phase 8.
- Common mistake: judging a prompt on three hand-picked examples.

## Remember
A prompt you cannot test is a prompt you cannot safely change.

## Script Overview
- **Hook:** "One small prompt edit fixed a case and silently broke five."
  - Show: face-to-camera with a test-result list turning red.
- **Point 1:** "Give the prompt a contract: checkable output and a test set."
  - Show: text overlay: fixed labels, schema, required fields.
- **Point 2:** "Include typical cases, edge cases and past failures."
  - Show: text overlay of three test-case categories.
- **Point 3:** "Track pass rate, since outputs vary between runs."
  - Show: text overlay: 8/10 passed, not one run.
- **Example:** "A tiny loop counts correct labels and prints 1/2 passed."
  - Show: the code block run in a terminal.
- **Takeaway:** "If you cannot test a prompt, you cannot safely change it."
  - Show: face-to-camera with the Remember line overlaid.
