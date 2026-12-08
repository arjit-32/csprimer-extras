# When Should You Fine-Tune a Model?

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#45)
- **Why it matters:** Fine-tuning is expensive and often the wrong first move, so knowing when it beats prompting or RAG saves time and money.

## Overview
Sometimes a general model has the wrong tone, wrong output format, or is weak at a narrow task. Fine-tuning continues training on your own examples to bake in behaviour. It teaches how to behave, not reliably what is true.

## Diagram
```text
Problem with model output?
  |
  +-- wrong or missing instructions? --> 1. PROMPT (+ few-shot)
  |
  +-- missing or fresh facts?        --> 2. RAG
  |
  +-- wrong style / strict format /
      need a small cheap model?      --> 3. FINE-TUNE
                                          (good examples + eval)

 Cost and effort rise as you go down.
```
*Try the cheapest fix first; fine-tune last.*

## How It Works
- **Start with prompting:** clear instructions and few-shot examples fix many problems at no training cost.
- **Add RAG** for company or fresh knowledge; facts stay updatable and traceable.
- **Fine-tune** for consistent style, strict output format, domain behaviour, or a small cheap model matching a bigger one on a narrow task, given good examples.
- **Data:** hundreds to thousands of high-quality input-output pairs; quality beats quantity.
- **Methods:** full fine-tuning updates all weights; parameter-efficient methods such as LoRA train small added matrices and are far cheaper.
- **Risks:** degraded general ability, outdated facts baked in, retraining when needs change, and the need to evaluate before and after.

## Example
```python
import json

example = {"messages": [
    {"role": "user", "content": "Summarise: Leave request approved for 3 days."},
    {"role": "assistant", "content": "APPROVED | 3 days"},
]}
print(json.dumps(example))
```
One training example in a common chat format (exact formats differ by provider and tool). A training file has many such lines, plus a held-out set to evaluate.

## Watch Out
- Fine-tuning does not replace RAG for company knowledge; they solve different problems.
- Budget for data creation, training runs, evaluation and retraining, not just the training bill.
- Always compare against a strong prompt baseline on a fixed evaluation set first.
- Common mistake: fine-tuning to add facts. The model may still hallucinate them, and they go stale.

## Remember
Prompt for instructions, RAG for facts, fine-tune for behaviour, and in that order.

## Script Overview
- **Hook:** "Fine-tuning is usually the wrong first move."
  - Show: face-to-camera, then the Diagram's title line.
- **Point 1:** "Prompting gives instructions, RAG supplies facts, and fine-tuning shapes behaviour."
  - Show: the Diagram's three numbered branches.
- **Point 2:** "Fine-tune only when you have good examples and a prompt baseline that falls short."
  - Show: text overlay: examples plus baseline plus eval.
- **Point 3:** "LoRA is cheaper than full fine-tuning, but budget for data and evaluation."
  - Show: text overlay: LoRA versus full fine-tune.
- **Example:** "One chat-format training example maps a request to "APPROVED | 3 days"."
  - Show: the code block and its printed JSON line.
- **Takeaway:** "Prompt for instructions, RAG for facts, fine-tune for behaviour."
  - Show: face-to-camera with the Remember line overlaid.
