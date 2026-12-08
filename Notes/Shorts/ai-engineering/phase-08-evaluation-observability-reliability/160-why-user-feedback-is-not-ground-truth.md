# Why User Feedback Is Not Ground Truth

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#160)
- **Why it matters:** Thumbs up/down is useful signal but biased, sparse and sometimes wrong.

## Overview
Thumbs-up rate is easy to collect, so teams treat it as the quality score. But feedback tells you how users felt, not whether the answer was right. Optimise for it blindly and you reward pleasing answers over correct ones.

## How It Works
- **Sparse:** typically only a few percent of users ever click.
- **Biased:** the very happy and very unhappy respond most.
- **Unverifiable:** users cannot always tell if an answer is correct, and react to tone, speed and length.
- **Confounded:** a thumbs-down may come from latency, a UI bug or an unanswerable question.

## Example
Say 1,000 answers, 40 thumbs-up, 10 thumbs-down.
- The 40 may include confident wrong answers the user could not check.
- The 10 may include correct answers the user did not like.
- The other 950 said nothing, which is not approval.
- A user who rephrases three times is a stronger failure signal than either click.

## Watch Out
- Optimising for thumbs-up rate rewards flattery and over-confidence.
- Do not drop raw feedback into your eval set; have an expert verify it first.

## Key Takeaways
- Feedback measures satisfaction, not accuracy.
- Implicit signals (rephrasing, escalation, abandoning) often say more.
- Use feedback to find cases, then verify them.

## Remember
Use feedback to find cases, have experts verify them, and only then add them to your eval set.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Langfuse: user feedback loop guide](https://langfuse.com/guides/user-feedback-loop) · credit: Langfuse
