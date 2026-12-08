# Choose the Right AWS Runtime for an AI API

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#173)
- **Why it matters:** The runtime you pick decides your cost, scaling behavior, cold starts and operational burden.

## Overview
An AI API has odd traits: long slow model calls, bursty traffic, big dependencies and sometimes GPUs. The skill is matching the workload to the runtime, not memorizing services.

## How It Works
- **Lambda:** pay per invocation, scales to zero, good for spiky or low traffic. It has a 15-minute cap and cold starts.
- **ECS/Fargate:** runs your Docker image without servers to manage. Fits steady traffic, long requests and streaming.
- **EC2 with GPUs:** only if you self-host models (for example with vLLM). You pay while it runs.
- **Hosted model API (Bedrock or a provider):** no GPU on your side; your runtime just orchestrates and waits.

## Example
```text
Rare internal tool, short calls   -> Lambda
Steady chat API with streaming    -> Fargate
Self-hosted open model            -> GPU instances
```
- Check current AWS service limits before deciding. They change.

## Watch Out
- Most AI APIs calling hosted models are I/O-bound. Cheap CPU containers are enough, so do not buy GPUs you do not need.
- Long jobs belong in a queue with workers, not in an open HTTP request.

## Key Takeaways
- Choose by request duration, traffic shape and who operates it.
- Lambda for spiky and short, containers for steady and long, GPUs only for self-hosting.
- Scale on concurrency or request count, not CPU alone.

## Remember
Pick the runtime for the workload, not because it is trendy.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [AWS decision guide: Fargate or Lambda?](https://docs.aws.amazon.com/decision-guides/latest/fargate-or-lambda/fargate-or-lambda.html) · credit: AWS Documentation
