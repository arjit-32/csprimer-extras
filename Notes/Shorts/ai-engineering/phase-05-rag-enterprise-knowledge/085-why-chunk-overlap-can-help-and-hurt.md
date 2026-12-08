# Why Chunk Overlap Can Help and Hurt

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#85)
- **Why it matters:** Overlap protects ideas split at chunk boundaries but adds duplication and cost.

## Overview
If a fact straddles the boundary between two chunks, neither contains the whole fact. Overlap repeats a little text across neighbouring chunks to fix that, but too much bloats the index and returns near-duplicates.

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
- Set an overlap, commonly 10-20% of chunk size, or a few sentences.
- Each chunk starts a little before the previous one ended, so boundary facts appear whole in at least one chunk.
- Cost: more chunks, embeddings and storage.
- Side effect: top results can be near-identical neighbours that waste prompt slots.

## Example
```python
def windows(sents, size=3, overlap=1):
    return [sents[i:i+size] for i in range(0, len(sents), size - overlap)]
# windows(["A","B","C","D","E"]) -> [A,B,C] [C,D,E] [E]
```
C and E each appear in two chunks. The trailing `[E]` is an edge case real code should handle.

## Watch Out
- Merge or deduplicate adjacent retrieved chunks before building the prompt.
- Overlap does not fix chunks that are badly cut, and it matters less when you split on natural boundaries.

## Key Takeaways
- Overlap saves facts that straddle a boundary.
- It costs storage and can return near-duplicates.
- Keep it small, around 10-20%.

## Remember
Use a little overlap to protect boundaries, not a lot to hide bad chunking.
