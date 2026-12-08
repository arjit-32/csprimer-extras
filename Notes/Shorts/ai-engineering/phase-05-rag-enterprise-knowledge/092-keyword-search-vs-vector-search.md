# Keyword Search vs Vector Search

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#92)
- **Why it matters:** Each method fails where the other succeeds, so you need to know both.

## Overview
Vector search finds meaning but can miss exact tokens like error code E-4012 or a SKU. Keyword search finds exact words but misses synonyms and paraphrases.

## How It Works
- Keyword (lexical) search builds an inverted index: word to the documents containing it.
- BM25 is the common scoring: it favours rare query words and adjusts for document length.
- Vector search compares meaning vectors, so it handles synonyms and paraphrase.
- Keyword wins on IDs, codes, names and acronyms; vector wins on natural-language questions.

## Example
```python
docs = ["Refund policy: money returned in 5 days", "Error E-4012: token expired"]
# Query "E-4012"     -> keyword finds doc 2; vectors may rank it poorly
# Query "money back" -> keyword misses doc 1 (no shared words); vectors find it
```
Each query favours a different method.

## Watch Out
- Keyword search is cheap, fast and mature; replacing it entirely with vectors is a common mistake that fails on part numbers.
- Evaluate with real queries, both IDs and plain language.

## Key Takeaways
- Keyword search matches words; vector search matches meaning.
- They have opposite blind spots.
- Test both kinds of query before choosing.

## Remember
Neither method is better overall; they have opposite blind spots.
