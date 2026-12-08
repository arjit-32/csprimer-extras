# When Should You Fine-Tune a Model?

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#45)
- **Why it matters:** Fine-tuning is expensive and often the wrong first move, so knowing when it beats prompting or RAG saves time and money.

## Overview
Fine-tuning continues training on your own examples to bake in behaviour such as tone, format or a narrow skill. It teaches how to behave, not reliably what is true.

## Diagram
```text
wrong or missing instructions?        --> 1. PROMPT (+ few-shot)
missing or fresh facts?               --> 2. RAG
wrong style / strict format / need
a small cheap model?                  --> 3. FINE-TUNE
cost and effort rise as you go down
```
*Try the cheapest fix first; fine-tune last.*

## How It Works
- Prompting with clear instructions and few-shot examples fixes many problems for free.
- RAG supplies company or fresh knowledge, which stays updatable and traceable.
- Fine-tune for consistent style, strict output format, or a small model matching a bigger one on a narrow task.
- Data: hundreds to thousands of high-quality input-output pairs. LoRA trains small added matrices and is far cheaper than updating all weights.

## Example
One training example in a common chat format (exact formats differ by provider).
```json
{"messages": [
  {"role": "user", "content": "Summarise: Leave request approved for 3 days."},
  {"role": "assistant", "content": "APPROVED | 3 days"}]}
```
A training file has many such lines, plus a held-out set to evaluate.

## Watch Out
- Do not fine-tune to add facts: the model may still hallucinate them, and they go stale.
- Beat a strong prompt baseline on a fixed eval set first, and budget for data, evaluation and retraining.

## Key Takeaways
- Prompt for instructions, RAG for facts, fine-tune for behaviour.
- Fine-tuning is the last and costliest step.
- Always evaluate against a prompt baseline.

## Remember
Prompt for instructions, RAG for facts, fine-tune for behaviour, and in that order.
