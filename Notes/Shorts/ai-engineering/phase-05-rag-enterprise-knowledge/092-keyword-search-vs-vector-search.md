# Keyword Search vs Vector Search

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#92)
- **Why it matters:** Each method fails where the other succeeds, so you need to know both.

## Overview
Vector search finds meaning but can miss exact tokens like error code E-4012 or a product SKU. Keyword search finds exact words but misses synonyms and paraphrases. Teams that know only one get surprising failures.

## How It Works
- Keyword (lexical) search builds an inverted index: word to the list of documents containing it.
- BM25 is the common scoring: it favours rare query words and adjusts for document length.
- Vector search compares meaning vectors, so it handles synonyms and paraphrase.
- Keyword wins on exact IDs, codes, names, acronyms and legal phrases.
- Vector wins on natural-language questions and vocabulary mismatch.

## Example
```python
docs = ["Refund policy: money returned in 5 days", "Error E-4012: token expired"]
# Query "E-4012"     -> keyword finds doc 2 reliably; vectors may rank it poorly
# Query "money back" -> keyword misses doc 1 (no shared words); vectors find it
```
Each query type favours a different method, which is why hybrid search exists (#93).

## Watch Out
- Keyword search is cheap, fast and mature; vector search needs embedding cost and an index.
- Language, tokenization and stemming affect keyword quality.
- Evaluate with real queries, including ones with IDs and ones in plain language.
- Common mistake: replacing keyword search entirely with vectors, then failing on part numbers.

## Remember
Neither method is better overall; they have opposite blind spots.

## Script Overview
- **Hook:** "Search an error code and find nothing, yet 'get my money back' works. Why?"
  - Show: Terminal or search box showing E-4012 returning poor results.
- **Point 1:** "Keyword search is Ctrl+F with smart scoring, so it matches exact words."
  - Show: Text overlay: inverted index, word to documents, BM25.
- **Point 2:** "Vector search compares meaning, so synonyms and rephrasing still work."
  - Show: Text overlay: 'money back' next to 'refund policy'.
- **Point 3:** "Keywords win on IDs and names. Vectors win on natural questions."
  - Show: Two-column text overlay of where each wins.
- **Example:** "E-4012 needs keyword search. Money back needs vectors to find the refund policy."
  - Show: The code block with the two query comments highlighted.
- **Takeaway:** "Neither method is better overall; they have opposite blind spots."
  - Show: Face to camera with the line as a text overlay.
