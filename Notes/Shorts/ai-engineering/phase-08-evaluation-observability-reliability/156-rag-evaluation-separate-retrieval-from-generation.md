# RAG Evaluation: Separate Retrieval from Generation

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#156)
- **Why it matters:** A wrong RAG answer has two possible causes, and you can only fix it if you know which.

## Overview
A RAG system is retrieval (find chunks) plus generation (write an answer from them). Scoring only the final answer cannot tell you which stage failed, so you tweak the wrong one and waste days. It is like debugging a web request: was the query wrong or the template rendering wrong?

## Diagram
```text
question --> +-----------+ --> chunks --> +------------+ --> answer
              | retrieval |                | generation |
              +-----------+                +------------+
                    |                            |
              retrieval eval:              generation eval:
              right chunk in top k?        faithful to context?

   end-to-end eval = question --> final answer (the user's view)
```
*Score each stage on its own, then the whole pipeline, so you know which one to fix.*

## How It Works
- **Retrieval eval:** for each test question, record which documents or chunks should be found, and check they appear in the top k (see #157).
- **Generation eval:** feed known-good context and check the answer is faithful, relevant and complete.
- **End-to-end eval:** the whole pipeline, as the final user-facing check.
- Good retrieval + bad answer: fix the prompt or model. Bad retrieval: fix chunking, embeddings, search or filters.
- Include questions with no answer in the corpus to test that the system declines.

## Example
- **A**: Right chunk retrieved?: yes; Answer correct?: yes; Likely fix: none
- **B**: Right chunk retrieved?: yes; Answer correct?: no; Likely fix: prompt / generation
- **C**: Right chunk retrieved?: no; Answer correct?: no; Likely fix: retrieval
- **D**: Right chunk retrieved?: no; Answer correct?: yes; Likely fix: lucky or model memory, check grounding

Case D matters: a correct answer without the right source is a hidden risk, since it may come from the model's own memory.

## Watch Out
- Only doing end-to-end scoring.
- Labelling expected documents once and never updating when the corpus changes.
- Log retrieved chunk IDs with every request so retrieval can be evaluated offline.
- Retrieval evals are cheap (no generation needed) and can run often.

## Remember
Score retrieval and generation separately, or you will fix the wrong thing.

## Script Overview
- **Hook:** "Your RAG bot answered wrongly. Is the retriever broken, or the model?"
  - Show: Face-to-camera, then the pipeline diagram with a question mark over both boxes.
- **Point 1:** "RAG is two components, and scoring only the final answer hides which one failed."
  - Show: Diagram: the two boxes highlighted separately.
- **Point 2:** "Check retrieval for the right chunk, and generation with known-good context."
  - Show: Diagram: the two eval labels under each box.
- **Point 3:** "Log retrieved chunk IDs so retrieval can be evaluated cheaply offline."
  - Show: Text overlay of a log line with chunk IDs.
- **Example:** "Right chunk, wrong answer means fix the prompt; wrong chunk, right answer means check grounding."
  - Show: The four-case A, B, C, D list from the Example on screen.
- **Takeaway:** "Score retrieval and generation separately, or you fix the wrong thing."
  - Show: Face-to-camera with the Remember line as a text overlay.
