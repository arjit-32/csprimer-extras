# How an LLM Generates a Response Step by Step

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#39)
- **Why it matters:** Knowing the generation loop explains time-to-first-token, streaming, why long answers are slow, and what the KV cache is for.

## Overview
Training teaches the model; inference is using it. Generation has two phases: the model reads the whole prompt at once (prefill), then writes the answer one token at a time (decode). Knowing this explains latency, streaming, memory use and the input/output cost split.

## Diagram
```text
prompt text
   v tokenize
[ PREFILL: all prompt tokens in parallel, build KV cache ]
   v                                   <-- time to first token
 pick token 1 --> stream it
   v
+--> [ DECODE: feed newest token, reuse KV cache ]
|      v
|    pick next token --> stream it
|      v
+-- not stopped? (eos / stop sequence / max tokens)
       v stopped
    detokenize, done
```
*Prefill is parallel and sets time to first token; decode is sequential and sets total time.*

## How It Works
- **Tokenize** the prompt into IDs.
- **Prefill:** run all prompt tokens through the model in parallel, building keys and values for each layer. Time to first token is mostly this step and grows with prompt length.
- **Pick a token** from the output probabilities using the chosen sampling settings.
- **Decode loop:** feed in only the newest token, reuse the cached keys and values of earlier tokens (the KV cache), get the next distribution, pick a token, repeat.
- **Stop** at an end-of-sequence token, a stop sequence or a max-token limit, then detokenize; streaming sends pieces as produced.
- Decode is sequential, so output length drives total latency, and the KV cache costs GPU memory.

## Example
```python
model = {"The": "cat", "cat": "sat", "sat": "<eos>"}
tokens = ["The"]
while tokens[-1] != "<eos>" and len(tokens) < 10:
    tokens.append(model[tokens[-1]])
print(tokens)
# ['The', 'cat', 'sat', '<eos>']
```
Each iteration produces exactly one token from the tokens so far. The `len(tokens) < 10` check is the max-token safety limit.

## Watch Out
- Time to first token depends on prompt length; total time depends on output length.
- Use streaming for chat UIs, and set max-tokens and stop sequences to avoid runaway output and cost.
- Tokens-per-second figures depend on model size, hardware and batching; measure on your own setup.
- Common mistake: expecting a long answer to arrive instantly because the prompt was short.

## Remember
The model reads the prompt in one pass, then writes one token at a time, so output length sets the wait.

## Script Overview
- **Hook:** "Why does the first word take a moment, then the rest stream out?"
  - Show: a chat UI screen recording with the pause before text.
- **Point 1:** "Prefill processes the whole prompt in parallel and builds the KV cache."
  - Show: the Diagram's prefill box.
- **Point 2:** "Decode makes one token per step, reusing the cache."
  - Show: the Diagram's decode loop, tracing the arrow.
- **Point 3:** "Generation stops at end-of-sequence, a stop sequence or a max-token limit."
  - Show: the Diagram's stop check.
- **Example:** "A loop appends one token at a time until end-of-sequence appears."
  - Show: the code block and its printed tokens.
- **Takeaway:** "The model reads the prompt in one pass, then writes one token at a time."
  - Show: face-to-camera with the Remember line overlaid.
