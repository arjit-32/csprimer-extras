# How to Evaluate Retrieval and RAG Answers

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#104)
- **Why it matters:** Without evaluation you cannot tell whether a change helped, so you tune by guesswork.

## Overview
RAG has many knobs: chunk size, embedding model, hybrid search, reranker, prompt. A change can improve some questions and break others. Without a fixed test set you tune by guesswork.

## How It Works
- Build an evaluation set from real questions: question, expected source chunks or documents, and a reference answer.
- Retrieval metrics: recall@k (was a correct source in the top k?) and MRR (the average of 1/rank of the first correct result).
- Answer metrics: faithfulness (supported by retrieved context?), correctness against the reference, completeness.
- Include unanswerable and permission-restricted questions.
- Answers are often scored by humans or an LLM judge; calibrate any LLM judge against human labels.

## Example
```python
def evaluate(cases, k=5):
    hits, rr = 0, 0
    for q, expected in cases:
        ids = [h.doc for h in search(q, k)]
        if expected in ids:
            hits += 1
            rr += 1 / (ids.index(expected) + 1)
    n = len(cases)
    return {"recall@k": hits / n, "mrr": rr / n}
```
With two cases, where the right doc is 2nd for one and missing for the other: recall@k is 0.5 and MRR is (1/2 + 0) / 2 = 0.25.

## Watch Out
- Start with 30-100 real questions; a small honest set beats a big synthetic one.
- Evaluate retrieval and generation separately to locate failures.
- Run the suite in CI and before releases; add every production failure as a regression test.
- Common mistake: judging quality by trying three questions by hand.

## Remember
Tuning without evaluation is guessing, so measure retrieval and answers separately.

## Script Overview
- **Hook:** "You changed the chunk size and the demo looked better. But was it?"
  - Show: Face to camera, then a text overlay: 3 questions tried by hand.
- **Point 1:** "Many knobs interact, so a fixed test set shows what actually improved."
  - Show: Text overlay listing chunk size, embeddings, reranker, prompt.
- **Point 2:** "Measure retrieval with recall at k and MRR."
  - Show: The evaluate() code block.
- **Point 3:** "Measure answers for faithfulness, correctness and completeness, including unanswerable questions."
  - Show: Text overlay of the three answer metrics.
- **Example:** "Right doc second in one case and missing in the other gives recall 0.5 and MRR 0.25."
  - Show: The worked numbers as a text overlay under the code.
- **Takeaway:** "Tuning without evaluation is guessing, so measure retrieval and answers separately."
  - Show: Face to camera with the line as a text overlay.
