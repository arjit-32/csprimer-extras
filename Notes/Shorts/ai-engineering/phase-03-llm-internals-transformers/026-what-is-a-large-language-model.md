# What Is a Large Language Model, Really?

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#26)
- **Why it matters:** Every AI feature you build sits on one idea: an LLM is a next-token predictor, and knowing that explains both its power and its failures.

## Overview
An LLM is one very large neural network trained to predict the next token. That single skill lets it translate, summarise and write code from instructions in the prompt, with no task-specific model.

## How It Works
- Large means billions of parameters (learned numbers) trained on a huge text corpus.
- Pretraining: show text, hide the next token, nudge the parameters to make the right token more likely.
- Chat models are then tuned to follow instructions, so they act like assistants, not raw autocomplete.
- Inference: parameters are frozen; the model scores every possible next token, one is picked and appended, and the loop repeats.

## Example
A toy next-word model built from counts. A real LLM replaces the table with a neural network that sees thousands of tokens of context.
```python
from collections import Counter, defaultdict

text = "the cat sat on the mat the cat ran".split()
nxt = defaultdict(Counter)
for a, b in zip(text, text[1:]):
    nxt[a][b] += 1
print(nxt["the"].most_common())   # [('cat', 2), ('mat', 1)]
```

## Watch Out
- It produces plausible text, not verified truth. It is not a database and looks nothing up, so put company facts in the prompt (the idea behind RAG).
- Training stops at a cutoff date, so it does not know recent events.

## Key Takeaways
- An LLM is a huge next-token predictor.
- Plausible is not the same as true.
- Give it the facts it needs in the prompt.

## Remember
An LLM is a huge next-token predictor that gives plausible text, not guaranteed truth.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Microsoft Learn: language models and tokens (simplified diagrams)](https://learn.microsoft.com/en-in/training/modules/fundamentals-generative-ai/3-language-models) · credit: Microsoft Learn
- [Sebastian Raschka: next token prediction FAQ](https://sebastianraschka.com/faq/docs/next-token-prediction.html) · credit: Sebastian Raschka
