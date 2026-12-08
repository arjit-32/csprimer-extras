# Why Enterprise AI Needs RAG

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#76)
- **Why it matters:** An LLM alone knows nothing about your company's private, current documents; RAG is how it gets that knowledge.

## Overview
An LLM is trained on public data up to a cutoff; it has never seen your HR policy or last week's incident report. Retraining per change is impractical and pasting every document into every prompt is too big, costly and a leak risk. RAG fetches only the relevant passages at question time.

## Diagram
```text
LLM alone:  question -------------------------------> model --> guess

RAG:        question --> search company docs --> top passages
                                                     |
            answer + source <-- model <-- question + passages
```
*The only difference is the retrieved context in the prompt.*

## How It Works
- Documents live outside the model in a searchable index.
- At question time, the most relevant passages are retrieved.
- They go into the prompt, and the model answers from them, ideally citing them.
- Update a document and the next answer changes, with no retraining.

## Example
"How many days of parental leave do we offer?"

- LLM alone sees only the question and returns a generic or invented number.
- RAG also sees the HR policy paragraph and returns the right number with its source.

## Watch Out
- Answer quality is capped by retrieval quality; bad retrieval means bad answers.
- RAG reduces hallucination but does not eliminate it, and retrieval must respect who may see which documents.

## Key Takeaways
- RAG gives a model your knowledge at question time, not in its weights.
- It is cheaper and fresher than fine-tuning for facts.
- It only works as well as what it retrieves.

## Remember
RAG gives a model your knowledge at question time instead of baking it into the weights.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [NVIDIA RAG 101: RAG pipeline overview](https://developer.nvidia.com/blog/rag-101-demystifying-retrieval-augmented-generation-pipelines) · credit: NVIDIA
