# RAG Architecture: From Question to Grounded Answer

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#77)
- **Why it matters:** Knowing the full pipeline tells you where to look when answers are wrong.

## Overview
Teams often blame the LLM when RAG answers are bad, but the failure is usually earlier: bad parsing, bad chunks, or the wrong passages retrieved. A map of the pipeline makes it debuggable.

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
- Ingest: extract text, chunk it, embed each chunk, store with metadata (source, page, permissions).
- Retrieve: embed the question, find nearest chunks, filter by permissions, rerank.
- Generate: put the top chunks in a prompt, tell the LLM to answer only from them, return citations.
- Log what was retrieved for every answer.

## Example
```python
def answer(question, user):
    hits = index.search(embed(question), top_k=20, filter={"acl": user.groups})
    top = rerank(question, hits)[:4]
    return llm(build_prompt(question, top)), [h.source for h in top]
```
Each line is one stage, and most RAG bugs live in exactly one.

## Watch Out
- Do not tune the prompt when the right chunk was never retrieved; check the logged chunks first.
- The LLM call usually dominates latency, but embedding, search and reranking all add up.

## Key Takeaways
- RAG is two paths: offline ingestion and online retrieval plus generation.
- Wrong answers usually come from a failed early stage, not the LLM.
- Logging retrieved chunks separates retrieval failures from generation failures.

## Remember
When a RAG answer is wrong, find which pipeline stage failed before touching the prompt.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [IBM RAG Cookbook: RAG architecture (data pipeline and generation pipeline)](https://www.ibm.com/think/architectures/rag-cookbook/architecture) · credit: IBM
- [NVIDIA RAG 101: RAG pipeline overview](https://developer.nvidia.com/blog/rag-101-demystifying-retrieval-augmented-generation-pipelines) · credit: NVIDIA
