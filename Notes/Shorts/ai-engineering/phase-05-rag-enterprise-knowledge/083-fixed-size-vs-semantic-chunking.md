# Fixed-Size vs Semantic Chunking

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#83)
- **Why it matters:** The splitting strategy decides whether ideas stay together or get cut apart.

## Overview
Fixed-size splitting is simple but blind: it can cut a sentence, list or table in half. Splitting by meaning keeps ideas together but is more complex and costly. Teams either stay with a crude default or over-engineer.

## How It Works
- Fixed-size: cut every N tokens or characters, often with overlap. Fast and predictable.
- Structure-based: split on headings, paragraphs and sentences using the document's layout. Often the best value.
- Semantic: embed sentences and start a new chunk when meaning shifts. Adapts to content but costs more and is harder to tune.
- Hybrid: split by structure, then enforce a maximum size; keep headings with their content.

## Example
```python
text = "Refunds take 5 days. Contact support. Shipping is free over $50."
fixed = [text[i:i+30] for i in range(0, len(text), 30)]
print(fixed)
# ['Refunds take 5 days. Contact s', 'upport. Shipping is free over ', '$50.']
```

Fixed-size cut "support" and "$50" in half. A sentence-based split would keep each sentence whole.

## Watch Out
- Start with structure-based chunking plus a max size; it is usually a strong baseline.
- Semantic chunking adds embedding cost at ingestion and is not always better; test it.
- Code, tables and chat logs need their own splitting rules.
- Choose by evaluating retrieval on your documents, not by popularity.

## Remember
Split along the document's own structure first, and add semantic splitting only if tests show it helps.

## Script Overview
- **Hook:** "Your splitter just cut the word 'support' in half."
  - Show: Terminal printing the fixed-size chunk list with the broken words visible.
- **Point 1:** "Fixed-size is fast but blind to sentences, lists and tables."
  - Show: Code block: the fixed-size slicing line.
- **Point 2:** "Structure-based splitting uses headings and paragraphs, and is a strong baseline."
  - Show: Text overlay: 'Headings, paragraphs, sentences'.
- **Point 3:** "Semantic splitting adapts to meaning but costs more, so test before adopting."
  - Show: Text overlay: 'Test it on your documents'.
- **Example:** "Fixed 30-character cuts break words; sentence splits would stay whole."
  - Show: Terminal output from Example with the broken words circled.
- **Takeaway:** "Split along the document's own structure first, and add semantic splitting only if tests show it helps."
  - Show: Face-to-camera with the Remember line as a text overlay.
