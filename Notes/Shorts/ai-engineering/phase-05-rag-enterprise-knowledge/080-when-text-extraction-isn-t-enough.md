# When Text Extraction Isn't Enough

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#80)
- **Why it matters:** Scanned documents, photos and complex layouts need OCR or layout analysis before RAG can use them.

## Overview
Many enterprise files are scans: signed contracts, old manuals, faxed forms. They contain pixels, not text, so a normal parser returns an empty string and the document is invisible to search.

## Diagram
```text
page --> has a text layer? --yes--> use the text
              |
              no (almost empty)
              v
   render image --> OCR (+ confidence) --> clean --> chunk + embed
```
*Decide per page, so mixed documents are handled.*

## How It Works
- Detect that a page has no real text layer, or very little.
- Render the page as an image and run OCR, often getting a confidence score and word positions.
- Optionally run layout analysis to find paragraphs, headings and tables.
- Post-process: fix hyphenation, drop low-confidence junk, keep page numbers.
- Feed the result into the normal chunking and embedding steps.

## Example
```python
def extract(page):
    text = page.get_text()           # text layer, if any
    if len(text.strip()) < 30:
        return ocr(page.render_image())
    return text
```

A digital page returns its own text; a scanned page goes to OCR. Doing this per page handles mixed documents.

## Watch Out
- OCR is slower and costlier than parsing a text layer; use it only where needed.
- OCR mistakes (O vs 0, l vs 1) hurt exact-match searches like part numbers.
- Keep OCR confidence and flag low-confidence pages; handwriting and poor scans are much less reliable.
- Do not run OCR on everything, or never check whether it was needed.

## Remember
If a page has no text layer, you need OCR before RAG can see it.

## Script Overview
- **Hook:** "Your scanned contract is in the index, but search cannot find a single word."
  - Show: Face-to-camera, then a scanned page with a search box finding nothing.
- **Point 1:** "Scans are pixels, so a normal parser returns an empty string."
  - Show: Text overlay: 'Parser output: ""'.
- **Point 2:** "Detect pages without text, render them, OCR them, then continue as normal."
  - Show: Diagram: the no-text branch.
- **Point 3:** "OCR is costly and error-prone, so use it per page and track confidence."
  - Show: Text overlay: 'O vs 0, l vs 1'.
- **Example:** "Try the text layer first, and fall back to OCR if it is almost empty."
  - Show: Code block from Example, highlighting the length check.
- **Takeaway:** "If a page has no text layer, you need OCR before RAG can see it."
  - Show: Face-to-camera with the Remember line as a text overlay.
