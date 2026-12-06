# How an LLM Turns Text into Tokens

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#27)
- **Why it matters:** Models never see characters or words, only token IDs, and that shapes cost, limits, and odd failures like bad spelling or arithmetic.

## Overview
A neural network works on numbers, so text must be converted. Splitting by character makes sequences very long; splitting by whole word needs a gigantic vocabulary and fails on new words, typos and names. Subword tokenization keeps common words whole and splits rare ones into known pieces.

## Diagram
```text
text:  "unbreakable"
         |  split into known subword pieces
         v
tokens: [ un ] [ break ] [ able ]
         |       |         |
         v       v         v
ids:    [ 403 ] [ 9271 ] [ 540 ]    (made-up numbers)
         |
         v
model sees only IDs, each looked up as a vector
```
*The model never sees letters, only integer IDs.*

## How It Works
- Vocabulary: a fixed list of tens of thousands of tokens (word pieces, whole words, punctuation, single bytes or characters).
- It is learned by algorithms such as Byte Pair Encoding (BPE), which start small and repeatedly merge the most frequent neighbouring pairs.
- Encoding: split text into vocabulary pieces and map each to an integer ID; the model only sees IDs, each looked up in a table to get a vector.
- Decoding maps generated IDs back to text pieces and joins them.
- For English a token is often around three-quarters of a word, but it varies by tokenizer and language.

## Example
A toy greedy longest-match tokenizer. Real tokenizers learn their vocabulary from data, but the idea of known pieces is the same.
```python
vocab = {"un", "break", "able", "b", "r", "e", "a", "k", "u", "n", "l"}

def tokenize(word):
    out = []
    while word:
        for i in range(len(word), 0, -1):
            if word[:i] in vocab:
                out.append(word[:i]); word = word[i:]; break
        else:
            raise ValueError("unknown char")
    return out

print(tokenize("unbreakable"))   # ['un', 'break', 'able']
```
Each step takes the longest matching piece; single letters act as a fallback so any word can be split.

## Watch Out
- Different models use different tokenizers, so the same text gives different token counts.
- Cost, context limits and rate limits are all in tokens, not words; non-English text, code and numbers often use more tokens per word.
- Use the provider's token counter or tokenizer library instead of guessing.
- Common mistake: expecting character-level behaviour (counting letters, reversing strings); the model sees tokens.

## Remember
Models read token IDs, not words or letters, and tokens drive cost and limits.

## Script Overview
- **Hook:** "An LLM has never seen a single letter."
  - Show: Face-to-camera, then the word unbreakable on screen.
- **Point 1:** "Text is split into subword tokens, then mapped to integer IDs."
  - Show: The diagram, top to bottom.
- **Point 2:** "Subwords keep the vocabulary small yet handle any word."
  - Show: Text overlay: characters too long, words too many.
- **Point 3:** "Cost and limits are counted in tokens, not words."
  - Show: Text overlay: tokens, not words.
- **Example:** "Unbreakable splits into un, break, able."
  - Show: Terminal running the Example code and showing the list.
- **Takeaway:** "Models read tokens, not words; that explains cost and odd spelling failures."
  - Show: Face-to-camera, Remember line as a text overlay.
