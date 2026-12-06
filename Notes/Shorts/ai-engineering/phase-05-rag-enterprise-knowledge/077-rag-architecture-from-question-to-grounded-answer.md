# RAG Architecture: From Question to Grounded Answer

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#77)
- **Why it matters:** Knowing the full pipeline tells you where to look when answers are wrong.

## Overview
Teams often treat RAG as a black box and blame the LLM when answers are bad. Usually the failure is earlier: bad parsing, bad chunks, or the wrong passages retrieved. A map of the pipeline makes it debuggable.

## Diagram
```text
OFFLINE
 files --> extract --> chunk --> embed --> index (+ metadata)

ONLINE
 question --> embed --> search (+ ACL filter) --> rerank
                                                    |
                                                    v
        answer + citations <-- LLM <-- prompt with top chunks
```
*Two paths: ingestion offline, retrieval and generation online.*

## How It Works
- Ingest: load files, extract text, clean it.
- Chunk: split text into passages that fit and make sense alone.
- Embed and index: turn each chunk into a vector and store with metadata (source, page, ACL).
- Retrieve: embed the question, find nearest chunks, optionally filter by permissions and rerank.
- Generate: build a prompt with the chunks, instruct the LLM to answer only from them, and return the answer with citations.

## Example
The online path in pseudo-Python:

```python
def answer(question, user):
    q_vec = embed(question)
    hits = index.search(q_vec, top_k=20, filter={"acl": user.groups})
    top = rerank(question, hits)[:4]
    prompt = build_prompt(question, top)
    return llm(prompt), [h.source for h in top]
```

Returns the answer text and the sources used. Each line is one stage; most RAG bugs live in exactly one.

## Watch Out
- Ingestion is an offline batch job; retrieval is in the request path.
- Embedding, search, reranking and the LLM call all add latency; the LLM usually dominates.
- Log what was retrieved for every answer to tell retrieval failures from generation failures.
- Do not tune the prompt when the right chunk was never retrieved.

## Remember
When a RAG answer is wrong, find which pipeline stage failed before touching the prompt.

## Script Overview
- **Hook:** "Your RAG answer is wrong. Is it the model? Probably not."
  - Show: Face-to-camera, then the diagram with the LLM box highlighted, then crossed out.
- **Point 1:** "Offline: ingest, chunk, embed and index with metadata."
  - Show: Diagram: the OFFLINE row.
- **Point 2:** "Online: embed the question, retrieve, filter, rerank, then generate with citations."
  - Show: Diagram: the ONLINE rows.
- **Point 3:** "Log retrieved chunks so you can locate the failing stage."
  - Show: Text overlay: 'Log what was retrieved'.
- **Example:** "A short function where each line is one pipeline stage."
  - Show: Code block from Example, labelling each line with its stage.
- **Takeaway:** "When a RAG answer is wrong, find which pipeline stage failed before touching the prompt."
  - Show: Face-to-camera with the Remember line as a text overlay.
