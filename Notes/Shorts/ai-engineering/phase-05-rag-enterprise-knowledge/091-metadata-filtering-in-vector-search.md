# Metadata Filtering in Vector Search

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#91)
- **Why it matters:** Filters limit retrieval to the right department, date, language or permission before ranking.

## Overview
Pure similarity search returns the nearest chunks from everywhere: old policy versions, other departments, other languages, documents the user cannot see. Metadata filters restrict the candidate set using structured fields before ranking.

## Diagram
```text
 Query + filter {dept=HR, status=current}

 PRE-FILTER                      POST-FILTER
 +------------------+            +------------------+
 | filter -> subset |            | nearest 5 (all)  |
 +--------+---------+            +--------+---------+
          v                               v
 +------------------+            +------------------+
 | nearest 5 of     |            | drop non-matches |
 | the subset       |            +--------+---------+
 +------------------+                     v
   5 results                        maybe only 1 left
```
*Pre-filtering narrows the candidates first; post-filtering can leave you short.*

## How It Works
- Store filterable fields (department, status, language, date) as metadata on each vector.
- At query time, pass a filter expression along with the query vector.
- Pre-filtering restricts candidates first, then finds nearest neighbours among them.
- Post-filtering finds the nearest first, then drops non-matching results, so you may get fewer than k.
- Behaviour and performance depend on your vector database; check how it implements filtering.

## Example
```python
hits = index.query(
    vector=embed("parental leave"),
    top_k=5,
    filter={"dept": "HR", "status": "current", "lang": "en"},
)
```
Only current, English, HR chunks are eligible. With post-filtering you might ask for 5 and get 1, because the other 4 nearest hits were dropped afterwards.

## Watch Out
- Index the fields you filter on; heavy or high-cardinality filters can cost more.
- Highly selective filters can hurt ANN quality or speed in some systems; test yours.
- Filters are also for security, not only convenience (see #101).
- Common mistake: relying on post-filtering and receiving too few results.

## Remember
Similarity ranks, but metadata decides who is allowed to compete.

## Script Overview
- **Hook:** "Your AI quoted a 2019 policy from the wrong country, though the right one existed."
  - Show: Face to camera, then a text overlay: "2019 / wrong country".
- **Point 1:** "Similarity search returns the nearest chunks from everywhere, eligible or not."
  - Show: Text overlay listing old versions, other departments, other languages.
- **Point 2:** "Metadata filters limit candidates to current, this department, this language."
  - Show: Highlight the filter dict in the Example code block.
- **Point 3:** "Pre-filter narrows first. Post-filter drops afterwards and can leave too few results."
  - Show: The Diagram, pointing at both columns.
- **Example:** "Querying parental leave with HR, current, English filters returns only eligible chunks."
  - Show: The Python code block, with the filter line highlighted.
- **Takeaway:** "Similarity ranks, but metadata decides who is allowed to compete."
  - Show: Face to camera with the line as a text overlay.
