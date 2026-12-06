# What Are Precision@k, Recall@k and MRR?

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#157)
- **Why it matters:** These are the standard numbers for judging whether search/retrieval returns the right documents.

## Overview
"The search seems good" is not a measurement. Retrieval returns a ranked list of k chunks, some relevant according to your labels, and each metric answers a different question. You need them to compare chunk sizes, embedding models or hybrid search, and using the wrong one misleads.

## Diagram
```text
rank:       1     2     3     4     5
result:   [ .  ] [ R  ] [ .  ] [ R  ] [ .  ]     R = relevant

precision@5 = 2 / 5 = 0.4    (how clean is the list?)
recall@5    = 2 / 2 = 1.0    (did I find everything?)
rr          = 1 / 2 = 0.5    (first R is at rank 2)

MRR = average of rr over all queries
```
*One ranked list, three metrics, three different questions.*

## How It Works
Worked case: k = 5, 2 relevant chunks exist, results by rank are irrelevant, relevant, irrelevant, relevant, irrelevant.
- **Precision@k** = relevant in top k / k = 2/5 = 0.4 (of what I returned, how much was useful?)
- **Recall@k** = relevant in top k / total relevant = 2/2 = 1.0 (of everything useful, how much did I find?)
- **Reciprocal rank** = 1 / rank of first relevant = 1/2 = 0.5. **MRR** is its average over all queries; higher is better, max 1.
- For RAG, recall@k matters most because the generator can only use what was retrieved; precision@k matters for noise and token cost.

## Example
```python
results = [0, 1, 0, 1, 0]   # 1 = relevant, by rank
total_relevant = 2

p = sum(results) / len(results)
r = sum(results) / total_relevant
rr = 1 / (results.index(1) + 1)
print(p, r, rr)
```
Output: `0.4 1.0 0.5`. Compute per query, then average across your dataset.

## Watch Out
- Needs labelled relevant chunks per question (see #152); reporting on a handful of queries is unreliable.
- Marking only one chunk relevant when several would answer unfairly lowers scores.
- Choose k to match what you really pass to the model (e.g. top 5).
- Good retrieval metrics do not guarantee good answers, so also run generation evals.

## Remember
Precision is clean, recall is complete, MRR is early: pick the one that matches your failure.

## Script Overview
- **Hook:** "Three metrics, three different questions about your search."
  - Show: Face-to-camera, then the ranked-list diagram with the five slots.
- **Point 1:** "Precision at k: of what I returned, how much was useful?"
  - Show: Diagram: circle the two R slots over the five total.
- **Point 2:** "Recall at k: of everything useful, how much did I find?"
  - Show: Diagram: both relevant chunks found, so 1.0.
- **Point 3:** "MRR: how high was the first useful result?"
  - Show: Diagram: arrow to rank 2, then one over two.
- **Example:** "With k of 5 and relevant chunks at ranks 2 and 4: precision 0.4, recall 1.0, rr 0.5."
  - Show: The Example code block and its printed output, 0.4 1.0 0.5.
- **Takeaway:** "Precision is clean, recall is complete, MRR is early."
  - Show: Face-to-camera with the Remember line as a text overlay.
