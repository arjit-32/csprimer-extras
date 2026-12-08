# OpenAI, Anthropic and Bedrock: What Changes?

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#48)
- **Why it matters:** Knowing which parts differ between providers tells you exactly what your abstraction layer must absorb.

## Overview
OpenAI, Anthropic and Bedrock all expose chat-style models, but request shapes, auth, features and limits differ. Direct providers sell their own models; Bedrock is a cloud service hosting models from several vendors behind AWS auth and billing. A "simple switch" without knowing the differences turns into subtle bugs.

## How It Works
- **Authentication:** API keys for direct providers; AWS credentials and IAM permissions for Bedrock.
- **Request shape:** how the system prompt is passed, message formats and parameter names differ.
- **Response shape:** where the text, tool calls and usage live differs.
- **Features:** tool calling, structured output, caching and streaming exist in many places with different names and details.
- **Operations:** rate limits, regions, errors and pricing differ; check each provider's current docs, as they change often.
- Bedrock adds enterprise angles such as IAM, VPC endpoints and regional data residency.

## Example
A conceptual comparison (no real API fields, which vary by version):

- **Auth**: Direct provider: API key; Bedrock: AWS credentials, IAM
- **Models**: Direct provider: One vendor's; Bedrock: Several vendors'
- **Billing**: Direct provider: Provider account; Bedrock: AWS bill
- **Errors**: Direct provider: Provider-specific; Bedrock: AWS-style exceptions

Your adapter maps each row to your own types (#47). Read the current SDK docs rather than trusting memory.

## Watch Out
- Pick based on data residency, compliance, existing cloud contracts and model availability, not only price.
- Test behaviour, not just API shape: the same prompt can give different output on different models.
- Keep model names and capabilities in config, not code.
- Common mistake: assuming parameters like temperature or token limits mean exactly the same everywhere.

## Remember
Same idea, different dialects: your adapter must absorb auth, shapes, features and limits.

## Script Overview
- **Hook:** "Switching LLM providers is never just a base-URL change."
  - Show: face-to-camera with a crossed-out base URL as text overlay.
- **Point 1:** "Direct providers use API keys; Bedrock uses AWS credentials and IAM."
  - Show: the first row of the comparison list.
- **Point 2:** "Request and response shapes, features, limits and errors all differ."
  - Show: text overlay listing the differences.
- **Point 3:** "Bedrock hosts several vendors' models with AWS billing and data-residency options."
  - Show: the Models and Billing rows of the list.
- **Example:** "The comparison list doubles as a checklist for your adapter."
  - Show: the list from the Example section on screen.
- **Takeaway:** "Absorb the differences in one adapter and keep model names in config."
  - Show: face-to-camera with the Remember line overlaid.
