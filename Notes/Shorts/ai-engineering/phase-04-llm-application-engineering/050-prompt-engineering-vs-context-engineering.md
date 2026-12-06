# Prompt Engineering vs Context Engineering

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#50)
- **Why it matters:** Most answer-quality problems in real apps come from what information is in the context, not from the wording of the instruction.

## Overview
Prompt engineering is how you phrase the question; context engineering is what you put on the desk before asking: documents, history, tools and examples in a limited window. A perfectly worded prompt still gives wrong answers if the needed fact is not in the context.

## Diagram
```text
   +-------------------- context window --------------------+
   | system rules | history | retrieved docs | tool results  |
   |                                  | user question       |
   +----------------------------------------------------------+
                            |
                            v
                      model answers
                (it sees only what is in the box)

 Prompt engineering  = how you word the question
 Context engineering = what goes in the box, and what stays out
```
*Everything the model knows for this request sits inside the window.*

## How It Works
- The model only sees the context window; nothing else exists for it.
- `context = system rules + history + retrieved docs + tool results + user question`.
- Decide what goes in: instructions, relevant facts, recent history, tool definitions, examples.
- Decide what stays out: irrelevant, stale or conflicting content hurts accuracy and costs tokens.
- Decide order and format (clear sections help), and budget it (#67): every token has a limit and a price.

## Example
```python
def build_context(question, docs, history):
    parts = ["Rules: answer only from Docs."]
    parts += [f"Doc: {d}" for d in docs[:3]]
    parts += history[-4:]
    parts.append(f"Question: {question}")
    return "\n".join(parts)
```
`docs[:3]` and `history[-4:]` are context decisions about how much and which. Changing them usually matters more than rewording the rules line.

## Watch Out
- Debug bad answers by printing the exact final context first; it is often the cause.
- Retrieval quality (Phase 5) is context engineering.
- More context is not always better; extra noise can reduce accuracy and raise cost and latency.
- Common mistake: endlessly tweaking wording when the needed fact was never in the context.

## Remember
If the answer is wrong, check what the model was given before you rewrite what you asked.

## Script Overview
- **Hook:** "You rewrote the prompt ten times and the answer is still wrong."
  - Show: face-to-camera, then a stack of prompt drafts as text overlay.
- **Point 1:** "Prompt engineering is wording; context engineering is what information the model sees."
  - Show: the Diagram's two definitions at the bottom.
- **Point 2:** "Choose what goes in, what stays out, and in what order."
  - Show: the Diagram's context box, highlighting each part.
- **Point 3:** "Budget tokens, because every one has a limit and a price."
  - Show: text overlay: limit and price per token.
- **Example:** "A builder keeps three docs and four history messages before the question."
  - Show: the code block, highlighting docs[:3] and history[-4:].
- **Takeaway:** "Fix the context before the wording."
  - Show: face-to-camera with the Remember line overlaid.
