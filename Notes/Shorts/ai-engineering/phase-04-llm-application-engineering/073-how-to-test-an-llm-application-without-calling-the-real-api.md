# How to Test an LLM Application Without Calling the Real API

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#73)
- **Why it matters:** Real API calls are slow, costly and non-deterministic, so most tests need a fake that behaves predictably.

## Overview
Tests that call a live model are slow, cost money and fail randomly. Inject a fake client instead, so tests of your logic run fast and deterministically.

## How It Works
- Depend on an interface so a fake can be injected.
- The fake returns canned text, canned tool calls, invalid JSON, or raises timeouts and 429s.
- Unit tests cover your code: prompt building, validation, retries, loop limits, budget trimming.
- Evals (periodic, real model, labelled set) measure quality as pass rates, separate from CI.

## Example
```python
class FakeLLM:
    def __init__(self, replies): self.replies = list(replies)
    def complete(self, messages, max_tokens): return self.replies.pop(0)

def test_retry_on_bad_json():
    llm = FakeLLM(["not json", '{"team": "IT"}'])
    assert get_valid_ticket(llm).team == "IT"
```
- Bad output first, then good, proves the recovery loop with no network call.

## Watch Out
- Test failure paths on purpose: timeouts, 429, malformed or empty output.
- Never assert exact text from a real model.

## Key Takeaways
- Fakes make LLM code testable in CI.
- Fakes test your code, evals test the model.
- Cover failure paths, not just the happy path.

## Remember
Fakes test your code; evals test the model.
