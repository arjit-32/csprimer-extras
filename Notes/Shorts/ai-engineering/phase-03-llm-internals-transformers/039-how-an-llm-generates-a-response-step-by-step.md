# How an LLM Generates a Response Step by Step

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#39)
- **Why it matters:** Knowing the generation loop explains time-to-first-token, streaming, why long answers are slow, and what the KV cache is for.

## Overview
Generation has two phases: the model reads the whole prompt at once (prefill), then writes the answer one token at a time (decode).

## Diagram
```text
prompt --> tokenize --> [ PREFILL: all tokens in parallel, build KV cache ]
                                              <-- time to first token
+--> pick token --> stream it --> feed newest token (reuse KV cache)
+-- not stopped? (eos / stop sequence / max tokens)
```
*Prefill is parallel and sets time to first token; decode is sequential and sets total time.*

## How It Works
- Prefill: run all prompt tokens through the model in parallel, building keys and values per layer. Longer prompt, slower first token.
- Decode: feed only the newest token, reuse the cached keys and values (KV cache), pick the next token, repeat.
- Stop at an end-of-sequence token, a stop sequence or a max-token limit.
- Output length drives total latency; the KV cache costs GPU memory.

## Example
```python
model = {"The": "cat", "cat": "sat", "sat": "<eos>"}
tokens = ["The"]
while tokens[-1] != "<eos>" and len(tokens) < 10:   # 10 = max-token limit
    tokens.append(model[tokens[-1]])
print(tokens)   # ['The', 'cat', 'sat', '<eos>']
```

## Watch Out
- Use streaming for chat UIs, and set max-tokens and stop sequences to avoid runaway cost.
- Do not expect a long answer instantly because the prompt was short.

## Key Takeaways
- Prefill reads the prompt in parallel; decode writes one token at a time.
- Prompt length sets first-token delay; output length sets total wait.
- The KV cache avoids recomputing earlier tokens.

## Remember
The model reads the prompt in one pass, then writes one token at a time, so output length sets the wait.
