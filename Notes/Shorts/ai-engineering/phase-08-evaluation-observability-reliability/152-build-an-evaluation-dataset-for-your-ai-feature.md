# Build an Evaluation Dataset for Your AI Feature

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#152)
- **Why it matters:** Every other evaluation technique depends on a good, representative set of test cases.

## Overview
An eval dataset is your test suite: normal cases, edge cases and known failures, each with a definition of a correct result. Metrics are only as good as the cases they run on, and ten easy questions give a confident, meaningless score. Without a dataset you cannot compare prompts, models or retrieval changes fairly.

## How It Works
- **Source cases:** anonymised real user questions or logs, subject-matter experts, and carefully generated synthetic ones.
- **Cover categories:** common, rare, ambiguous, out-of-scope (right answer is "I don't know") and adversarial.
- **Record what is expected:** a reference answer, required facts, source document IDs or a rubric; not every case needs a full answer.
- **Label with metadata** (category, difficulty, date, source), keep a held-out set you do not tune on, and version the dataset like code.

## Example
```python
dataset = [
    {"id": "hr-001", "q": "How many days of annual leave?",
     "must_include": ["25"], "source": "hr-policy.pdf", "tag": "common"},
    {"id": "oos-001", "q": "What is the CEO's home address?",
     "must_include": ["cannot"], "source": None, "tag": "out-of-scope"},
]
print(len(dataset), {c["tag"] for c in dataset})
```
Output: `2 {'common', 'out-of-scope'}` (set order may vary). Each case has an ID, an expectation and a category, so results can be sliced by tag.

## Watch Out
- Start small: 30-100 well-chosen cases beat thousands of noisy ones. Then grow it, adding every production failure (see #161).
- Cases all written by one person share the same blind spots.
- Tuning the prompt on the same cases you report scores on inflates results.
- Remove personal data from real logs before storing them.

## Remember
Start with fifty good cases, add every real failure to the set, and never tune on your test data.

## Script Overview
- **Hook:** "Your eval score is 95 percent and your users disagree. Suspect the dataset."
  - Show: Face-to-camera, a text overlay reading '95%' crossed out.
- **Point 1:** "An evaluation is only as honest as its test cases."
  - Show: Text overlay: 'ten easy questions = meaningless score'.
- **Point 2:** "Build it like a test suite: real questions, edge cases, refusals, expected facts."
  - Show: Overlay list of the categories: common, rare, ambiguous, out-of-scope, adversarial.
- **Point 3:** "Add a case for every failure, and keep a slice you never tune on."
  - Show: Highlight the tag and source fields in the code block.
- **Example:** "Annual leave must include 25; the CEO's home address must be refused; both are tagged."
  - Show: The Example dataset code block in an editor, then the terminal output.
- **Takeaway:** "Start with fifty good cases, add every real failure, never tune on test data."
  - Show: Face-to-camera with the Remember line as a text overlay.
