# When Should You Cache an LLM Response?

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#185)
- **Why it matters:** Caching is a big cost and latency win for some queries and a source of stale or wrong answers for others.

## Overview
LLM calls are slow and billed per token, and many users ask the same things. But answers can be time-sensitive or personal. Cache what is expensive, repeated and stable.

## How It Works
- **Exact-match cache:** same normalized input returns the stored output. Simple and safe when keys are right.
- **Semantic cache:** similar questions match by embedding similarity. Higher hit rate, but wrong-match risk, so use a strict threshold.
- **Provider prompt caching:** some providers discount a repeated prompt prefix. Put stable content first, variable content last. Check current rules.
- **Component caches:** cache embeddings, retrieval results and tool outputs instead of final answers.

## Example
```text
"How do I reset my password?"    yes, long TTL
"Summarize policy X"             yes, invalidate on doc update
"What is my leave balance?"      no: personal and live
"Latest incident status"         short TTL or no
```
- Pick the TTL from how fast the underlying data changes.

## Watch Out
- Measure hit rate and money saved. A low hit rate is just complexity.
- Scope every cache by identity as in the previous short, and do not cache errors or refusals.

## Key Takeaways
- Cache expensive, repeated, stable queries.
- Skip personal, live or one-off ones.
- Tie invalidation to data versions.

## Remember
Cache what is expensive, repeated and stable. Never what is personal or volatile.
