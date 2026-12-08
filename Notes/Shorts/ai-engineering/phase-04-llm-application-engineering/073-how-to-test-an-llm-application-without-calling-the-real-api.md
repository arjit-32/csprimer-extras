# How to Test an LLM Application Without Calling the Real API

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#73)
- **Why it matters:** Real API calls are slow, costly and non-deterministic, so most tests need a fake that behaves predictably.

## Overview
Tests that call a live model are slow, cost money, fail randomly and need network access. Without mocks, CI is flaky and nobody runs the tests.

## How It Works
- Depend on an interface (#47) so a fake client can be injected.
- The fake returns canned text, canned tool calls, invalid JSON, or raises timeouts and rate-limit errors.
- Unit tests cover your logic: prompt building, validation, retries, tool loop limits, budget trimming.
- Contract tests use recorded real responses to check parsing matches the provider format.
- Evals (periodic, real model, labelled set) measure quality with pass rates, not exact matches; keep them separate from deterministic CI tests.

## Example
```python
class FakeLLM:
    def __init__(self, replies): self.replies = list(replies)
    def complete(self, messages, max_tokens):
        return self.replies.pop(0)

def test_retry_on_bad_json():
    llm = FakeLLM(["not json", '{"team": "IT"}'])
    assert get_valid_ticket(llm).team == "IT"
```

The fake returns bad output first, then good, proving the recovery loop works with no network call. It says nothing about real model quality; that needs evals.

## Watch Out
- Test failure paths on purpose: timeouts, 429, malformed output, empty responses.
- Record and replay real responses where useful, scrubbing sensitive data.
- Fix seeds or temperature in evals, but expect some variance.
- Never assert exact text from a real model.

## Remember
Fakes test your code; evals test the model.

## Script Overview
- **Hook:** "Your tests call a live model. Why are they slow, costly and randomly failing?"
  - Show: Face-to-camera, then a CI screen with a red failing run.
- **Point 1:** "Inject a fake client that returns canned replies, bad JSON, or errors."
  - Show: Code block: the FakeLLM class.
- **Point 2:** "Unit-test your own logic in CI, and use contract tests for provider formats."
  - Show: Text overlay: 'Unit tests + contract tests'.
- **Point 3:** "Run evals separately, on a schedule, to measure real model quality."
  - Show: Text overlay: 'Evals: real model, labelled set'.
- **Example:** "The fake returns bad JSON first and good JSON second, proving retry works."
  - Show: Code block from Example, with the test function highlighted.
- **Takeaway:** "Fakes test your code; evals test the model."
  - Show: Face-to-camera with the Remember line as a text overlay.
