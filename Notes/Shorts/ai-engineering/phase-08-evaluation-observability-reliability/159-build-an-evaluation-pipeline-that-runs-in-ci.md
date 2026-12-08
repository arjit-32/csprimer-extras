# Build an Evaluation Pipeline That Runs in CI

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#159)
- **Why it matters:** Evaluations only protect you if they run automatically on every change.

## Overview
Manual eval runs get skipped when people are busy, and regressions ship. Put evaluation in CI like unit tests: a script scores the pipeline against thresholds, and a non-zero exit blocks the merge.

## Diagram
```text
git push --> CI job --> run pipeline on dataset, score
                              |
              metric >= threshold? --yes--> green, save results
                              |
                             no --> exit 1 --> PR blocked
PR: small smoke set + deterministic checks.  Nightly: big judge set.
```

## How It Works
- Keep datasets, prompts, scorer code and thresholds in the repo.
- Tier it: a small, fast smoke set on every PR; the larger judge-based set nightly or before release.
- Save results as an artifact or PR comment so reviewers see which cases changed.
- Control cost and flakiness: low temperature, cache unchanged calls, a small tolerance band.

## Example
```python
import sys
scores = {"valid_json": 1.0, "grounded": 0.82}       # from your eval run
THRESHOLDS = {"valid_json": 0.99, "grounded": 0.85}
failed = {m: s for m, s in scores.items() if s < THRESHOLDS[m]}
sys.exit(1 if failed else 0)   # failed = {'grounded': 0.82}, CI goes red
```

## Watch Out
- Thresholds so tight that normal noise fails builds teach people to ignore the job.
- Pin the model version, or scores shift with no code change.

## Key Takeaways
- Evals belong in CI, not on someone's to-do list.
- Thresholds in the repo, exit code decides the merge.
- Fast smoke set on PRs, big set nightly.

## Remember
Pin your model version, allow for noise, and make failing evals block the merge.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Braintrust: LLM eval pipeline with GitHub Actions](https://www.braintrust.dev/articles/llm-eval-pipeline-github-actions) · credit: Braintrust
- [Arize: how to add LLM evaluations to CI/CD pipelines](https://arize.com/blog/how-to-add-llm-evaluations-to-ci-cd-pipelines) · credit: Arize
