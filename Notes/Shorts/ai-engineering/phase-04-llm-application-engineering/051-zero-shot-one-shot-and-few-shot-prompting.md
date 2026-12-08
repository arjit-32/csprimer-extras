# Zero-Shot, One-Shot and Few-Shot Prompting

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#51)
- **Why it matters:** Examples inside the prompt are the cheapest way to steer format and behaviour without fine-tuning.

## Overview
Instructions alone can be vague about format and edge cases. Zero-shot gives only an instruction, one-shot adds one worked example, few-shot adds several. Examples are far cheaper than fine-tuning.

## How It Works
- Add input and output pairs before the real input.
- Examples teach format, tone and decision boundaries better than description.
- Pick diverse examples, include an edge case, keep the format identical.
- Models copy patterns: if every example says "positive", output skews.
- Each example costs tokens on every call.

## Example
```text
Classify the ticket as HR, IT or Finance.
Ticket: I forgot my VPN password -> IT
Ticket: When is payday? -> Finance
Ticket: How do I request parental leave? ->
```
- Expected output: `HR`. Two examples fix the label set and the one-word format.

## Watch Out
- Start zero-shot, and add examples only when accuracy or format needs them.
- Test on held-out inputs, and keep examples in a versioned file.

## Key Takeaways
- Show, do not just tell.
- A few diverse examples beat a paragraph of rules.
- Examples cost tokens, so add only what you need.

## Remember
Show, don't just tell.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [IBM: zero-shot vs few-shot prompting comparison figure](https://www.ibm.com/think/topics/zero-shot-vs-few-shot-prompting) · credit: IBM
- [Educative: zero-shot vs few-shot by example count and token cost](https://www.educative.io/courses/llm-bootcamp/zero-shot-vs-few-shot-prompting) · credit: Educative
