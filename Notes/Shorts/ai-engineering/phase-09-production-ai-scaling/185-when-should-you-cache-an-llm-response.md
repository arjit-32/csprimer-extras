# When Should You Cache an LLM Response?

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#185)
- **Why it matters:** Caching is a big cost and latency win for some queries and a source of stale or wrong answers for others.

## Overview
LLM calls are slow and billed per token, and many users ask the same things. But answers can be non-deterministic, time-sensitive or personalized, so you need rules for what is safe and worthwhile to cache. Cache what is expensive, repeated and stable.

## How It Works
- **Exact-match cache:** the same normalized input returns the stored output; simple and safe when keys are right.
- **Semantic cache:** similar questions match by embedding similarity; higher hit rate but risk of wrong matches, so use a strict threshold and evaluate it.
- **Provider prompt caching:** some providers discount a repeated long prompt prefix; put stable content (system prompt, documents) first and variable content last. Check the provider's current rules.
- **Component caches:** cache embeddings, retrieval results and tool outputs instead of final answers.
- Choose the TTL from how fast the underlying data changes.

## Example
- **FAQ: "How do I reset my password?"**: Yes, long TTL
- **"Summarize policy X" (doc rarely changes)**: Yes, invalidate on doc update
- **"What is my leave balance?"**: No, personal and live
- **"Latest incident status"**: Short TTL or no
- **Creative generation**: Usually no

## Watch Out
- Measure hit rate and money saved; a low hit rate means the cache is just complexity.
- Invalidation is the hard part: tie it to data versions.
- Do not cache errors or refusals; at non-zero temperature a cached answer is just one sample, usually fine.
- Apply the same identity and permission scoping from #184 to every cache.

## Remember
Cache what is expensive, repeated and stable, and never what is personal, volatile or rarely repeated.

## Script Overview
- **Hook:** "Caching can cut your LLM bill, or serve stale wrong answers."
  - Show: face-to-camera with a text overlay: cheaper or wrong
- **Point 1:** "Choose exact-match, semantic, provider prompt caching or component caches."
  - Show: text overlay: the four cache types as a list
- **Point 2:** "Cache expensive, repeated, stable requests; skip personal, live or creative ones."
  - Show: the Example list as a yes or no checklist
- **Point 3:** "Set TTLs from how fast data changes, and invalidate on updates."
  - Show: text overlay: TTL from data change rate
- **Example:** "A password-reset FAQ is cached long; my leave balance is never cached."
  - Show: the Example list, with a green tick and a red cross
- **Takeaway:** "Cache expensive, repeated, stable answers only."
  - Show: face-to-camera with the Remember line as text overlay
