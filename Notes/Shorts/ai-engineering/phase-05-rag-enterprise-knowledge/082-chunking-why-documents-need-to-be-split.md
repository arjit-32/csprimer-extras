# Chunking: Why Documents Need to Be Split

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#82)
- **Why it matters:** The chunk is the unit of retrieval, so how you split decides what the model can ever see.

## Overview
A 200-page manual cannot be fed to the model per question: it is too large, too costly and mostly irrelevant. One embedding for a whole book would also blur every topic into a vague average. So you split documents and retrieve only relevant pieces.

## Diagram
```text
 200-page manual
 +------------------------------------------+
 | ch1 | ch2 | ch3 | ...                    |
 +------------------------------------------+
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
- Split into pieces of a target size in tokens or characters, preferring natural boundaries: paragraphs, sentences, headings.
- Attach metadata: document, page, section title.
- Embed each chunk separately and store it.

## Example
A naive paragraph splitter with a size limit:

```python
def chunk(text, max_chars=800):
    out, cur = [], ""
    for para in text.split("\n\n"):
        if len(cur) + len(para) > max_chars and cur:
            out.append(cur.strip()); cur = ""
        cur += para + "\n\n"
    if cur.strip(): out.append(cur.strip())
    return out
```

3000 characters of short paragraphs gives roughly four chunks of whole paragraphs. A paragraph over the limit stays one oversized chunk here; real splitters handle that.

## Watch Out
- Chunks must fit your embedding model's input limit.
- Too small loses context; too large dilutes meaning and wastes prompt tokens.
- Changing chunking means re-embedding everything, so choose deliberately and evaluate by looking at retrieved results.
- Do not cut mid-sentence or split a table from its header.

## Remember
The chunk is what retrieval returns, so split where ideas split.

## Script Overview
- **Hook:** "You cannot feed a 200-page manual to the model on every question. What do you do?"
  - Show: Face-to-camera next to a thick printed manual, then the diagram.
- **Point 1:** "Split documents into chunks and retrieve only the relevant ones."
  - Show: Diagram: the split arrow.
- **Point 2:** "Cut at natural boundaries, and attach page and section metadata."
  - Show: Diagram: the metadata label.
- **Point 3:** "Too small loses context. Too large dilutes meaning."
  - Show: Text overlay: 'Small = precise, large = blurry'.
- **Example:** "A paragraph splitter that packs paragraphs up to 800 characters."
  - Show: Code block from Example, highlighting the max_chars check.
- **Takeaway:** "The chunk is what retrieval returns, so split where ideas split."
  - Show: Face-to-camera with the Remember line as a text overlay.
