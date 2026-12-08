# What Are Precision@k, Recall@k and MRR?

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#157)
- **Why it matters:** These are the standard numbers for judging whether search/retrieval returns the right documents.

## Overview
Retrieval returns a ranked list of k chunks, some relevant according to your labels. Each metric answers a different question, and you need them to compare chunk sizes, embedding models or hybrid search.

## Diagram
```text
rank:     1     2     3     4     5
result: [ . ] [ R ] [ . ] [ R ] [ . ]    R = relevant (2 exist)

precision@5 = 2/5 = 0.4   (how clean is the list?)
recall@5    = 2/2 = 1.0   (did I find everything?)
rr          = 1/2 = 0.5   (first R at rank 2); MRR = mean of rr over queries
```

## How It Works
- **Precision@k** = relevant in top k / k.
- **Recall@k** = relevant in top k / total relevant.
- **MRR** = average of 1 / rank of the first relevant result; it rewards early hits.
- For RAG, recall@k matters most (the generator can only use what was retrieved); precision@k tracks noise and token cost.

## Example
```python
results = [0, 1, 0, 1, 0]   # 1 = relevant, by rank
p = sum(results) / len(results)          # 0.4
r = sum(results) / 2                     # 1.0 (2 relevant exist)
rr = 1 / (results.index(1) + 1)          # 0.5
```
- Compute per query, then average across the dataset.

## Watch Out
- You need labelled relevant chunks per question, and enough queries to be reliable.
- Good retrieval numbers do not guarantee good answers, so also evaluate generation.

## Key Takeaways
- Precision is clean, recall is complete, MRR is early.
- Pick k to match what you actually pass to the model.
- For RAG, watch recall@k first.

## Remember
Precision is clean, recall is complete, MRR is early: pick the one that matches your failure.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Weaviate: retrieval evaluation metrics explained](https://weaviate.io/blog/retrieval-evaluation-metrics) · credit: Weaviate
- [Pinecone: offline evaluation of search metrics](https://www.pinecone.io/learn/offline-evaluation) · credit: Pinecone
