# Rate Limits vs Quotas: Know the Difference

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#179)
- **Why it matters:** Mixing up rate limits and quotas leads to wrong fixes: backoff will not help when a quota is exhausted.

## Overview
A rate limit controls speed: how much per short window, like requests per minute. A quota controls total volume over a longer period, like tokens per month. Speed limit versus fuel tank.

## How It Works
- Hit a rate limit and you can retry after a short delay. Exhaust a quota and retrying is useless until it resets or is raised.
- Providers impose both: requests and tokens per minute, plus spend limits.
- On your side, apply per-user and per-tenant rate limits for fairness and quotas for cost and plan tiers.
- Token bucket is a common algorithm because it allows short bursts.

## Example
```text
Bucket capacity 10, refill 1 token/sec
burst of 10 requests   -> all allowed (0 left)
11th request now       -> rejected (429)
wait 3 seconds         -> 3 more allowed
```
- A monthly quota is just a counter of tokens used, compared with a plan cap.

## Watch Out
- Return distinct errors: rate limited (retry-after) versus quota exceeded (upgrade or wait).
- Count tokens, not just requests. One huge prompt costs far more than a tiny one.

## Key Takeaways
- Rate limit means slow down. Quota means you are out.
- Retry rate limits with backoff, never retry a quota error forever.
- Set spend alerts and show users their usage.

## Remember
A rate limit is a speed limit you wait out. A quota is a fuel tank that stays empty until it resets.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Token Bucket Algorithm Explained (walkthrough with diagrams)](https://dev.to/0xtanzim/token-bucket-algorithm-explained-4ceo) · credit: 0xtanzim / DEV Community
