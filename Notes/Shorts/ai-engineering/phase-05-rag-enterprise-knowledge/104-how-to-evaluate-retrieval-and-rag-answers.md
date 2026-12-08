# How to Evaluate Retrieval and RAG Answers

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#104)
- **Why it matters:** Without evaluation you cannot tell whether a change helped, so you tune by guesswork.

## Overview
RAG has many knobs: chunk size, embedding model, hybrid search, reranker, prompt. A change can fix some questions and break others, so you need a fixed test set.

## How It Works
- Build a set of real questions with expected source documents and a reference answer.
- Retrieval metrics: recall@k (was a correct source in the top k?) and MRR (average of 1/rank of the first correct result).
- Answer metrics: faithfulness to the context, correctness, completeness; calibrate any LLM judge against human labels.
- Include unanswerable and permission-restricted questions.

## Example
```python
def evaluate(cases, k=5):
    hits = rr = 0
    for q, expected in cases:
        ids = [h.doc for h in search(q, k)]
        if expected in ids:
            hits += 1
            rr += 1 / (ids.index(expected) + 1)
    return {"recall@k": hits / len(cases), "mrr": rr / len(cases)}
```
Two cases, right doc 2nd for one and missing for the other: recall@k is 0.5, MRR is (1/2 + 0) / 2 = 0.25.

## Watch Out
- Start with 30-100 real questions; a small honest set beats a big synthetic one.
- Score retrieval and generation separately to locate failures, and add every production failure as a regression test.

## Key Takeaways
- Measure retrieval (recall@k, MRR) and answers separately.
- Use real questions, including unanswerable ones.
- Run the suite on every change.

## Remember
Tuning without evaluation is guessing, so measure retrieval and answers separately.
