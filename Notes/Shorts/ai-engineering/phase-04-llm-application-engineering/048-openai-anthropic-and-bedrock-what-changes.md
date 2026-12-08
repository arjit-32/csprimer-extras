# OpenAI, Anthropic and Bedrock: What Changes?

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#48)
- **Why it matters:** Knowing which parts differ between providers tells you exactly what your abstraction layer must absorb.

## Overview
OpenAI, Anthropic and Bedrock all offer chat models, but their requests differ in small ways that cause bugs. Bedrock is an AWS service that hosts models from several vendors behind AWS auth and billing.

## How It Works
- **Auth:** API key for OpenAI and Anthropic. AWS credentials and IAM permissions for Bedrock.
- **System prompt:** a message with the `system` role in OpenAI Chat Completions, a top-level `system` field in Anthropic Messages, a `system` list in Bedrock Converse.
- **Limits:** `max_tokens` is required by Anthropic. Bedrock Converse puts it under `inferenceConfig.maxTokens`.
- **Operations:** errors, rate limits, regions and billing all differ.

## Example
- **OpenAI:** `messages=[{"role": "system", ...}, {"role": "user", ...}]`
- **Anthropic:** `system="...", messages=[{"role": "user", ...}], max_tokens=300`
- **Bedrock Converse:** `modelId=..., system=[{"text": ...}], messages=[...], inferenceConfig={"maxTokens": 300}`
- Check each SDK's current docs. Your adapter maps these shapes to your own types.

## Watch Out
- Choose on data residency, compliance and existing cloud contracts, not only price.
- Keep model names in config, and re-test behaviour: the same prompt can answer differently per model.

## Key Takeaways
- Same idea, different dialects.
- The differences are auth, request shape, features and limits.
- Your adapter layer absorbs them so the app never sees them.

## Remember
Same idea, different dialects: let the adapter translate.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [AWS docs: which APIs (Converse, Messages, OpenAI-compatible) Bedrock supports](https://docs.aws.amazon.com/bedrock/latest/userguide/models-api-compatibility.html) · credit: Amazon Web Services
