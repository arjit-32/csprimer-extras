# How to Process Images and PDFs with Vision Models

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#81)
- **Why it matters:** Charts, diagrams and screenshots hold knowledge that text extraction and OCR lose.

## Overview
An architecture diagram or sales chart carries meaning in its shape, not its words; OCR only gives scattered labels. Without something that understands the picture, that knowledge is missing from your RAG index.

## Diagram
```text
page / figure --> render as image --> vision model + instruction
                                                   |
                                                   v
        index <-- embed <-- text + {page, generated: True}
```
*Model-written text is stored with a flag that marks it as derived.*

## How It Works
- Render the page or crop the figure as an image.
- Send it with a clear instruction (describe, transcribe the table, summarise the chart).
- Store the returned text with the page number and a flag saying it is model-generated.
- Chunk and embed that text like any other content, optionally linking the original image.

## Example
Provider-neutral pseudo-code; the exact SDK differs:

```python
description = vision_model(
    image=page_png,
    prompt="Transcribe the table as markdown. Do not guess missing values.",
)
index.add(text=description, meta={"page": 12, "source": "q3.pdf", "generated": True})
```

The output is searchable text. The generated flag lets you treat it with more caution than original text.

## Watch Out
- Vision calls are slower and pricier than OCR; use them only for pages that need it.
- Models can misread numbers or invent details; verify important values and tell the model not to guess.
- You are sending page images to a provider; check your data rules.
- Generated descriptions are derived content, not ground truth.

## Remember
Vision models can unlock diagrams and charts, but treat what they write as derived, not verified.

## Script Overview
- **Hook:** "A chart holds the answer, but OCR only sees scattered labels."
  - Show: Face-to-camera, then a bar chart with a few OCR-style labels floating over it.
- **Point 1:** "Send the image to a vision model with a clear instruction."
  - Show: Diagram: the top row.
- **Point 2:** "Store the output with page number and a generated flag, then embed it."
  - Show: Diagram: the bottom row.
- **Point 3:** "Verify numbers, and check privacy rules before sending page images."
  - Show: Text overlay: 'Derived, not verified'.
- **Example:** "Ask the model to transcribe a table as markdown, and tell it not to guess."
  - Show: Code block from Example, highlighting the prompt and the generated flag.
- **Takeaway:** "Vision models can unlock diagrams and charts, but treat what they write as derived, not verified."
  - Show: Face-to-camera with the Remember line as a text overlay.
