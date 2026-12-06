# Why LLMs Hallucinate

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#42)
- **Why it matters:** Hallucinations are the biggest reliability risk in AI products; understanding the cause tells you which fixes actually work.

## Overview
LLMs are trained to produce plausible text, not to check facts. When the model lacks knowledge it still must emit some next token, and a fluent wrong answer is often more likely than "I don't know". The result is confident invented policies, citations or numbers.

## How It Works
- **Training objective:** reward is for predicting plausible next tokens, not for being true or admitting ignorance.
- **Knowledge gaps:** rare, private or recent facts were absent or thin in training data, and training ends at a cutoff date.
- **Compression:** knowledge lives as patterns in parameters, not retrievable records, so details blur.
- **Forced to continue:** at every step some token must be chosen, and a wrong one can be built upon.
- **Mitigations:** ground answers in sources (RAG), tell the model to answer only from context and say when it does not know, ask for citations to check, use lower temperature for factual work, verify automatically where possible, and measure the rate with evaluation. No method removes hallucination entirely.

## Example
```python
context = "Annual leave: 25 days (HR policy 2024)."
question = "How many sick days do we get?"
prompt = (
    "Answer only from the context. If the answer is not there, say \"I don't know\".\n\n"
    f"Context: {context}\n\nQuestion: {question}"
)
print(prompt)
```
A grounded prompt that supplies facts and a way out. The context says nothing about sick days, so "I don't know" is correct; whether a model follows this reliably must be tested, not assumed.

## Watch Out
- Ground answers in retrieved company documents and show sources so users can verify.
- Allow and test for refusal; add evaluation questions with no answer in the data to measure fabrication.
- High-stakes uses (legal, medical, finance) need human review or hard checks.
- Common mistake: trusting confident tone or fluent citations. Fabricated references look real.

## Remember
A hallucination is the model doing exactly what it was trained for, continuing text plausibly, so give it facts and a way to say "I don't know".

## Script Overview
- **Hook:** "Your AI assistant just invented a company policy, confidently."
  - Show: a mock chat showing a made-up sick-day policy.
- **Point 1:** "LLMs are trained to produce plausible text, not true text."
  - Show: text overlay: plausible is not the same as true.
- **Point 2:** "Gaps in training data and forced next-token choices produce fluent falsehoods."
  - Show: text overlay listing cutoff date, rare facts, forced to continue.
- **Point 3:** "Ground answers with RAG, allow "I don't know", and evaluate; nothing removes it fully."
  - Show: text overlay of the three mitigations.
- **Example:** "The context has no sick-day info, and the prompt tells the model to say so."
  - Show: the code block and its printed prompt.
- **Takeaway:** "Hallucination is plausibility without truth, so supply facts and a way to say "I don't know"."
  - Show: face-to-camera with the Remember line overlaid.
