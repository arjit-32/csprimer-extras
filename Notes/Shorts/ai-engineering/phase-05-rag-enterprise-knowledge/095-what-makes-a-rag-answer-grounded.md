# What Makes a RAG Answer Grounded?

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#95)
- **Why it matters:** A grounded answer is supported by the retrieved text; an ungrounded one is plausible fiction.

## Overview
Even with retrieved context, an LLM may ignore it, mix it with memorised knowledge, or invent details. In enterprise settings a confident wrong policy answer is worse than none.

## How It Works
- Instruct the model to answer only from the supplied context.
- Label each passage with an ID and ask it to cite IDs per claim.
- Give it a defined way out when the context lacks the answer.
- Verify afterwards: check cited IDs exist and, ideally, that claims are supported.

## Example
```python
PROMPT = """Answer using ONLY the passages below.
Cite passage ids like [P2]. If the passages do not contain the answer,
say: I don't know based on the available documents.
{passages}
Question: {question}"""
```
Passages are formatted as "[P1] text...", and your code can validate the [P1]-style references in the output.

## Watch Out
- Giving context does not guarantee the model used it, so add automated checks and sampled reviews.
- Log the exact context used for every answer so it can be audited.

## Key Takeaways
- Grounded means supported by the retrieved text.
- Instruct, cite, then verify.
- Prompts reduce ungrounded text but never eliminate it.

## Remember
Giving context is not the same as being grounded: instruct, cite and verify.
