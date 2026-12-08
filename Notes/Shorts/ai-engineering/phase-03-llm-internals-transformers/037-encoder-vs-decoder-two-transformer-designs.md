# Encoder vs Decoder: Two Transformer Designs

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#37)
- **Why it matters:** Model families like BERT and GPT differ mainly in encoder versus decoder design, which decides what each is good at.

## Overview
Some tasks need to understand a whole text (classify, embed); others generate text one token at a time. The same blocks are wired differently, and the difference is who can look at whom.

## Diagram
```text
Encoder (BERT)      Decoder (GPT)       Encoder-decoder (T5)
 1 1 1 1             1 0 0 0             decoder cross-attends
 1 1 1 1             1 1 0 0             to encoder output
 1 1 1 1             1 1 1 0
 1 1 1 1             1 1 1 1             translate, summarise
 classify, embed     generate text
```
*1 means may attend, 0 means blocked; rows are tokens, columns are who they see.*

## How It Works
- Encoder: no mask, every token sees every other. Used for classification and embeddings (BERT).
- Decoder: causal mask, position i sees only positions up to i. Trained to predict the next token (GPT-style chat models).
- Encoder-decoder: the decoder also cross-attends to the encoder. Used for translation (original Transformer, T5).
- Today most general LLMs are decoder-only.

## Example
```python
n = 4
for i in range(n):
    print("".join("1" if j <= i else "0" for j in range(n)))
# 1000 / 1100 / 1110 / 1111
```
The causal mask as a grid. An encoder would be all 1s.

## Watch Out
- RAG embedding models are typically encoder-style; chat APIs are almost always decoder-only.
- Do not use a big generative LLM where a small encoder classifier is cheaper and faster, such as intent classification.

## Key Takeaways
- Encoders read both ways to understand; decoders look only backwards to generate.
- Chat LLMs are decoder-only; embedding models are encoder-style.
- Pick the smallest design that fits the task.

## Remember
Encoders read everything both ways to understand, decoders look only backwards to generate.

## Visuals to Pull Up
- [Illustrated walkthrough of the encoder and decoder stacks](https://jalammar.github.io/illustrated-transformer/) · credit: Jay Alammar
