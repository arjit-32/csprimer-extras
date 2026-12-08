# Why Chunk Overlap Can Help — and Hurt

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#85)
- **Why it matters:** Overlap protects ideas split at chunk boundaries but adds duplication and cost.

## Overview
If a fact straddles the boundary between two chunks, neither contains the whole fact. Overlap repeats a bit of text across neighbouring chunks to reduce this, but too much bloats the index and returns near-duplicate results.

## Diagram
```text
sentences:  A  B  C  D  E

chunk 1:   [A  B  C]
chunk 2:         [C  D  E]      <-- C shared (overlap = 1)
chunk 3:               [E]

A fact spanning C and D stays whole in chunk 2.
```
*Overlap repeats a little text so boundary facts survive the split.*

## How It Works
- Set an overlap, such as 10-20% of chunk size, or a few sentences.
- Each new chunk starts a little before the previous one ended.
- A fact near a boundary now appears whole in at least one chunk.
- Cost: more chunks, embeddings and storage.
- Side effect: top results may be near-identical neighbours, wasting prompt slots.

## Example
```python
def windows(sents, size=3, overlap=1):
    step = size - overlap
    return [sents[i:i+size] for i in range(0, len(sents), step)]

print(windows(["A","B","C","D","E"]))
# [['A','B','C'], ['C','D','E'], ['E']]
```

Sentences C and E each appear in two chunks. The trailing `['E']` is an edge case real code should handle.

## Watch Out
- Overlap is cheap insurance for fixed-size chunking; less needed when splitting on natural boundaries.
- Deduplicate or merge adjacent retrieved chunks before building the prompt.
- Overlap multiplies storage and embedding cost, and does not fix chunks that are too small or badly cut.
- Very large overlap makes half the index duplicates.

## Remember
Use a little overlap to protect boundaries, not a lot to hide bad chunking.

## Script Overview
- **Hook:** "The answer you need was cut in half across two chunks."
  - Show: Face-to-camera, then the diagram with C and D highlighted.
- **Point 1:** "Overlap repeats a little text so boundary facts stay whole."
  - Show: Diagram: the shared C between chunks 1 and 2.
- **Point 2:** "The cost is more chunks, more embeddings and near-duplicate results."
  - Show: Text overlay: 'More storage + duplicates'.
- **Point 3:** "Keep it small, around 10 to 20 percent, and merge adjacent hits before prompting."
  - Show: Text overlay: '10-20%, merge neighbours'.
- **Example:** "Windows of three sentences with one sentence overlapping."
  - Show: Code block from Example and the printed windows.
- **Takeaway:** "Use a little overlap to protect boundaries, not a lot to hide bad chunking."
  - Show: Face-to-camera with the Remember line as a text overlay.
