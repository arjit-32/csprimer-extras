# Choose the Right AWS Runtime for an AI API

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#173)
- **Why it matters:** The runtime you pick decides your cost, scaling behavior, cold starts and operational burden.

## Overview
AWS offers many ways to run code, and an AI API has special traits: long slow model calls, bursty traffic, large dependencies and sometimes GPUs. A wrong choice means surprise bills, timeouts or constant operations work. The skill is matching workload to runtime, not memorizing services.

## How It Works
- **Lambda (functions):** pay per invocation, scales to zero, good for spiky or low traffic. Watch maximum execution time, cold starts and package size; long streaming or slow agent runs may not fit.
- **ECS/Fargate (containers):** run your Docker image without managing servers; steady traffic, long requests and streaming fit well.
- **EC2 or managed GPU hosting:** needed to self-host models (e.g. with vLLM); you pay while the machine runs.
- **Hosted model API (Bedrock or an external provider):** no GPU on your side; your runtime only orchestrates and waits.
- Decide by request duration, traffic shape, dependency size, GPU need and team ops capacity.

## Example
Decision table for the knowledge assistant:
- Rare internal tool, short calls: Lambda.
- Steady chat API with streaming: containers on Fargate.
- Self-hosted open model: GPU instances.
- Check current service limits in AWS docs before deciding; they change over time.

## Watch Out
- Choosing Lambda and then hitting time limits on slow agent workflows.
- Most AI APIs calling hosted models are I/O-bound, so cheap CPU containers work; do not buy GPUs you do not need.
- Scale on concurrency or request count, not only CPU, since waiting on the model uses little CPU.
- Cold starts hurt interactive chat (keep minimum warm instances if needed); put long jobs in a queue and workers instead of holding an HTTP request open.

## Remember
Choose by duration, traffic shape and who will operate it, not by what is trendy.

## Script Overview
- **Hook:** "Lambda, Fargate or a GPU box? Pick wrong and you pay for it."
  - Show: Face-to-camera with three text overlay labels.
- **Point 1:** "There are three levels of control: functions, containers and virtual machines."
  - Show: Overlay: Lambda, Fargate, EC2 as three stacked labels.
- **Point 2:** "Lambda suits spiky short work; Fargate suits steady, long or streaming requests."
  - Show: Overlay: short and spiky versus steady and streaming.
- **Point 3:** "GPUs are only for self-hosted models; hosted APIs need just cheap CPU."
  - Show: Text overlay: 'waiting on the model uses little CPU'.
- **Example:** "A rare tool on Lambda, a chat API on Fargate, an open model on GPU instances."
  - Show: The decision list from the Example on screen.
- **Takeaway:** "Choose by duration, traffic shape and who operates it, not by trend."
  - Show: Face-to-camera with the Remember line as a text overlay.
