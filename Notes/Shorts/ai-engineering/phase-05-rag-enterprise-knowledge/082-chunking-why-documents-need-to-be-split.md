# Chunking: Why Documents Need to Be Split

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#82)
- **Why it matters:** The chunk is the unit of retrieval, so how you split decides what the model can ever see.

## Overview
A 200-page manual is too large and costly to send per question, and one embedding for a whole book blurs every topic into a vague average. So you split documents and retrieve only the relevant pieces.

## Diagram
```text
 200-page manual
 | ch1 | ch2 | ch3 | ...
        | split at headings and paragraphs
        v
 [chunk 1] [chunk 2] [chunk 3] ...  + doc, page, section
        | embed each chunk
        v
 one vector per chunk --> search returns only relevant ones
```
*The chunk is the unit that retrieval returns.*

## How It Works
- Take clean text with structure (headings, pages).
- Split to a target size, preferring natural boundaries: headings, paragraphs, sentences.
- Attach metadata: document, page, section title.
- Embed each chunk separately and store it.

## Example
```python
def chunk(text, max_chars=800):
    out, cur = [], ""
    for para in text.split("\n\n"):
        if len(cur) + len(para) > max_chars and cur:
            out.append(cur.strip()); cur = ""
        cur += para + "\n\n"
    return out + ([cur.strip()] if cur.strip() else [])
```
- 3000 characters of short paragraphs gives about four chunks of whole paragraphs.

## Watch Out
- Chunks must fit your embedding model's input limit; too small loses context, too large dilutes meaning.
- Changing chunking means re-embedding everything, so evaluate by looking at retrieved results.

## Key Takeaways
- You retrieve chunks, not documents.
- Split on natural boundaries, not arbitrary positions.
- Attach metadata to every chunk.

## Remember
The chunk is what retrieval returns, so split where ideas split.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Microsoft Learn: RAG chunking phase](https://learn.microsoft.com/en-nz/azure/architecture/ai-ml/guide/rag/rag-chunking-phase) · credit: Microsoft Learn
