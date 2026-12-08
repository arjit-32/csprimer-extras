# Fine-Tuning vs Using a Pretrained Model

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#25)
- **Why it matters:** Choosing between prompting, retrieval and fine-tuning decides your cost, effort and quality; most apps need less training than people assume.

## Overview
Training a strong model from scratch needs huge data and compute, out of reach for most teams. Pretrained models already know a lot, so the question is how much adaptation your task needs: instruct them with prompts and documents, or send them on a short specialization course (fine-tuning).

## Diagram
```text
Need to adapt a model?
  |
  v
Prompts + examples enough? --yes--> stop here
  | no
  v
Facts change or need citing? --yes--> add retrieval (RAG)
  | no
  v
Measured gap in style / format / skill? --yes--> fine-tune
  | no
  v
Keep the pretrained model as is
```
*Climb the ladder only as far as a measured gap requires.*

## How It Works
- Pretrained use: call the model as-is, steered by prompts, examples and retrieved documents. Cheapest and fastest.
- Fine-tuning: continue training on your own examples so weights shift toward your task, style or format.
- Fine-tuning suits consistent tone, format or specialized behavior; facts that change or need citing belong to retrieval.

## Example
For the knowledge assistant:

- **Answers from current company documents**: retrieval + pretrained model
- **Specific answer format**: prompt with examples
- **Consistent brand voice at scale, or a skill the model keeps failing**: fine-tuning candidate

Measure with an evaluation set first, then pick the cheapest approach that closes the gap.

## Watch Out
- Fine-tuning has upfront data, training and evaluation costs, and you redo it as base models change.
- Fine-tuning to add knowledge is the common mistake; retrieval is usually better. And without an evaluation set you can't prove it helped.

## Key Takeaways
- Order of effort: prompting, then retrieval, then fine-tuning.
- Fine-tune for behavior and style, retrieve for facts.
- Measure the gap before spending on training.

## Remember
Fine-tune for style and behavior; retrieve for facts.
