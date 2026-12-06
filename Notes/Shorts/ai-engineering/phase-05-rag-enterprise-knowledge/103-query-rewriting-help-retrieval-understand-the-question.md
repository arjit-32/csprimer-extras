# Query Rewriting: Help Retrieval Understand the Question

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#103)
- **Why it matters:** Real user questions are short, vague or depend on chat history, so retrieval needs a better query.

## Overview
A follow-up like "and for contractors?" means nothing alone, and users also use slang, abbreviations and compound questions. Searching the raw text often misses. Query rewriting uses an LLM to turn the message into a better retrieval query.

## How It Works
- Standalone rewrite: combine chat history and the new message into a self-contained question.
- Expansion: add synonyms or expand acronyms.
- Decomposition: split a compound question into sub-questions and search each.
- Multi-query: generate a few variants, retrieve for each, merge the results.
- Always keep the original query too, as a fallback.

## Example
```python
def rewrite(history, question):
    prompt = ("Rewrite the last question so it makes sense alone. "
              "Do not answer it. Output only the question.\n"
              f"History: {history}\nLast: {question}")
    return llm(prompt).strip()
# rewrite(["What's the leave policy?"], "and for contractors?")
# -> "What is the leave policy for contractors?"
```
The output shown is typical, not guaranteed. The prompt says not to answer, to stop the model drifting.

## Watch Out
- It adds an LLM call (latency and cost); use a small, fast model and skip it for standalone questions.
- Rewrites can drift or add wrong assumptions; log original and rewritten queries.
- Use the rewrite for retrieval, but let the final answer address the user's original wording.
- Common mistake: multi-query without deduplication, flooding the prompt with near-identical chunks.

## Remember
Retrieval is only as good as the query it receives, so give it a clear, self-contained question.

## Script Overview
- **Hook:** "A user types 'and for contractors?' and search has no idea what that means."
  - Show: Chat screenshot mockup with the follow-up message highlighted.
- **Point 1:** "Real questions are short, vague, or depend on earlier chat."
  - Show: Text overlay: slang, acronyms, follow-ups.
- **Point 2:** "A small model rewrites the message plus history into a standalone question."
  - Show: The rewrite() code block.
- **Point 3:** "You can also expand acronyms, split compound questions, or merge variants."
  - Show: Text overlay: expansion, decomposition, multi-query.
- **Example:** "'And for contractors' becomes 'What is the leave policy for contractors?'"
  - Show: The code comments showing the input and output.
- **Takeaway:** "Retrieval is only as good as the query it receives."
  - Show: Face to camera with the line as a text overlay.
