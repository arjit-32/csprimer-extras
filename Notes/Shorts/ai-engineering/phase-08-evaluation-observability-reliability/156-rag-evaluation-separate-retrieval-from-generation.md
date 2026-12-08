# RAG Evaluation: Separate Retrieval from Generation

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#156)
- **Why it matters:** A wrong RAG answer has two possible causes, and you can only fix it if you know which.

## Overview
RAG is retrieval (find chunks) plus generation (write an answer from them). Scoring only the final answer cannot tell you which stage failed, so you tweak the wrong one and waste days.

## Diagram
```text
question --> [retrieval] --> chunks --> [generation] --> answer
                |                            |
   right chunk in top k?          faithful to the context?
```
*Score each stage on its own, then the whole pipeline.*

## How It Works
- **Retrieval eval:** for each question, label which chunks should be found and check they appear in the top k.
- **Generation eval:** give known-good context and check the answer is faithful and complete.
- **End-to-end:** the user's view, as a final check.
- Include questions the corpus cannot answer, to test that the system declines.

## Example
- Right chunk yes, answer wrong: fix the prompt or model.
- Right chunk no, answer wrong: fix chunking, embeddings or search.
- Right chunk no, answer correct: lucky or model memory, a hidden risk.

## Watch Out
- End-to-end scoring alone hides which stage broke.
- Log retrieved chunk IDs with every request so retrieval can be evaluated offline, cheaply and often.

## Key Takeaways
- A RAG failure is either retrieval or generation.
- Score each stage separately, then end to end.
- A correct answer from the wrong source is still a bug.

## Remember
Score retrieval and generation separately, or you will fix the wrong thing.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Galileo docs: RAG metrics overview, retrieval vs generation](https://docs.galileo.ai/concepts/metrics/rag/rag-overview) · credit: Galileo
- [Splunk: 4 key RAG metrics for retrieval and generation](https://www.splunk.com/en_us/blog/artificial-intelligence/rag-metrics.html) · credit: Splunk
