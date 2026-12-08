# Fine-Tuning vs Using a Pretrained Model

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#25)
- **Why it matters:** Choosing between prompting, retrieval and fine-tuning decides your cost, effort and quality; most apps need less training than people assume.

## Overview
Training a strong model from scratch needs huge data and compute, out of reach for most teams. Pretrained models already know a lot, so the question is how much adaptation your task needs. Instruct them with prompts and documents, or send them on a short specialization course (fine-tuning).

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
- Pretrained use: call the model as-is and steer it with prompts, examples and retrieved documents. Cheapest and fastest to start.
- Fine-tuning: continue training on your own examples so weights shift toward your task, style or format.
- Fine-tuning suits consistent tone, format or specialized behavior; it is poor for injecting fast-changing facts.
- Facts that change or must be cited belong to retrieval (RAG).
- Typical order: prompting, then retrieval, then fine-tuning only if a measured gap remains.

## Example
A decision sketch for the knowledge assistant:

- **Answers from current company documents**: Retrieval + pretrained model
- **Specific answer format**: Prompt with examples, or structured outputs
- **Consistent brand voice across thousands of replies**: Maybe fine-tuning
- **New narrow skill the model keeps failing at**: Fine-tuning candidate

Measure first with an evaluation set, then choose the cheapest approach that closes the gap.

## Watch Out
- Fine-tuning has upfront data, training and evaluation costs, and you redo it as base models change; some providers offer managed fine-tuning, so check yours for pricing and availability.
- Poor fine-tuning can cause forgetting of general abilities.
- Common mistake: fine-tuning to add knowledge; retrieval is usually better.
- Common mistake: fine-tuning with no evaluation set to prove improvement.

## Remember
Start with a pretrained model plus prompts and retrieval, and fine-tune only for style or behavior you have measured a gap in.

## Script Overview
- **Hook:** "Should you fine-tune? Probably not yet."
  - Show: Face-to-camera, then the decision diagram appearing.
- **Point 1:** "Start with a pretrained model, prompts and retrieval."
  - Show: Diagram, first two decisions highlighted.
- **Point 2:** "Fine-tune for style, format or narrow behavior, not fresh facts."
  - Show: Diagram, the fine-tune branch highlighted.
- **Point 3:** "Decide using an evaluation set, not a hunch."
  - Show: Text overlay: measured gap first.
- **Example:** "Current documents mean retrieval; brand voice might mean fine-tuning."
  - Show: The need-to-approach list from the Example section.
- **Takeaway:** "Fine-tune only after measuring a gap that prompts and retrieval cannot close."
  - Show: Face-to-camera, Remember line as a text overlay.
