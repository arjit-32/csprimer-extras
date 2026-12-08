# Extracting Text from PDFs: What Can Go Wrong?

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#79)
- **Why it matters:** PDFs are the most common enterprise format and the easiest place to silently corrupt your knowledge base.

## Overview
A PDF stores where to draw glyphs, not paragraphs, so "extract text" really means "guess the reading order". If you do not check, you index garbage and retrieval quietly returns garbage.

## Diagram
```text
 Page as drawn       Read straight across    Correct order
+-----------+-----+   a b                    a
| a         | b   |   c d                    c
| c         | d   |                          b
+-----------+-----+                          d
  col 1      col 2   mixes the columns       column by column
```
*A PDF stores glyph positions, so reading order is a guess.*

## How It Works
- Multi-column pages can be read straight across, mixing the columns.
- Tables flatten into a stream of numbers with no row or column meaning.
- Headers, footers and page numbers repeat in the body; hyphenated line breaks split words.
- Scanned PDFs hold images, so extraction returns nothing.

## Example
```python
def looks_bad(text, pages):
    if len(text.strip()) < 50 * pages:
        return "too little text: maybe scanned"
    return "ok"
```
A 10-page scan returns the first message. It is a rough heuristic, not proof of quality.

## Watch Out
- No error does not mean correct extraction; spot-check a sample of each document type.
- Keep page numbers while parsing so citations work later, and use a layout-aware parser for tables.

## Key Takeaways
- PDF extraction is reading-order guesswork.
- Columns, tables and scans are the usual failures.
- Check the extracted text before you index it.

## Remember
A successful extraction is not a correct extraction, so check the text before you index it.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Elastic Search Labs: parsing PDF tables for RAG](https://www.elastic.co/search-labs/de/blog/alternative-approach-for-parsing-pdfs-in-rag) · credit: Elastic
