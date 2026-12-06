# Prompt Caching: Reuse Context to Reduce Cost

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#70)
- **Why it matters:** If most of your prompt is identical across requests, caching it can cut cost and latency on that part.

## Overview
Many apps resend the same long system prompt, documents or tool definitions on every call. Reprocessing identical text wastes compute, which providers pass on as cost and latency. Prompt caching lets the provider reuse earlier work.

## Diagram
```text
Request 1: [ system prompt | tool defs | docs ] [ question A ]
             \_______ stable prefix, cached _______/   changes

Request 2: [ system prompt | tool defs | docs ] [ question B ]
             \_______ cache hit: cheaper, faster ___/

Bad:       [ today's date ][ system prompt | tool defs | docs ]
             ^ first token differs, so nothing after it is reused
```
*The cache matches a prefix, so stable content must come first.*

## How It Works
- Providers that support it reuse processing of a repeated prompt prefix.
- It is a prefix match: identical content must come first, and the first changed token breaks the cache after that point.
- So put stable content first (system prompt, tool definitions, reference documents) and changing content last (user question).
- Cached input is typically billed at a reduced rate, and entries expire after a short time. Some providers cache automatically, others need the cacheable part marked; check current rules, minimum sizes and prices.
- It affects input processing only, not output.

## Example
A prompt layout, not an API call:

```python
messages = [
    {"role": "system", "content": LONG_POLICY_TEXT},   # stable -> cacheable
    {"role": "user", "content": f"Question: {q}"},      # changes -> last
]
# Bad: putting today's date or user name at the top of
# LONG_POLICY_TEXT changes the prefix and breaks the cache.
```

Everything before the first difference can be reused, so put timestamps and per-user data after the stable part.

## Watch Out
- Biggest wins: long system prompts, shared documents, tool definitions, multi-turn chats.
- Check cache-hit metrics in the usage data your provider returns.
- Avoid casual prefix changes; version prompts deliberately (#53).
- Caches expire, so low-traffic features may see few hits; variable data at the top is the classic mistake.

## Remember
Stable first, variable last.

## Script Overview
- **Hook:** "You resend the same 10,000-token policy on every request and pay full price."
  - Show: Face-to-camera, then the text 'Same 10,000 tokens x every request' on screen.
- **Point 1:** "Prompt caching reuses the provider's work on a repeated prompt prefix."
  - Show: Diagram: request 1 and request 2 rows.
- **Point 2:** "It is a prefix match. The first changed token breaks the cache after it."
  - Show: Diagram: the Bad row with the date on top.
- **Point 3:** "Rules, minimum sizes, expiry and prices differ by provider, so check the docs."
  - Show: Text overlay: 'Check your provider's cache rules'.
- **Example:** "Policy text on top and the question last; a timestamp on top kills the cache."
  - Show: Code block from Example, highlighting the comment about the date.
- **Takeaway:** "Stable first, variable last."
  - Show: Face-to-camera with the Remember line as a text overlay.
