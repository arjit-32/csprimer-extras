# Secrets, Networking and Logs in AWS AI Deployments

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#175)
- **Why it matters:** API keys, network exposure and log contents are the three most common ways AI deployments leak data.

## Overview
An AI service holds provider keys, talks to databases and vector stores, and handles prompts full of private data. Ask three questions: where do secrets live, who can reach what, and what do we write down?

## Diagram
```text
 internet --> load balancer            (public subnet)
 ---------------------------------------------------
              AI service --> vector DB / database
                  |     \--> secrets manager (keys)
                  \--> NAT or private endpoint --> model provider
                                       (private subnets)
```
*Only the load balancer is public. Data stores sit in private subnets.*

## How It Works
- **Secrets:** keep them in a managed secrets service, fetch at startup, rotate. Never commit them or bake them into images.
- **Network:** databases and workers in private subnets with no public address. Security groups allow specific sources only.
- **Logs:** record request IDs, latency, token counts and errors. Avoid raw prompts, answers and PII.

## Example
```python
# unsafe: stores user content in logs many people can read
log.info(f"prompt={prompt}")
# safer: keeps what debugging and cost need
log.info("llm_call", extra={"req_id": rid, "tokens": n, "ms": ms})
```

## Watch Out
- A public vector database endpoint with no auth.
- Any key that ever appeared in a log, repo or chat must be rotated.

## Key Takeaways
- Keys live in a secrets manager, never in code, images or logs.
- Only the load balancer is public.
- Log metrics, not user content.

## Remember
Secrets managed, networks private, logs boring.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [AWS VPC example: web and database servers in public and private subnets](https://docs.aws.amazon.com/vpc/latest/userguide/vpc-example-web-database-servers.html) · credit: AWS Documentation
