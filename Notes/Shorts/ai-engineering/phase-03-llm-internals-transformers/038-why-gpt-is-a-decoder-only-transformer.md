# Why GPT Is a Decoder-Only Transformer

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#38)
- **Why it matters:** Decoder-only is the architecture behind most chat LLMs, and knowing why explains how prompts, generation and prompt injection fit together.

## Overview
A decoder-only model trained to predict the next token turns almost any task into text continuation. One model and one objective cover many tasks, and the prompt is simply the start of the text.

## Diagram
```text
prompt + answer = ONE token sequence

 [Translate] [to] [French:] [cat] --> [chat] --> [<eos>]
 |<------ prompt (given) ------>|    |<- generated ->|
```
*The model continues the prompt, token by token.*

## How It Works
- Architecture: stacked transformer blocks with causal attention, no separate encoder.
- Pretraining on raw text needs no human labels, so data is plentiful.
- Tasks become continuation: instructions and examples go in the prompt, the answer is what comes next.
- Instruction tuning then teaches the model to follow prompts rather than just continue them.
- Decoder-only won partly empirically: simple, parallel to train, and it keeps improving at scale.

## Example
```python
seq = ["Translate", "to", "French:", "cat"]
while seq[-1] != "<eos>":
    seq.append({"cat": "chat"}.get(seq[-1], "<eos>"))   # stub model
print(seq)   # [..., 'cat', 'chat', '<eos>']
```
One sequence, no split between input and output. `<eos>` ends generation.

## Watch Out
- System instructions, retrieved documents and user text are all just earlier tokens in one stream, which is why prompt injection is possible.
- A chat model is typically a decoder-only model tuned for conversation, not a different kind of model.

## Key Takeaways
- Decoder-only means the prompt is the start of the text.
- Every task becomes next-token continuation.
- Instructions and data share one stream, so treat user text as untrusted.

## Remember
A decoder-only model just keeps predicting the next token, and the prompt is simply the start of the text.

## Visuals to Pull Up
- [Illustrated walkthrough of GPT-2's decoder-only transformer blocks, layer by layer](https://gwern.net/docs/www/jalammar.github.io/9c8f9cd3340b81bff85edf494914cb32c3cfa752.html) · credit: Jay Alammar (gwern.net mirror)
- [GPT-1 decoder block compared with the original Transformer's decoder, showing what was removed](https://towardsdatascience.com/meet-gpt-the-decoder-only-transformer-12f4a7918b36/) · credit: Towards Data Science
