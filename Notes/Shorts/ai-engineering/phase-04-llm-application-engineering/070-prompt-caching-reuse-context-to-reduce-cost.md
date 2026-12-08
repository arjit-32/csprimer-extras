# Prompt Caching: Reuse Context to Reduce Cost

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#70)
- **Why it matters:** If most of your prompt is identical across requests, caching it can cut cost and latency on that part.

## Overview
Many apps resend the same long system prompt, documents or tool definitions on every call. Prompt caching lets the provider reuse the processing of that repeated prefix, which makes it cheaper and faster.

## Diagram
```text
Req 1: [ system | tools | docs ] [ question A ]
         \__ stable prefix, cached __/   changes
Req 2: [ system | tools | docs ] [ question B ]   <- cache hit
Bad:   [ today's date ][ system | tools | docs ]  <- nothing reused
```
*The cache matches a prefix, so stable content goes first.*

## How It Works
- It is a prefix match: the first changed token breaks the cache after that point.
- Put stable content first (system prompt, tools, reference docs) and variable content last.
- Cached input is billed at a reduced rate and entries expire after a short time.
- Some providers cache automatically, others need the prefix marked. Check current rules.

## Example
```python
messages = [
  {"role": "system", "content": LONG_POLICY_TEXT},   # stable, cacheable
  {"role": "user", "content": f"Question: {q}"},     # changes, last
]
```
- Putting today's date at the top of `LONG_POLICY_TEXT` would break the cache on every call.

## Watch Out
- Check cache-hit metrics in the usage data your provider returns.
- Low-traffic features may see few hits, since entries expire.

## Key Takeaways
- Caching reuses an identical prefix.
- Stable first, variable last.
- Verify hits in usage data.

## Remember
Stable first, variable last.
