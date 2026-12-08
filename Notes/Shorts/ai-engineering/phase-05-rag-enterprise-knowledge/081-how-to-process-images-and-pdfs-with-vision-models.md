# How to Process Images and PDFs with Vision Models

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#81)
- **Why it matters:** Charts, diagrams and screenshots hold knowledge that text extraction and OCR lose.

## Overview
An architecture diagram or sales chart carries meaning in its shape, while OCR only returns scattered labels. A vision model can describe it in text, which you then index like any other content.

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
- Store the returned text with the page number and a model-generated flag.
- Chunk and embed it like any other text.

## Example
Provider-neutral pseudo-code:

```python
text = vision_model(image=page_png,
    prompt="Transcribe the table as markdown. Do not guess missing values.")
index.add(text=text, meta={"page": 12, "source": "q3.pdf", "generated": True})
```

## Watch Out
- Vision calls are slower and pricier than OCR, and models can misread numbers or invent details, so verify important values.
- You are sending page images to a provider; check your data rules.

## Key Takeaways
- Vision models turn charts and diagrams into searchable text.
- Use them only on pages that need them.
- Generated text is derived, not ground truth, so flag it.

## Remember
Vision models can unlock diagrams and charts, but treat what they write as derived, not verified.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [NVIDIA: introduction to multimodal RAG](https://developer.nvidia.com/blog/an-easy-introduction-to-multimodal-retrieval-augmented-generation) · credit: NVIDIA
- [Microsoft: integrating vision into RAG applications](https://techcommunity.microsoft.com/blog/azuredevcommunityblog/integrating-vision-into-rag-applications/4239460) · credit: Microsoft Tech Community
