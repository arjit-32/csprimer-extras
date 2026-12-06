# Extracting Text from PDFs: What Can Go Wrong?

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#79)
- **Why it matters:** PDFs are the most common enterprise format and the easiest place to silently corrupt your knowledge base.

## Overview
A PDF is a page layout format, not a text format: it stores where to draw glyphs, not paragraphs. "Extract text" is really "guess the reading order", and if you do not check, you index garbage and retrieval quietly returns garbage.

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
- Multi-column pages can be read straight across, mixing columns into nonsense.
- Tables flatten into a stream of numbers with no row/column meaning.
- Headers, footers and page numbers repeat inside the body text; hyphenated line breaks split words.
- Scanned PDFs contain images, not text, so extraction returns nothing (see #80).
- Odd font encodings can produce unreadable characters.

## Example
A cheap sanity check on extracted text:

```python
def looks_bad(text, pages):
    if len(text.strip()) < 50 * pages:
        return "too little text: maybe scanned"
    odd = sum(not (c.isalnum() or c.isspace() or c in ".,;:-()'\"%/") for c in text)
    if odd / len(text) > 0.1:
        return "too many odd characters"
    return "ok"
```

A 10-page scanned PDF returns the first message; a clean one returns "ok". It is a rough heuristic, not proof of quality.

## Watch Out
- Spot-check extracted text from a sample of each document type.
- Flag documents with very low text per page for OCR or review.
- Keep page numbers while parsing so citations work later.
- No error does not mean correct extraction; tables often need a layout-aware parser.

## Remember
A successful extraction is not a correct extraction, so check the text before you index it.

## Script Overview
- **Hook:** "Your PDF parsed with no errors, yet your search returns nonsense. Why?"
  - Show: Face-to-camera, then a two-column PDF page on screen.
- **Point 1:** "PDFs store where to draw glyphs, not paragraphs, so reading order is a guess."
  - Show: Diagram: the three columns of the layout.
- **Point 2:** "Columns, tables, repeated headers and scans are the usual failures."
  - Show: Text overlay: the four failures as a list.
- **Point 3:** "Spot-check samples and flag pages with almost no text."
  - Show: Text overlay: 'Spot-check each document type'.
- **Example:** "A heuristic checks text per page and the share of odd characters."
  - Show: Code block from Example, highlighting the two return messages.
- **Takeaway:** "A successful extraction is not a correct extraction, so check the text before you index it."
  - Show: Face-to-camera with the Remember line as a text overlay.
