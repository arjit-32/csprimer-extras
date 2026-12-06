# Embeddings: The Bridge Between ML and LLM Apps

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#23)
- **Why it matters:** Embeddings let you search and compare text by meaning, and they power retrieval in enterprise AI assistants.

## Overview
Computers handle numbers, not meaning, and keyword matching misses synonyms like "vacation" and "annual leave". Embeddings convert text into lists of numbers so similar meanings land close together, like coordinates on a map with hundreds or thousands of dimensions.

## Diagram
```text
        meaning space (2-D toy)
 y ^
   |  cat *  * dog          close = similar meaning
   |
   |
   |                    * invoice          far = unrelated
   +-------------------------------> x
 text --> embedding model --> [0.1, 0.9, ...] (fixed-length vector)
```
*Real embeddings have hundreds or thousands of dimensions, not two.*

## How It Works
- An embedding model (a neural network) takes text in and outputs a fixed-length vector.
- It is trained so texts with related meaning produce nearby vectors.
- The individual numbers aren't human-readable; meaning is in relative positions.
- Embed documents once and store the vectors; embed each user query at question time.
- Closeness is measured with a similarity measure such as cosine similarity. The same idea works for images and code.

## Example
Toy 2-D vectors made by hand (real models give hundreds or thousands of dimensions):
```python
import math

emb = {"cat": [0.1, 0.9], "dog": [0.2, 0.8], "invoice": [0.9, 0.1]}
def cos(a, b):
    d = sum(x*y for x, y in zip(a, b))
    return d / (math.hypot(*a) * math.hypot(*b))
print(round(cos(emb["cat"], emb["dog"]), 2), round(cos(emb["cat"], emb["invoice"]), 2))
```
Output: `0.99 0.22`. Cat and dog are close; cat and invoice are not.

## Watch Out
- Query and documents must use the same embedding model; vectors from different models aren't comparable.
- Common mistake: swapping the embedding model without re-embedding the stored data.
- Embedding calls cost money and time; embed once, cache, and re-embed only when documents change.
- Embeddings capture rough meaning, not exact facts, so keyword search still matters.

## Remember
An embedding is a vector of meaning, and nearby vectors mean similar text.

## Script Overview
- **Hook:** "How does search find annual leave when you type vacation?"
  - Show: Face-to-camera, then a search box with both phrases.
- **Point 1:** "An embedding turns text into a vector of numbers."
  - Show: Diagram bottom line: text to vector.
- **Point 2:** "Similar meanings produce nearby vectors."
  - Show: The map diagram, circling cat and dog.
- **Point 3:** "Use the same model for stored text and queries."
  - Show: Text overlay: one model for documents and questions.
- **Example:** "Toy vectors where cat and dog score 0.99 and cat and invoice 0.22."
  - Show: Terminal running the Example code and showing the output.
- **Takeaway:** "An embedding is a vector of meaning; nearby means similar."
  - Show: Face-to-camera, Remember line as a text overlay.
