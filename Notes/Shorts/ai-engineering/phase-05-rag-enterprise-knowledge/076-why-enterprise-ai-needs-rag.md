# Why Enterprise AI Needs RAG

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#76)
- **Why it matters:** An LLM alone knows nothing about your company's private, current documents; RAG is how it gets that knowledge.

## Overview
An LLM is trained on public data up to a cutoff date; it has never seen your HR policy or last week's incident report. Asked, it says it does not know or invents a confident answer. Retraining per document change is impractical, and pasting everything into every prompt is too big, costly and a leak risk.

## Diagram
```text
LLM alone:  question -------------------------------> model --> guess

RAG:        question --> search company docs --> top passages
                                                     |
            answer + source <-- model <-- question + passages
```
*The only difference is the retrieved context in the prompt.*

## How It Works
- Documents are stored outside the model in a searchable index.
- At question time, only the most relevant passages are retrieved.
- Those passages go into the prompt as context.
- The model answers from that context, ideally citing it.
- Update a document and the next answer changes, with no retraining.

## Example
For "How many days of parental leave do we offer?":

- **LLM alone**: What the model sees: Only the question; Likely result: Generic or invented number
- **RAG**: What the model sees: Question + the HR policy paragraph; Likely result: Correct number, with source

The only difference is the retrieved paragraph in the prompt.

## Watch Out
- RAG is far cheaper than fine-tuning for facts: you pay for retrieval plus a longer prompt.
- Answer quality is capped by retrieval quality; bad retrieval means bad answers.
- Retrieval must respect who may see which documents.
- RAG reduces hallucination; it does not eliminate it.

## Remember
RAG gives a model your knowledge at question time instead of baking it into the weights.

## Script Overview
- **Hook:** "Ask an LLM about your leave policy and it may confidently invent an answer."
  - Show: Face-to-camera, then a chat mock-up showing a made-up number.
- **Point 1:** "Models know public data up to a cutoff, not your private documents."
  - Show: Text overlay: 'Public data + cutoff'.
- **Point 2:** "RAG retrieves relevant passages and puts them in the prompt."
  - Show: Diagram: the RAG row.
- **Point 3:** "It beats retraining: update a document and the next answer changes."
  - Show: Text overlay: 'No retraining needed'.
- **Example:** "For parental leave, the LLM alone guesses and RAG answers from the policy."
  - Show: Diagram: both rows side by side, with the two answers shown.
- **Takeaway:** "RAG gives a model your knowledge at question time instead of baking it into the weights."
  - Show: Face-to-camera with the Remember line as a text overlay.
