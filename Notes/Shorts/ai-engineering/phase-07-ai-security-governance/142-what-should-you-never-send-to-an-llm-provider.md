# What Should You Never Send to an LLM Provider?

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#142)
- **Why it matters:** Once data leaves for a third-party API it is subject to that provider's terms, retention and your legal obligations.

## Overview
Every external API call sends data to a third party, and you cannot take it back. Without a policy, pasting credentials, full customer records or regulated data into prompts can breach contracts or regulations.

## How It Works
- Classify data: public, internal, confidential, regulated (health, payment, government IDs), secrets.
- Never send secrets (API keys, passwords, private keys, tokens). The model never needs them.
- Minimize: send only the fields the task needs. Regulated data may need specific contracts or a self-hosted model.
- Check the provider's current terms for retention, training use, regions and data-processing agreements. Do not rely on memory.

## Example
```python
BLOCK = ["PRIVATE KEY", "api_key=", "password="]

def safe_to_send(text: str) -> bool:
    return not any(marker in text for marker in BLOCK)

safe_to_send("my password=abc123")   # False
```
- Real gateways use dedicated secret scanners and data classification. The point is enforcing policy before the request leaves.

## Watch Out
- Put a gateway in front of every provider so policy lives in one place.
- Never paste production data into public chat tools for debugging.

## Key Takeaways
- Classify data before it goes in a prompt.
- Secrets never go to a model.
- Send IDs and summaries, not full records.

## Remember
Classify data first, never send secrets, and send only the minimum the task needs.
