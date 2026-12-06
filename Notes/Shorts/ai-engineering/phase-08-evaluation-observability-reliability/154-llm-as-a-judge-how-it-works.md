# LLM-as-a-Judge: How It Works

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#154)
- **Why it matters:** It scales evaluation of subjective qualities (helpfulness, groundedness, tone) that rules cannot score.

## Overview
Human review is accurate but slow and expensive, and rules cannot judge whether an answer is faithful to its sources. LLM-as-a-judge asks a second model to act as a marker with a clear mark scheme, returning a score and a reason. It is a noisy marker, so you check it against humans (see #155).

## Diagram
```text
   question + answer + context + rubric
                  |
                  v
          +---------------+
          |  judge model  |  (low temperature, one criterion)
          +---------------+
                  |
                  v
   {"faithful": false, "reason": "30 not in context"}
                  |
                  v
     aggregate scores --> compare with human labels
```
*A judge gets inputs plus a rubric and returns a structured verdict you still have to validate.*

## How It Works
- The judge sees the question, the answer, maybe the source text and a rubric, and returns structured JSON.
- **Pointwise:** score one answer against a rubric. **Pairwise:** pick the better of two, useful for comparing prompts.
- **Reference-based** compares to a gold answer; **reference-free** judges from context only.
- Known biases: favours longer answers, the first position, its own model family, and confident tone.
- Reduce bias: swap positions and average, low temperature, binary criteria, a strong model, a specific rubric with a short reason.

## Example
```python
JUDGE_PROMPT = """You grade an answer for faithfulness.
Context: {context}
Answer: {answer}
Is every claim in the answer supported by the context?
Reply as JSON: {{"faithful": true/false, "reason": "<one sentence>"}}"""

print(JUDGE_PROMPT.format(context="Leave is 25 days.", answer="Leave is 30 days."))
```
Output: the filled prompt. Sent to a judge model it should return `faithful: false`, since 30 is not in the context. One narrow question beats "rate this 1-10".

## Watch Out
- Trusting the judge without comparing to human labels.
- Silently changing the judge model or prompt breaks score comparability; version both.
- Use one criterion per judge prompt rather than one prompt grading everything.
- Judge calls cost tokens and latency, so run them on eval sets and a sample of live traffic.

## Remember
Narrow rubric, structured output, and always check the judge against human labels before you trust it.

## Script Overview
- **Hook:** "Who grades your AI? Often, another AI."
  - Show: Face-to-camera, then the judge diagram appearing top to bottom.
- **Point 1:** "Give a second model the question, answer, context and a rubric, and get a score."
  - Show: Diagram: the top two boxes, then the JSON verdict.
- **Point 2:** "The judge is a noisy marker: it favours long answers and first positions."
  - Show: Text overlay: 'longer = better?' and 'A vs B swapped'.
- **Point 3:** "Version the judge model and prompt, or every score comparison breaks."
  - Show: Overlay of two judge versions with incomparable scores.
- **Example:** "Is every claim supported by the context? Thirty days against twenty-five returns false."
  - Show: The JUDGE_PROMPT code block filled in with the leave example.
- **Takeaway:** "Narrow rubric, structured output, check against human labels."
  - Show: Face-to-camera with the Remember line as a text overlay.
