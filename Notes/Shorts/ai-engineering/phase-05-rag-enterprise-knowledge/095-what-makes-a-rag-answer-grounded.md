# What Makes a RAG Answer Grounded?

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#95)
- **Why it matters:** A grounded answer is supported by the retrieved text; an ungrounded one is plausible fiction.

## Overview
Even with retrieved context, an LLM may ignore it, mix it with memorised knowledge, or invent details. A grounded answer is supported by the retrieved text; an ungrounded one is plausible fiction. In enterprise settings a confident wrong policy answer is worse than none.

## How It Works
- Instruct the model to answer only from the supplied context.
- Separate context from the question and label each passage with an ID.
- Ask it to cite passage IDs for each claim.
- Give it a defined way out when context lacks the answer (see #96).
- Verify afterwards: check cited IDs exist and, ideally, that claims are supported.

## Example
```python
PROMPT = """Answer using ONLY the passages below.
Cite passage ids like [P2]. If the passages do not contain the answer,
say: I don't know based on the available documents.
{passages}
Question: {question}"""
```
Passages are formatted as "[P1] text...". The output should carry [P1]-style references your code can validate.

## Watch Out
- Prompts reduce but do not eliminate ungrounded text; add automated checks and sampling reviews.
- Very long contexts can bury key facts; place the strongest passages clearly.
- Lower temperature helps consistency for factual answers.
- Log the exact context used so every answer can be audited.
- Common mistake: assuming that giving context guarantees the model used it.

## Remember
Giving context is not the same as being grounded: instruct, cite and verify.

## Script Overview
- **Hook:** "You gave the model the right document and it still added a detail from nowhere."
  - Show: Text overlay of an answer with one invented sentence highlighted.
- **Point 1:** "A grounded answer is supported by the retrieved text, like a citation per claim."
  - Show: Text overlay: grounded vs plausible fiction.
- **Point 2:** "Tell it to use only the passages, label them with IDs, and ask for citations."
  - Show: The PROMPT code block, highlighting the ONLY and [P2] lines.
- **Point 3:** "Give it a defined way to say it does not know."
  - Show: Highlight the I don't know sentence in the prompt.
- **Example:** "Passages P1 to P3 go in, and your code checks every cited ID exists."
  - Show: The prompt code block with [P1] style labels shown.
- **Takeaway:** "Giving context is not grounding: instruct, cite and verify."
  - Show: Face to camera with the line as a text overlay.
