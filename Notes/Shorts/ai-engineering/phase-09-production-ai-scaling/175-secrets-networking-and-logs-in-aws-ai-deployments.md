# Secrets, Networking and Logs in AWS AI Deployments

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#175)
- **Why it matters:** API keys, network exposure and log contents are the three most common ways AI deployments leak data.

## Overview
An AI service holds provider API keys, talks to databases and vector stores, and logs prompts that may contain private data. Without care, keys end up in git, databases are open to the internet, and logs become a copy of users' confidential questions. Ask: where do secrets live, who can reach what, and what do we write down?

## Diagram
```text
 internet
    |
    v
+---------------+     public subnet
| load balancer |
+-------+-------+
        |
--------+------------------------------  private subnets
        v
+---------------+    +---------------+    +------------------+
|  AI service   |--->| vector DB /   |    | secrets manager  |
|  (container)  |    | database      |    | (keys at startup)|
+-------+-------+    +---------------+    +------------------+
        | NAT / private endpoint --> model provider
```
*Only the load balancer is public; data stores sit in private subnets and keys come from a secrets manager.*

## How It Works
- **Secrets:** keep in a managed secrets service, fetch at startup or via injected environment, rotate periodically, never commit to git or bake into images.
- **Networking:** databases, vector stores and workers in private subnets with no public address; expose only the load balancer; security groups allow specific sources only.
- **Outbound access:** a controlled path to the model provider (e.g. NAT or private endpoint); restrict where it can call when possible.
- **Logs:** central logging of request IDs, latency, token counts and errors; redact or avoid raw prompts, answers and PII; set retention and access controls.

## Example
```python
# unsafe
log.info(f"prompt={prompt}")
# safer
log.info("llm_call", extra={"req_id": rid, "tokens": n, "ms": ms})
```
The first stores user content (maybe salaries, contracts) in logs many people can read; the second keeps the metrics needed for debugging and cost.

## Watch Out
- A public vector database endpoint with no auth.
- Rotate any key that has ever appeared in a log, repo or chat; use separate dev and prod keys.
- Prompt/response logging for evaluation should be sampled, access-controlled and time-limited.
- Alert on unusual spend and traffic, which often signals a leaked key.

## Remember
Secrets managed, networks private, logs boring.

## Script Overview
- **Hook:** "Three quiet ways AI apps leak: keys, networks and logs."
  - Show: Face-to-camera, then three text overlay icons labelled keys, network, logs.
- **Point 1:** "Keep secrets in a secrets manager and rotate them, never in git or images."
  - Show: Diagram: the secrets manager box.
- **Point 2:** "Put databases and vector stores in private subnets and expose only the load balancer."
  - Show: Diagram: the public and private subnet split.
- **Point 3:** "Log metrics, not raw prompts or PII."
  - Show: Side-by-side of the unsafe and safe log lines.
- **Example:** "The unsafe line logs the full prompt; the safe one logs request ID, tokens and latency."
  - Show: The Example code block with the unsafe line struck through.
- **Takeaway:** "Secrets managed, networks private, logs boring."
  - Show: Face-to-camera with the Remember line as a text overlay.
