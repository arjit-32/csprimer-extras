# How Chunk Size Changes Retrieval Quality

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#84)
- **Why it matters:** Chunk size is one of the biggest levers on retrieval precision and answer completeness.

## Overview
There is no universally right chunk size. Too small and a chunk lacks context to answer; too large and the embedding blurs several topics while the prompt fills with noise. Guessing without measuring causes quiet quality problems.

## How It Works
- Small chunks: the embedding captures one specific point, so matching is precise, but surrounding context may be gone.
- Large chunks: more context per hit, but the vector averages several ideas and irrelevant text uses prompt space.
- The right size depends on content type, embedding model limits and question style.
- Common pattern: retrieve small chunks, then expand to the surrounding section in the prompt.
- Decide by testing real questions at several sizes.

## Example
A simple experiment loop (pseudo-code; you provide the retrieve and hit check):

```python
for size in [200, 500, 1000]:
    index = build_index(docs, chunk_tokens=size)
    hits = sum(expected_source(q) in retrieve(index, q.text, k=4) for q in questions)
    print(size, hits / len(questions))
```

Expected: a table of size versus hit rate. The numbers differ per dataset, so your data decides.

## Watch Out
- Larger chunks mean more tokens per prompt: higher cost and latency.
- Respect the embedding model's maximum input length.
- Re-chunking requires re-embedding all documents, so test on a sample first.
- Parent-child retrieval (match small, return larger) often gives the best of both; never copy a size from a blog without testing.

## Remember
Measure chunk size on your own questions instead of guessing.

## Script Overview
- **Hook:** "Same documents, different chunk size, completely different answers. Why?"
  - Show: Face-to-camera, then two search results side by side with different chunks.
- **Point 1:** "Small chunks match precisely but may lack context."
  - Show: Text overlay: 'Small = precise, thin'.
- **Point 2:** "Large chunks add context but blur meaning and cost more tokens."
  - Show: Text overlay: 'Large = context, noisy'.
- **Point 3:** "Test sizes on real questions, and consider matching small and returning larger."
  - Show: Text overlay: 'Parent-child retrieval'.
- **Example:** "A loop over sizes 200, 500 and 1000 prints the hit rate for each."
  - Show: Code block from Example, then a mock table of size versus hit rate.
- **Takeaway:** "Measure chunk size on your own questions instead of guessing."
  - Show: Face-to-camera with the Remember line as a text overlay.
