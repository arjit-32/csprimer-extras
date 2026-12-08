# LLM-as-a-Judge: How It Works

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#154)
- **Why it matters:** It scales evaluation of subjective qualities (helpfulness, groundedness, tone) that rules cannot score.

## Overview
Humans are accurate but slow, and rules cannot tell whether an answer is faithful to its sources. LLM-as-a-judge asks a second model to act as a marker with a clear rubric, returning a verdict and a reason. It is a noisy marker, so you check it against humans.

## Diagram
```text
question + answer + context + rubric
              |
        [ judge model ]  (low temperature, one criterion)
              |
{"faithful": false, "reason": "30 not in context"}
              |
aggregate scores --> compare with human labels
```
*A judge gets inputs plus a rubric and returns a structured verdict you still have to validate.*

## How It Works
- **Pointwise** scores one answer against a rubric; **pairwise** picks the better of two, handy for comparing prompts.
- Known biases: longer answers, first position, its own model family, confident tone.
- Reduce bias: swap positions and average, low temperature, binary criteria, one criterion per prompt.

## Example
```python
JUDGE_PROMPT = """You grade an answer for faithfulness.
Context: {context}
Answer: {answer}
Is every claim in the answer supported by the context?
Reply as JSON: {{"faithful": true/false, "reason": "<one sentence>"}}"""
```
- With context "Leave is 25 days." and answer "Leave is 30 days.", a good judge returns `faithful: false`. One narrow question beats "rate this 1-10".

## Watch Out
- Trusting the judge without comparing it to human labels.
- Silently changing the judge model or prompt breaks score comparisons, so version both.

## Key Takeaways
- A judge scores what rules cannot, using a rubric and structured output.
- Judges have biases, so keep criteria narrow and binary.
- Validate the judge against humans before trusting it.

## Remember
Narrow rubric, structured output, and always check the judge against human labels.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Survey: LLMs-as-Judges, evaluation methods incl. pointwise and pairwise (arXiv)](https://arxiv.org/pdf/2412.05579) · credit: authors of arXiv 2412.05579
