# Encoder vs Decoder: Two Transformer Designs

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#37)
- **Why it matters:** Model families like BERT and GPT differ mainly in encoder versus decoder design, which decides what each is good at.

## Overview
Some tasks need to understand a whole text (classify, embed); others need to generate text one token at a time. The same building blocks are wired differently for each, and the difference is mostly about who can look at whom.

## Diagram
```text
Encoder (BERT)         Decoder (GPT)          Encoder-decoder (T5)
 every token sees       token sees only        decoder queries look
 all tokens             earlier tokens         at encoder output

 1 1 1 1                1 0 0 0                encoder --> [cross-
 1 1 1 1                1 1 0 0                attention] --> decoder
 1 1 1 1                1 1 1 0
 1 1 1 1                1 1 1 1                translate, summarise
 classify, embed        generate text
```
*1 means may attend, 0 means blocked; rows are tokens, columns are who they see.*

## How It Works
- **Encoder (bidirectional):** full self-attention with no mask, so every token sees every other. Used for classification, search embeddings and tagging; BERT is the classic example.
- **Decoder (causal):** self-attention with a causal mask, so position i sees positions up to i. Trained to predict the next token; GPT-style chat models work this way.
- **Encoder-decoder:** the decoder adds cross-attention, where its queries look at the encoder's outputs. Used for translation and summarisation; the original Transformer and T5 are examples.
- **Today:** most general LLMs are decoder-only; encoder models still power many embedding and classification systems.

## Example
```python
n = 4
for i in range(n):
    print("".join("1" if j <= i else "0" for j in range(n)))
# 1000 / 1100 / 1110 / 1111
```
The causal mask as a grid: 1 means "may attend", 0 means "blocked". Each row is a token and its columns are the tokens it can see. An encoder would use all 1s.

## Watch Out
- Embedding models used for semantic search in RAG are typically encoder-style.
- Chat and generation models behind an LLM API are almost always decoder-only.
- Encoder-decoder models are still used in translation and some summarisation systems.
- Common mistake: using a generative LLM for a task a small encoder classifier does cheaper and faster, such as simple intent classification.

## Remember
Encoders read everything both ways to understand, decoders look only backwards to generate.

## Script Overview
- **Hook:** "BERT and GPT use the same parts but are wired very differently."
  - Show: the words BERT and GPT as text overlay, then the Diagram.
- **Point 1:** "Encoders let every token see every other, which suits understanding and embeddings."
  - Show: the Diagram's left column of all 1s.
- **Point 2:** "Decoders see only earlier tokens, which suits generating text."
  - Show: the Diagram's middle column, the triangle of 1s.
- **Point 3:** "Encoder-decoder models add cross-attention, used for translation."
  - Show: the Diagram's right column.
- **Example:** "A grid of 1s and 0s printed from four lines of code is the causal mask."
  - Show: the code block and its printed grid.
- **Takeaway:** "Encoders read both ways to understand; decoders look backwards to generate."
  - Show: face-to-camera with the Remember line overlaid.
