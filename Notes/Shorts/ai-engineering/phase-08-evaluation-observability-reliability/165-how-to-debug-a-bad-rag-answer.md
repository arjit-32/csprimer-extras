# How to Debug a Bad RAG Answer

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#165)
- **Why it matters:** A systematic checklist turns "the AI is wrong" into a specific, fixable cause.

## Overview
Without a method people tweak the prompt at random, fixing one case and breaking others. The failure is nearly always in one identifiable stage. Debug in pipeline order, upstream first: a bad ingredient cannot be fixed by a better recipe.

## Diagram
```text
corpus --> chunking --> retrieval --> context --> prompt --> answer
  |           |            |            |          |         |
  v           v            v            v          v         v
 is the    fact split?  right chunk   truncated?  clear     follows
 answer                 in top k?     duplicated? rules?    context?
 there?

Debug left to right; stop at the first stage that fails.
```
*Check upstream stages first: a bad ingredient cannot be fixed by a better recipe.*

## How It Works
Pipeline: corpus, chunking, retrieval, context building, prompt, generation, post-processing. Open the trace and ask, in order:
- **Is the answer in the corpus?** Missing, outdated or unindexed documents are an ingestion issue.
- **Was it chunked sensibly?** The fact may be split across chunks or lose its heading or table context.
- **Was the right chunk retrieved?** Check top k and rank; if not, look at embeddings, query wording, hybrid search, filters, permissions, reranking.
- **Did context reach the prompt intact?** Look for truncation, ordering, duplicates; text in the middle of long context can be ignored.
- **Did the model follow good context?** Then check instructions, conflicting sources, model choice, and output post-processing.
- Fix, then add the case as a regression test (#161).

## Example
- Doc not in index: ingestion gap, re-index and check the pipeline.
- Answer sentence split across chunks: chunking, use overlap or structure-aware chunking.
- Right doc ranked 14th with k = 5: retrieval, try hybrid search, rerank or larger k.
- Right chunk in prompt but ignored: generation, stricter prompt and fewer distractors.
- Two chunks contradict: data quality, resolve or version sources.

## Watch Out
- Jumping straight to the prompt.
- Forgetting that the corpus may simply be wrong or stale.
- Check permission filters: the right document may be hidden from this user by design.
- The trace must show retrieved chunks with scores and the final prompt, or this is impossible.

## Remember
A better prompt cannot fix missing context, so check the corpus, retrieval and prompt contents first.

## Script Overview
- **Hook:** "Your RAG bot is wrong. Please do not touch the prompt yet."
  - Show: Face-to-camera, hand raised, then a text overlay 'step away from the prompt'.
- **Point 1:** "Debug upstream first: corpus, chunking, retrieval, context, then the prompt."
  - Show: The pipeline diagram, left to right.
- **Point 2:** "Check whether the answer exists, was chunked well, and ranked in the top k."
  - Show: Diagram: first three columns highlighted.
- **Point 3:** "Confirm the context reached the prompt intact before blaming the model."
  - Show: Diagram: context column, with truncated text overlay.
- **Example:** "A right document ranked fourteenth with k of five is a retrieval problem, not a prompt problem."
  - Show: Text overlay of the ranked list with the document at rank 14 and a cut-off line at 5.
- **Takeaway:** "A better prompt cannot fix missing context."
  - Show: Face-to-camera with the Remember line as a text overlay.
