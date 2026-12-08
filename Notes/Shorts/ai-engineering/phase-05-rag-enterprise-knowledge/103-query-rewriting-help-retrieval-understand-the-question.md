# Query Rewriting: Help Retrieval Understand the Question

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#103)
- **Why it matters:** Real user questions are short, vague or depend on chat history, so retrieval needs a better query.

## Overview
A follow-up like "and for contractors?" means nothing alone, and users also use slang, abbreviations and compound questions. Query rewriting uses an LLM to turn the message into a better retrieval query.

## How It Works
- Standalone rewrite: combine chat history and the new message into a self-contained question.
- Expansion: add synonyms or expand acronyms.
- Decomposition or multi-query: split a compound question, or generate variants, retrieve for each and merge.
- Keep the original query too, as a fallback.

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
The output is typical, not guaranteed.

## Watch Out
- It adds an LLM call, so use a small fast model and skip it for standalone questions.
- Rewrites can drift; log both queries, and deduplicate multi-query results so near-identical chunks do not flood the prompt.

## Key Takeaways
- Raw chat messages are often bad search queries.
- Rewrite into a clear, self-contained question.
- Use the rewrite for retrieval, and answer the user's original wording.

## Remember
Retrieval is only as good as the query it receives, so give it a clear, self-contained question.
