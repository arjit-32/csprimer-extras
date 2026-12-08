# Rate Limits vs Quotas: Know the Difference

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#179)
- **Why it matters:** Mixing up rate limits and quotas leads to wrong fixes: backoff will not help when a quota is exhausted.

## Overview
Rate limits and quotas both limit usage but need different handling. Confusing them causes wrong error handling and surprise outages. For your own product you need both, to protect cost and fairness between users.

## How It Works
- A rate limit controls speed: how much per short window (such as requests per minute). A quota controls total volume over a longer period (tokens per month, or a budget). Think speed limit versus fuel tank.
- Exceeding a rate limit gives an error you can retry after a delay; an exhausted quota will not recover by retrying until it resets or is raised.
- Providers impose both (requests and tokens per minute, plus spend limits).
- On your side, apply per-user and per-tenant rate limits (abuse, fairness) and quotas (cost, plan tiers).
- Common rate-limit algorithms: fixed window, sliding window, and token bucket (allows short bursts).

## Example
Token bucket, capacity 10, refill 1 per second:

- **Start**: 10 tokens
- **Burst of 10 requests**: 0 tokens, all allowed
- **11th request immediately**: rejected (429)
- **Wait 3 seconds**: 3 tokens, 3 more allowed

A monthly quota is simply a counter of total tokens used, compared with a plan cap.

## Watch Out
- Return clear errors: rate limited (retry later, with a retry-after hint) versus quota exceeded (upgrade or wait for reset).
- Count tokens, not just requests; one huge prompt costs far more than a tiny one.
- Never retry forever on a quota error.
- Set provider-side spend alerts as a safety net, and show users their usage.

## Remember
A rate limit is a speed limit you wait out; a quota is a fuel tank that stays empty until it resets.

## Script Overview
- **Hook:** "Rate limit and quota sound alike, but retrying only fixes one of them."
  - Show: face-to-camera with two error messages as text overlay
- **Point 1:** "A rate limit controls speed per short window, so wait and retry."
  - Show: text overlay: speed limit sign, requests per minute
- **Point 2:** "A quota caps total volume over a long period, so retrying will not help."
  - Show: text overlay: empty fuel tank, tokens per month
- **Point 3:** "Apply both per user and tenant, and count tokens, not just requests."
  - Show: text overlay: per-user limit, per-tenant quota, tokens
- **Example:** "A token bucket of ten: a burst empties it, and the eleventh request gets a 429."
  - Show: the token bucket steps from the Example list, animated as a counter
- **Takeaway:** "A rate limit is a speed limit; a quota is a fuel tank."
  - Show: face-to-camera with the Remember line as text overlay
