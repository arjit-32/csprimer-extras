# What Is a Large Language Model, Really?

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#26)
- **Why it matters:** Every AI feature you build sits on one idea: an LLM is a next-token predictor, and knowing that explains both its power and its failures.

## Overview
Before LLMs, language software was a pile of rules or small task-specific models, each needing its own data and training. An LLM is one very large neural network trained to predict the next token, and it can do many language tasks from instructions in the prompt.

## How It Works
- Large means billions of parameters (learned numbers) trained on a very large text corpus.
- Pretraining: show text, hide the next token, adjust parameters to make the right token more likely, at huge scale.
- Most chat models are then tuned to follow instructions and behave safely, which is why they act like assistants, not raw autocomplete.
- Inference: parameters are frozen; given a prompt, the model outputs a probability for every possible next token, one is picked and appended, and the loop repeats.
- It produces plausible text, not verified truth; it is not a database and looks nothing up.

## Example
A toy next-word model built from counts. A real LLM replaces the counting table with a neural network, but the job is the same.
```python
from collections import Counter, defaultdict

text = "the cat sat on the mat the cat ran".split()
nxt = defaultdict(Counter)
for a, b in zip(text, text[1:]):
    nxt[a][b] += 1
print(nxt["the"].most_common())
```
Output: `[('cat', 2), ('mat', 1)]`. After "the", "cat" is most likely. A counting table sees one previous word; an LLM sees thousands of tokens of context and generalises to unseen text.

## Watch Out
- You usually call a hosted model through an API, paying per token without controlling the weights.
- Output is probabilistic, so test with many inputs and design for wrong answers.
- Common mistake: treating the model as a knowledge base; for company data, put the facts in the prompt (the idea behind RAG).
- Common mistake: assuming it knows recent events; training stops at a cutoff date.

## Remember
An LLM is a huge next-token predictor that gives plausible text, not guaranteed truth.

## Script Overview
- **Hook:** "What is ChatGPT really doing? Autocomplete, at enormous scale."
  - Show: Face-to-camera, then a phone keyboard suggestion bar.
- **Point 1:** "It is a huge neural network trained to predict the next token."
  - Show: Text overlay: billions of parameters, trained on text.
- **Point 2:** "Generation means predict, append, repeat."
  - Show: Text overlay: predict, append, repeat, as a looping arrow.
- **Point 3:** "It is plausible, not verified; it is not a database."
  - Show: Face-to-camera with text overlay: plausible is not true.
- **Example:** "A counting table predicts cat after the; an LLM does this with far more context."
  - Show: Terminal running the Example code and showing the output.
- **Takeaway:** "An LLM is a next-token predictor, so plausible is not the same as true."
  - Show: Face-to-camera, Remember line as a text overlay.
