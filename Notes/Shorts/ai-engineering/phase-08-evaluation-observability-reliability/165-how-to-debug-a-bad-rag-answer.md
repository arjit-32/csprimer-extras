# How to Debug a Bad RAG Answer

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#165)
- **Why it matters:** A systematic checklist turns "the AI is wrong" into a specific, fixable cause.

## Overview
Without a method people tweak the prompt at random, fixing one case and breaking others. The failure is nearly always in one stage, so debug in pipeline order, upstream first: a bad ingredient cannot be fixed by a better recipe.

## Diagram
```text
corpus --> chunking --> retrieval --> context --> prompt --> answer
 answer    fact split?  right chunk   truncated?  clear      follows
 there?                 in top k?     duplicated? rules?     context?
Debug left to right; stop at the first stage that fails.
```

## How It Works
Open the trace and ask, in order:
- **Is the answer in the corpus?** Missing or stale documents are an ingestion issue.
- **Was it chunked sensibly?** The fact may be split across chunks.
- **Was the right chunk retrieved?** Check top k and rank, filters and permissions.
- **Did it reach the prompt intact?** Look for truncation and duplicates. Then check the model followed good context.

## Example
- Doc not in index: re-index.
- Fact split across chunks: add overlap or structure-aware chunking.
- Right doc ranked 14th with k = 5: hybrid search, rerank or larger k.
- Right chunk in prompt but ignored: stricter prompt, fewer distractors.

## Watch Out
- Jumping straight to the prompt.
- The trace must show retrieved chunks with scores and the final prompt, or this is impossible.

## Key Takeaways
- Debug upstream first: corpus, chunks, retrieval, context, then prompt.
- Stop at the first stage that fails.
- Turn the fixed case into a regression test.

## Remember
A better prompt cannot fix missing context, so check the corpus, retrieval and prompt contents first.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [LlamaIndex: RAG failure mode checklist](https://developers.llamaindex.ai/python/framework/optimizing/rag_failure_mode_checklist/) · credit: LlamaIndex
- [Databricks: how to debug retrieval quality](https://learn.microsoft.com/en-us/azure/databricks/ai-cookbook/implementation/step-5-debug-retrieval-quality) · credit: Databricks / Microsoft Learn
