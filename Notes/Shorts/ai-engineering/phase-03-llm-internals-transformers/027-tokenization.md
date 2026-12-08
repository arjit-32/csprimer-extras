# How an LLM Turns Text into Tokens

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#27)
- **Why it matters:** Models never see characters or words, only token IDs, and that shapes cost, limits, and odd failures like bad spelling or arithmetic.

## Overview
Networks work on numbers, so text must be converted. Characters make sequences too long and whole words need a gigantic vocabulary, so models use subword tokens: common words stay whole, rare ones split into known pieces.

## Diagram
```text
"unbreakable" --> [ un ] [ break ] [ able ] --> [403] [9271] [540]
                                                (made-up IDs)
model sees only IDs, each looked up as a vector
```
*The model never sees letters, only integer IDs.*

## How It Works
- The vocabulary is a fixed list of tens of thousands of pieces, learned by algorithms like Byte Pair Encoding (BPE), which repeatedly merge the most frequent neighbouring pairs.
- Encoding: split text into pieces and map each to an ID. Decoding reverses it.
- For English a token is roughly three-quarters of a word, but it varies by tokenizer and language.

## Example
Tokenizers differ per model, so count with the provider's tool, not by guessing.
```python
vocab = {"un", "break", "able", "b", "r", "e", "a", "k", "u", "n", "l"}
def tokenize(w):  # greedy longest match; real vocabularies are learned
    out = []
    while w:
        i = max(i for i in range(1, len(w) + 1) if w[:i] in vocab)
        out.append(w[:i]); w = w[i:]
    return out
print(tokenize("unbreakable"))   # ['un', 'break', 'able']
```

## Watch Out
- Cost, context limits and rate limits are all in tokens. Non-English text, code and numbers often use more tokens per word.
- Do not expect character-level skills (counting letters, reversing strings): the model sees tokens.

## Key Takeaways
- Models read token IDs, not words or letters.
- Different models tokenize differently.
- Tokens, not words, drive cost and limits.

## Remember
Models read token IDs, not words or letters, and tokens drive cost and limits.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Hugging Face docs: tokenization algorithms (BPE worked example with hug/pug/pun/bun; may be text only)](https://huggingface.co/docs/transformers/tokenizer_summary) · credit: Hugging Face
