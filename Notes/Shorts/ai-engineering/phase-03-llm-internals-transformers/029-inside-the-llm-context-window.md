# Inside the LLM Context Window

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#29)
- **Why it matters:** The context window is the model's entire working memory, so it decides how much instruction, history and document text you can use per call.

## Overview
The model has no memory between calls. It only knows what is in the current input, up to a maximum number of tokens. Think of a fixed-size whiteboard: anything not on it does not exist for the model.

## Diagram
```text
+------------- context window (N tokens) --------------+
| system | retrieved docs | chat history | question | reply |
+---------------------- input ----------------------+-room-+
over budget? trim old turns, summarise, retrieve fewer chunks
```
*Input and output share one fixed budget.*

## How It Works
- The window counts input and output tokens together; size varies by model.
- The API is stateless: chat "memory" means your code resends earlier messages.
- Too long: the API errors or you cut something, and the model never sees the cut text.
- More tokens cost more and add latency. Very long prompts can also bury details in the middle.

## Example
Keep the newest messages that fit a budget (words stand in for tokens).
```python
def fit(msgs, budget):
    kept, used = [], 0
    for m in reversed(msgs):
        if used + len(m.split()) > budget: break
        kept.append(m); used += len(m.split())
    return kept[::-1]
```
Real code counts tokens with the model's tokenizer and always keeps the system prompt.

## Watch Out
- Reserve room for the reply, or it gets cut short.
- Trimming history can silently drop user constraints; summarise or pin important facts.

## Key Takeaways
- The context window is everything the model sees in one call.
- Input and output share the same budget.
- Manage it like money: spend it on what matters.

## Remember
The context window is everything the model can see in one call, so manage it like a budget.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [IIT Kharagpur blog: context window broken into system, prompt, history, retrieved data and output space](https://online.iitkgp.ac.in/blog/context-window-in-llms) · credit: IIT Kharagpur Online
- [IBM: What is a context window?](https://www.ibm.com/think/topics/context-window) · credit: IBM
