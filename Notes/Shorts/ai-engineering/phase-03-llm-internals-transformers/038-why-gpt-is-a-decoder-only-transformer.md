# Why GPT Is a Decoder-Only Transformer

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#38)
- **Why it matters:** Decoder-only is the architecture behind most chat LLMs, and knowing why it won explains how prompts, generation and scaling all fit together.

## Overview
Earlier systems used different models and training setups per task. A decoder-only model trained to predict the next token turns almost any task into text continuation, so one model and one objective cover many tasks.

## Diagram
```text
prompt + answer = ONE token sequence

 [Translate] [to] [French:] [cat] --> [chat] --> [<eos>]
 |<------- prompt (given) ------->|   |<-- generated -->|

 each step: all earlier tokens --> causal attention
            --> next-token probabilities --> pick one
```
*A decoder-only model treats the prompt as the start of the text and continues it.*

## How It Works
- **Architecture:** a stack of transformer blocks with causal self-attention and no separate encoder. The prompt and answer are one long sequence.
- **Training:** pretrain on huge amounts of raw text to predict the next token. Raw text needs no human labels, so data is plentiful.
- **Tasks as continuation:** instructions, questions and examples go in the prompt; the answer is what comes next.
- **Instruction tuning:** later training on instruction-response examples makes the model follow prompts instead of just continuing them.
- **Why it caught on (partly empirical):** simple design, one clear objective, parallel training, and it keeps improving at scale. Encoder-decoder models also work well; decoder-only just became dominant for general LLMs.
- **Inference:** earlier tokens' keys and values can be cached, so each new token needs only incremental work.

## Example
```python
def predict_next(seq):
    return {"cat": "chat"}.get(seq[-1], "<eos>")

seq = ["Translate", "to", "French:", "cat"]
while seq[-1] != "<eos>":
    seq.append(predict_next(seq))
print(seq)
# ['Translate', 'to', 'French:', 'cat', 'chat', '<eos>']
```
A stub model continuing one sequence; it never separates input from output. `<eos>` is the end-of-sequence token that stops generation.

## Watch Out
- Everything in the prompt, including system instructions and retrieved documents, is just earlier tokens the model attends to.
- That is also why prompt injection is possible: instructions and data live in the same token stream.
- Pretraining gives general ability; instruction and safety tuning shape assistant behaviour.
- Common mistake: assuming a chat model is a different kind of model from GPT-style. Chat models are typically decoder-only models tuned for conversation.

## Remember
A decoder-only model just keeps predicting the next token, and the prompt is simply the start of the text.

## Script Overview
- **Hook:** "How can a model trained only to guess the next token translate, answer and code?"
  - Show: face-to-camera with "next token" as text overlay.
- **Point 1:** "Prompt and answer are one sequence, and the answer is simply the continuation."
  - Show: the Diagram, highlighting the prompt and generated parts.
- **Point 2:** "Pretraining on raw text needs no labels, so data is plentiful."
  - Show: text overlay: raw text in, next token out.
- **Point 3:** "Instruction tuning then teaches it to follow prompts like an assistant."
  - Show: text overlay: pretrain, then instruction-tune.
- **Example:** ""Translate to French: cat" continues with "chat" and then end-of-sequence."
  - Show: the code block and its printed list.
- **Takeaway:** "One stack, one objective, many tasks."
  - Show: face-to-camera with the Remember line overlaid.
