# How to Make an AI Say "I Don't Know"

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#96)
- **Why it matters:** A system that always answers will sometimes confidently answer wrongly; abstaining is a feature.

## Overview
LLMs are built to produce fluent text, so weak or unrelated passages can still produce an answer that sounds right. Without abstention, users cannot tell good answers from guesses.

## Diagram
```text
 question --> retrieve top k --> score >= threshold?
                                   |yes          |no
                                   v             v
                               call LLM    "I couldn't find this"
                                           + next step (no LLM call)
```
*A retrieval score gate decides whether the LLM is called at all.*

## How It Works
- If no result passes a relevance threshold, skip the LLM and say nothing relevant was found.
- Also instruct the model to refuse, with fixed wording, when the passages do not contain the answer.
- Offer a next step: rephrase, contact a team, or see related documents.
- Test with unanswerable questions to confirm it abstains.

## Example
```python
hits = search(q, k=5)
if not hits or hits[0].score < 0.35:      # threshold tuned on your data
    return "I couldn't find this in the available documents."
return llm(build_prompt(q, hits))
```
0.35 is only an example; scores differ by model, so tune it on real questions.

## Watch Out
- Too strict refuses answerable questions; too loose lets bad answers through.
- Log abstentions, because clusters of them reveal missing documents.

## Key Takeaways
- Gate the LLM on retrieval quality.
- Tune thresholds per model on real questions.
- Abstaining also saves LLM cost.

## Remember
A trustworthy assistant knows when to stay silent.
