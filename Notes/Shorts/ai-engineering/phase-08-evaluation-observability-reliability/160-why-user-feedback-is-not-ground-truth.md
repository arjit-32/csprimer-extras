# Why User Feedback Is Not Ground Truth

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#160)
- **Why it matters:** Thumbs up/down is useful signal but biased, sparse and sometimes wrong.

## Overview
Teams often treat thumbs-up rate as the quality score because it is easy to collect. But feedback tells you how users felt, not whether the answer was right. Used blindly, it steers the system towards pleasing answers rather than correct ones.

## How It Works
- **Sparse:** most users never click, so the data is a small sample.
- **Biased:** very happy and very unhappy users respond most (selection bias).
- **Noisy:** users cannot always verify correctness, and react to tone, speed and length.
- **Confounded:** a thumbs-down may come from latency, a UI issue or an unanswerable question, not the model.
- Implicit signals (copying the answer, rephrasing, escalating, abandoning) are often more informative but still need interpretation.

## Example
- Thumbs-up on a wrong answer the user could not verify: satisfaction is not accuracy.
- Thumbs-down on a correct answer the user did not like: not a model error.
- No click, the most common case: silence is not approval.
- User rephrases three times: a real struggle worth reviewing.

## Watch Out
- Optimising directly for thumbs-up rate can reward flattery and over-confidence.
- Saving raw feedback into your eval dataset without expert verification.
- Collect feedback with context (trace ID, prompt version, retrieved sources) and a reason picker (wrong, outdated, unhelpful, slow).
- Sample both positive and negative feedback for expert review.

## Remember
Use feedback to find cases, have experts verify them, and only then add them to your eval set.

## Script Overview
- **Hook:** "Ninety percent thumbs-up. So the AI is ninety percent right? Not necessarily."
  - Show: Face-to-camera with a text overlay '90% thumbs-up'.
- **Point 1:** "Feedback is sparse, biased and subjective, and users cannot always verify correctness."
  - Show: Overlay list: sparse, biased, noisy, confounded.
- **Point 2:** "A thumbs-down may be latency or UI, not the model."
  - Show: Text overlay: thumbs-down on a correct but slow answer.
- **Point 3:** "Rephrasing or escalating often says more than a click."
  - Show: Overlay: 'asked the same thing three times'.
- **Example:** "A thumbs-up on a confident wrong answer, and a thumbs-down on a correct one."
  - Show: The four-bullet example list on screen, one case highlighted at a time.
- **Takeaway:** "Use feedback to find cases, experts to verify, then add to the eval set."
  - Show: Face-to-camera with the Remember line as a text overlay.
