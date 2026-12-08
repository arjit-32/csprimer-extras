# Metadata Filtering in Vector Search

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#91)
- **Why it matters:** Filters limit retrieval to the right department, date, language or permission before ranking.

## Overview
Pure similarity search returns the nearest chunks from everywhere: old policy versions, other departments, other languages, documents the user cannot see. Metadata filters restrict the candidates using structured fields.

## Diagram
```text
 Query + filter {dept=HR, status=current}

 PRE-FILTER                      POST-FILTER
 filter -> subset                nearest 5 (all)
 nearest 5 of the subset         drop non-matches
   5 results                     maybe only 1 left
```
*Pre-filtering narrows candidates first; post-filtering can leave you short.*

## How It Works
- Store filterable fields (department, status, language, date) as metadata on each vector.
- Pass a filter expression with the query vector.
- Pre-filtering restricts candidates, then finds neighbours among them.
- Post-filtering finds neighbours first, then drops mismatches, so you may get fewer than k.

## Example
```python
hits = index.query(vector=embed("parental leave"), top_k=5,
                   filter={"dept": "HR", "status": "current", "lang": "en"})
```
Only current, English HR chunks compete. With post-filtering you might ask for 5 and get 1.

## Watch Out
- Behaviour and speed of filtering depend on your database, and very selective filters can hurt ANN speed or quality in some systems, so test yours.
- Filters are also a security tool, not just convenience.

## Key Takeaways
- Filters decide who is allowed to compete; similarity ranks the rest.
- Prefer pre-filtering to avoid coming up short.
- Check how your vector database implements it.

## Remember
Similarity ranks, but metadata decides who is allowed to compete.
