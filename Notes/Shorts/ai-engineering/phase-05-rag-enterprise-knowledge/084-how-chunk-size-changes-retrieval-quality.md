# How Chunk Size Changes Retrieval Quality

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#84)
- **Why it matters:** Chunk size is one of the biggest levers on retrieval precision and answer completeness.

## Overview
There is no universally right chunk size. Too small and a chunk lacks the context to answer; too large and the embedding blurs several topics while the prompt fills with noise.

## How It Works
- Small chunks: one specific point per vector, so matching is precise, but surrounding context may be gone.
- Large chunks: more context per hit, but the vector averages several ideas and costs more prompt tokens.
- Studies find the best size depends on the data: short fact-style answers favour small chunks, others favour larger ones.
- A common fix is parent-child retrieval: match small chunks, then return the surrounding section.

## Example
```python
for size in [200, 500, 1000]:
    index = build_index(docs, chunk_tokens=size)
    hits = sum(expected_source(q) in retrieve(index, q.text, k=4) for q in questions)
    print(size, hits / len(questions))
```
Output is a table of size versus hit rate. The numbers differ per dataset, so your data decides.

## Watch Out
- Re-chunking means re-embedding everything, so test on a sample first, and respect the embedding model's max input length.
- Never copy a chunk size from a blog without testing it.

## Key Takeaways
- Small chunks are precise, large chunks are complete.
- The best size depends on your content and questions.
- Measure hit rate at several sizes before committing.

## Remember
Measure chunk size on your own questions instead of guessing.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Bhat et al.: "Rethinking Chunk Size for Long-Document Retrieval" (recall by chunk size across datasets)](https://arxiv.org/html/2505.21700v2) · credit: Bhat et al., arXiv
