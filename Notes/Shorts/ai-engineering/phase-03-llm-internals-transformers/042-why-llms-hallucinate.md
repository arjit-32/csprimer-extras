# Why LLMs Hallucinate

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#42)
- **Why it matters:** Hallucinations are the biggest reliability risk in AI products; understanding the cause tells you which fixes actually work.

## Overview
LLMs are trained to produce plausible text, not to check facts. When the model lacks knowledge it still must emit some next token, and a fluent wrong answer is often more likely than "I don't know".

## How It Works
- The training objective rewards plausible next tokens, not truth or admitting ignorance.
- Rare, private or recent facts were thin or absent in training, and training stops at a cutoff date.
- Knowledge is stored as blurry patterns in parameters, not retrievable records.
- Every step must choose a token, and one wrong token gets built upon.
- No method removes hallucination entirely; you reduce and measure it.

## Example
A grounded prompt that supplies facts and a way out.
```python
context = "Annual leave: 25 days (HR policy 2024)."
prompt = ("Answer only from the context. If the answer is not there, "
          'say "I don\'t know".\n\n'
          f"Context: {context}\n\nQuestion: How many sick days do we get?")
```
The context says nothing about sick days, so "I don't know" is correct. Test whether the model follows this; do not assume.

## Watch Out
- Ground answers in retrieved documents (RAG), show sources, and add eval questions with no answer in the data to measure fabrication.
- Do not trust confident tone or fluent citations; fabricated references look real. High-stakes uses need human review.

## Key Takeaways
- Hallucination is plausible continuation without facts.
- Fix it with grounding, a refusal path, and evaluation.
- It can be reduced, never eliminated.

## Remember
A hallucination is the model doing what it was trained for, so give it facts and a way to say "I don't know".
