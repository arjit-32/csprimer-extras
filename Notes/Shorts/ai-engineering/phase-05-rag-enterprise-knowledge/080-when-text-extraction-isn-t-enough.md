# When Text Extraction Isn't Enough

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#80)
- **Why it matters:** Scanned documents, photos and complex layouts need OCR or layout analysis before RAG can use them.

## Overview
Scans such as signed contracts, old manuals and faxed forms contain pixels, not text. A normal parser returns an empty string, so the document is invisible to search.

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
- Detect pages with no real text layer.
- Render the page as an image and run OCR, which gives text, word positions and confidence.
- Optionally run layout analysis to find paragraphs, headings and tables.
- Clean up, keep page numbers, then feed the normal chunking and embedding steps.

## Example
```python
def extract(page):
    text = page.get_text()             # text layer, if any
    if len(text.strip()) < 30:
        return ocr(page.render_image())
    return text
```
Digital pages keep their own text; scanned pages go to OCR.

## Watch Out
- OCR is slower and costlier than reading a text layer, and it confuses O/0 and l/1, which hurts exact-match searches like part numbers.
- Keep OCR confidence and flag low-confidence pages; handwriting and poor scans are much less reliable.

## Key Takeaways
- No text layer means the document is invisible until you OCR it.
- Decide per page, not per file.
- Track confidence, because OCR errors reach your index.

## Remember
If a page has no text layer, you need OCR before RAG can see it.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Elastic Search Labs: RAG pipeline for scanned PDFs with OCR](https://www.elastic.co/search-labs/blog/rag-pipeline-scanned-pdf-jina-ocr) · credit: Elastic
