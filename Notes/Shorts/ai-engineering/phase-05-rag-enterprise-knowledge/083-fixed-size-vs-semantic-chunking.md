# Fixed-Size vs Semantic Chunking

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#83)
- **Why it matters:** The splitting strategy decides whether ideas stay together or get cut apart.

## Overview
Fixed-size splitting is simple but blind: it can cut a sentence, list or table in half. Semantic splitting keeps ideas together but costs more, and benchmarks show it is not reliably better, so test before you pay for it.

## How It Works
- Fixed-size: cut every N tokens or characters. Fast and predictable.
- Structure-based: split on headings, paragraphs and sentences, then enforce a max size. Often the best value.
- Semantic: embed sentences and start a new chunk when meaning shifts. Costs embeddings at ingestion.
- Whatever you pick, keep headings with their content.

## Example
```python
text = "Refunds take 5 days. Contact support. Shipping is free over $50."
print([text[i:i+30] for i in range(0, len(text), 30)])
# ['Refunds take 5 days. Contact s', 'upport. Shipping is free over ', '$50.']
```
- Fixed-size cut "support" in half and stranded "$50." away from "free over".
- A sentence-based split keeps each sentence whole.

## Watch Out
- Start with structure-based chunking plus a max size; it is a strong baseline.
- Code, tables and chat logs need their own splitting rules; choose by evaluating retrieval on your documents.

## Key Takeaways
- Fixed-size is cheap but cuts ideas apart.
- Structure-based splitting is the best default.
- Add semantic splitting only if your tests show it helps.

## Remember
Split along the document's own structure first, and add semantic splitting only if tests show it helps.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [DataCamp: chunking strategies overview (fixed, recursive, semantic, structure-based)](https://www.datacamp.com/blog/chunking-strategies) · credit: DataCamp
