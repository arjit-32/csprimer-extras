# How to Make an AI Say "I Don't Know"

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#96)
- **Why it matters:** A system that always answers will sometimes confidently answer wrongly; abstaining is a feature.

## Overview
LLMs are built to produce fluent text. If retrieval returns weak or unrelated passages, the model may still write an answer that sounds right. Without abstention, users cannot tell good answers from guesses.

## Diagram
```text
 question
    |
    v
 +----------------+
 | retrieve top k |
 +-------+--------+
         v
   score >= threshold?
     |            |
    yes           no
     v            v
 +---------+  +------------------------------+
 | call LLM|  | "I couldn't find this" +     |
 +---------+  | suggest next step (no LLM)   |
              +------------------------------+
```
*A retrieval score gate decides whether the LLM is called at all.*

## How It Works
- Check retrieval first: if no result passes a relevance score threshold, skip the LLM and say nothing relevant was found.
- Instruct the model to refuse, with fixed wording, when passages do not contain the answer.
- Optionally ask the model whether the context fully answers; treat it as an extra signal, not proof.
- Offer a next step: rephrase, contact a team, or see related documents.
- Evaluate with unanswerable questions to confirm it abstains.

## Example
```python
hits = search(q, k=5)
if not hits or hits[0].score < 0.35:      # threshold tuned on your data
    return "I couldn't find this in the available documents."
return llm(build_prompt(q, hits))
```
Below the threshold, the LLM is never called. 0.35 is only an example; scores differ by model, so tune it on real questions.

## Watch Out
- Thresholds must be tuned per embedding model and reranker; do not copy numbers.
- Too strict refuses answerable questions; too loose allows bad answers.
- Skipping the LLM on empty retrieval also saves cost.
- Log abstentions: clusters of them reveal missing documents.
- Common mistake: never testing questions the documents cannot answer.

## Remember
A trustworthy assistant knows when to stay silent.

## Script Overview
- **Hook:** "The scariest AI answer is a wrong one that sounds completely sure."
  - Show: Face to camera, then a text overlay of a confident wrong answer.
- **Point 1:** "Models write fluent text even from weak or unrelated passages."
  - Show: Text overlay: weak passages in, confident answer out.
- **Point 2:** "Check the retrieval score first. Below threshold, skip the model and say so."
  - Show: The Diagram's decision branch.
- **Point 3:** "Also instruct the model to say it does not know, with fixed wording."
  - Show: Text overlay of the refusal sentence.
- **Example:** "A policy that is not in your documents gets 'found nothing' and a suggested contact."
  - Show: The Python code block, highlighting the threshold line.
- **Takeaway:** "A trustworthy assistant knows when to stay silent."
  - Show: Face to camera with the line as a text overlay.
