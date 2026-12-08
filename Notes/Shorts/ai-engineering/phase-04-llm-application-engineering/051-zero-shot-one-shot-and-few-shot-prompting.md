# Zero-Shot, One-Shot and Few-Shot Prompting

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#51)
- **Why it matters:** Examples inside the prompt are the cheapest way to steer format and behaviour without fine-tuning.

## Overview
Instructions alone can be ambiguous about format or edge cases, and showing examples is faster and cheaper than training. Zero-shot gives only an instruction, one-shot adds one finished example, and few-shot adds several, including tricky ones.

## How It Works
- **Zero-shot:** instruction only; works for common tasks.
- **One-shot / few-shot:** add input and output pairs before the real input.
- Examples teach format, tone and decision boundaries more reliably than description.
- Choose diverse examples, include an edge case, and keep the format identical.
- Models can copy surface patterns: if every example is "positive", output may skew.
- Each example costs tokens on every call.

## Example
```python
prompt = '''Classify the ticket as HR, IT or Finance.
Ticket: I forgot my VPN password -> IT
Ticket: When is payday? -> Finance
Ticket: How do I request parental leave? ->'''
```
Expected model output: `HR`. Two examples fix the label set and output format, and ending with `->` invites a one-word completion. Test on held-out tickets rather than trusting one run.

## Watch Out
- Start zero-shot and add examples only when format or accuracy needs it.
- Keep examples in a versioned file, not scattered strings; for harder tasks select examples similar to the input.
- Common mistake: examples that contradict the instructions.
- Prefer structured output features (#54) for format when available.

## Remember
Show, don't just tell: a couple of good examples steer the model better than a paragraph of rules.

## Script Overview
- **Hook:** "Want better output without fine-tuning? Show the model examples."
  - Show: face-to-camera with a prompt containing examples.
- **Point 1:** "Zero-shot is instruction only; one-shot and few-shot add input-output pairs."
  - Show: text overlay: 0, 1 and several examples.
- **Point 2:** "Pick diverse examples, include an edge case, and keep the format identical."
  - Show: the code block's two labelled tickets.
- **Point 3:** "Examples cost tokens on every call and can skew the output."
  - Show: text overlay: tokens per call, label skew.
- **Example:** "Two labelled tickets set the format, and the third is for the model to complete."
  - Show: the code block, highlighting the final arrow.
- **Takeaway:** "Show, don't just tell."
  - Show: face-to-camera with the Remember line overlaid.
