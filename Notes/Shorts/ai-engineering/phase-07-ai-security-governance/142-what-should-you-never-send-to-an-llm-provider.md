# What Should You Never Send to an LLM Provider?

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#142)
- **Why it matters:** Once data leaves for a third-party API it is subject to that provider's terms, retention and your legal obligations.

## Overview
Developers paste whatever helps the model into the prompt: credentials, full customer records, regulated data. Treat every external API call as sending data to a third party. Without a policy, you can violate contracts or regulations, and you cannot take the data back.

## How It Works
- Define data classes: public, internal, confidential, regulated (health, payment, government IDs) and secrets.
- Never send secrets (API keys, passwords, private keys, tokens); the model never needs them.
- Minimize: send only the fields the task needs and mask the rest. Regulated data may need a provider with specific contracts or a self-hosted model.
- Check provider terms: retention, training use of inputs, regional processing, certifications, signed data-processing agreements. Confirm in the vendor's current documentation, not from memory.
- Enforce with a gateway that scans outbound requests and blocks or redacts by policy.

## Example
Output: `False`. Real gateways use dedicated secret scanners and data classification; the point is enforcing policy before the request leaves your network.

```python
BLOCK = ["PRIVATE KEY", "api_key=", "password="]

def safe_to_send(text: str) -> bool:
    return not any(marker in text for marker in BLOCK)

print(safe_to_send("my password=abc123"))
```

## Watch Out
- Put a gateway between your app and every provider so policy lives in one place.
- Settle legal basis and contracts before sending regulated data; involve security and legal.
- Prefer minimization: IDs and summaries instead of full records.
- Common mistake: pasting production data into public chat tools for debugging.

## Remember
Classify data first, never send secrets, and send only the minimum the task needs.

## Script Overview
- **Hook:** "Every prompt you send is data handed to a third party. What must never go in?"
  - Show: Face-to-camera, then a text overlay: 'external API = third party'.
- **Point 1:** "Never send secrets: keys, passwords, tokens. The model never needs them."
  - Show: Text overlay: API keys, passwords, private keys.
- **Point 2:** "Classify your data, and send only the minimum fields the task needs."
  - Show: Text overlay: public, internal, confidential, regulated.
- **Point 3:** "Check provider terms, and enforce policy with a gateway that scans outbound requests."
  - Show: Text overlay: 'gateway scans outbound requests'.
- **Example:** "A prompt containing 'password=' is blocked before it leaves."
  - Show: The Python code block and its printed False.
- **Takeaway:** "Classify data first, never send secrets, and send only the minimum."
  - Show: Face-to-camera with the Remember line as a text overlay.
