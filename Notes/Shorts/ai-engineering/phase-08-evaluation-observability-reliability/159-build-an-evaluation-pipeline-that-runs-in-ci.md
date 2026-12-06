# Build an Evaluation Pipeline That Runs in CI

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#159)
- **Why it matters:** Evaluations only protect you if they run automatically on every change.

## Overview
Manual eval runs get skipped when people are busy, and regressions ship. Putting evaluation in CI makes it as routine as unit tests: "evaluation as code". It works like Node.js CI (push, install, test, fail the PR if red), except the tests call an LLM and compare scores to thresholds.

## Diagram
```text
git push --> CI job
               |
               v
   +--------------------------+     every PR: small smoke set,
   | load dataset + prompts   |     deterministic checks
   | run pipeline, score      |     nightly: big judge-based set
   +--------------------------+
               |
               v
   metric >= threshold?  --yes--> green, save results as artifact
               |
              no --> exit 1 --> PR blocked
```
*Evaluation runs like unit tests: thresholds in the repo, a non-zero exit blocks the merge.*

## How It Works
- Store datasets, prompts, scorer code and thresholds in the repo.
- A script runs the pipeline over the dataset, computes metrics, and exits non-zero if a threshold fails.
- Tiers: a small fast smoke set with deterministic checks on every PR; the larger judge-based set nightly or before release.
- Save results as an artifact or PR comment so reviewers see which cases changed.
- Control cost and flakiness: cache unchanged calls, low temperature, run in parallel, allow a small tolerance band, retry transient API errors.

## Example
```python
import sys

def run_eval():          # returns pass rate per metric
    return {"valid_json": 1.0, "grounded": 0.82}

THRESHOLDS = {"valid_json": 0.99, "grounded": 0.85}
failed = {m: s for m, s in run_eval().items() if s < THRESHOLDS[m]}
print("failed:", failed)
sys.exit(1 if failed else 0)
```
Output: `failed: {'grounded': 0.82}`, and exit code 1 turns the CI job red.

## Watch Out
- Thresholds so tight that natural noise fails builds teach people to ignore the job.
- Not pinning the model version lets scores shift without any code change.
- Keep API keys in CI secrets and be careful with real user data in test sets.
- Keep PR checks fast and cheap, and track scores over time, not just pass/fail.

## Remember
Pin your model version, allow for noise, and make failing evals block the merge.

## Script Overview
- **Hook:** "If your evals only run when you remember, they will not run."
  - Show: Face-to-camera, then a text overlay of a skipped manual checklist.
- **Point 1:** "Put datasets, prompts, scorers and thresholds in the repo."
  - Show: Editor file tree showing those four folders.
- **Point 2:** "A script exits non-zero when a metric drops below its threshold."
  - Show: The CI diagram, following the no branch to PR blocked.
- **Point 3:** "Run a fast deterministic set on pull requests and the bigger judge set nightly."
  - Show: Overlay of the two tiers from the diagram.
- **Example:** "Grounded scores 0.82 against a 0.85 threshold, so the job fails."
  - Show: The Example code block, then a terminal showing exit code 1.
- **Takeaway:** "Pin the model, allow for noise, make failing evals block the merge."
  - Show: Face-to-camera with the Remember line as a text overlay.
