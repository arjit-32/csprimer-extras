# How to Design Prompts That Are Testable

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#52)
- **Why it matters:** A prompt you cannot test is a prompt you cannot safely change.

## Overview
Prompts behave like code but break silently: one edit can fix a case and break five. Give a prompt a contract: defined input, checkable output, and cases with expected answers.

## How It Works
- Make output checkable: fixed labels or a JSON schema, not free prose.
- Keep fixed instructions in a template and variable input separate.
- Build a small test set: typical cases, edge cases and past failures.
- Outputs vary, so run key cases several times and track pass rate.
- Rerun the set whenever the prompt or model changes.

## Example
```python
cases = [("VPN password reset", "IT"), ("Payday date?", "Finance")]
ok = sum(classify(t) == want for t, want in cases)
print(f"{ok}/{len(cases)} passed")   # e.g. 1/2 passed
```
- A label output makes each check one equality. Run against a fake in CI, the real model nightly.

## Watch Out
- Add every production failure as a new test case.
- Three hand-picked examples is not a test set.

## Key Takeaways
- Checkable outputs make prompts testable.
- A test set turns prompt edits from guesses into measurements.
- Rerun it on every prompt or model change.

## Remember
A prompt you cannot test is a prompt you cannot safely change.
