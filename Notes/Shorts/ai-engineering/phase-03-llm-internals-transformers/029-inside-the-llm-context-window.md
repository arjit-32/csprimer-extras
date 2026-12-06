# Inside the LLM Context Window

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#29)
- **Why it matters:** The context window is the model's entire working memory, so it decides how much instruction, history and document text you can use per call.

## Overview
The model has no memory between calls; it only knows what is inside the current input, up to a maximum number of tokens. The context window is a fixed-size whiteboard holding your instructions, history, documents and the answer it is writing. Anything not on it doesn't exist for the model.

## Diagram
```text
+---------------------- context window (N tokens) ------------+
| system prompt | retrieved docs | chat history | question | ... |
+------------------------------------------------------+------+
                                       input           | room |
                                                       | for  |
                                                       |reply |
over budget? trim old turns, summarise, retrieve fewer chunks
```
*Input and output share one fixed budget.*

## How It Works
- Size is measured in tokens and covers input and output together; it varies a lot by model, so check the docs.
- The API is stateless: "memory" in a chat app means your code resends earlier messages.
- If input is too long the API errors or you must cut something; the model never remembers cut text.
- More tokens means higher cost and usually higher latency.
- A bigger window doesn't guarantee equal attention; models can miss details buried in the middle of a very long prompt.
- Strategies: drop old turns, summarise history, retrieve only relevant chunks.

## Example
Keep the most recent messages that fit a budget (words stand in for tokens).
```python
def fit(messages, budget):
    kept, used = [], 0
    for m in reversed(messages):
        n = len(m.split())
        if used + n > budget:
            break
        kept.append(m); used += n
    return list(reversed(kept))

history = ["hi there", "what is our leave policy",
           "annual leave is 25 days", "and sick leave"]
print(fit(history, 9))   # ['annual leave is 25 days', 'and sick leave']
```
It walks back from the newest message and stops at the budget. Real code counts tokens with the model's tokenizer and always keeps the system prompt.

## Watch Out
- The window includes the output, so reserve room for the reply or it gets cut short.
- Trimming history can silently drop user constraints; summarise or pin important facts.
- Don't fill a long window just because you can; it costs more per call.
- Common mistake: assuming the model remembers an earlier session; if it's not in the prompt, it's gone.

## Remember
The context window is everything the model can see in one call, so manage it like a budget.

## Script Overview
- **Hook:** "The model forgets everything the moment the call ends."
  - Show: Face-to-camera, then a chat where a past fact is missing.
- **Point 1:** "The context window is a fixed whiteboard for input and output together."
  - Show: The diagram, filling the bar left to right.
- **Point 2:** "The API is stateless; your app resends history each time."
  - Show: Text overlay: stateless = you resend.
- **Point 3:** "Manage the budget by trimming, summarising and retrieving."
  - Show: Diagram bottom line, three strategies.
- **Example:** "A function keeps the newest messages that fit a word budget."
  - Show: Code: the fit function and its output.
- **Takeaway:** "If it is not in the context window, the model cannot see it."
  - Show: Face-to-camera, Remember line as a text overlay.
