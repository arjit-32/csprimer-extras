# System Prompts vs User Prompts

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#49)
- **Why it matters:** Message roles decide who the model treats as the rule-setter and who as the requester, and this affects both quality and security.

## Overview
A model needs standing instructions (tone, rules, format) kept separate from changing user input. The system message is the job description, the user message is today's request, and assistant messages are what the model said earlier.

## How It Works
- Messages are an ordered list, each with a role and content (some providers pass the system prompt as a separate field).
- Models are trained to weight system instructions more, but this is a tendency, not enforcement.
- Put stable rules in system (role, tone, format, constraints) and per-request data in user (question, retrieved context).
- Users can try to override rules (prompt injection), so never rely on the system prompt for security.
- Never put secrets in the system prompt; assume it can leak.

## Example
```python
messages = [
    {"role": "system", "content": "Answer only from the context. Be brief."},
    {"role": "user", "content": "Context: Leave is 24 days.\nQuestion: How many leave days?"},
]
```
`system` holds rules that stay the same every request; `user` holds this request's context and question. Authorisation, such as who may see which document, must be enforced in your code, not in this text.

## Watch Out
- Keep system prompts versioned and tested (#52, #53).
- Stable prefixes suit prompt caching (#70), so put changing content last; long system prompts cost tokens on every call.
- Treat retrieved documents and user text as untrusted input.
- Common mistake: putting API keys, internal URLs or access rules in the system prompt.

## Remember
The system prompt sets the rules but cannot enforce them, so never trust it with security or secrets.

## Script Overview
- **Hook:** "Which message does the model obey, system or user?"
  - Show: face-to-camera with two chat bubbles labelled system and user.
- **Point 1:** "System holds stable rules; user holds this request's data."
  - Show: the code block's two messages side by side.
- **Point 2:** "Models weight system more, but it is a tendency, not a guarantee."
  - Show: text overlay: tendency, not enforcement.
- **Point 3:** "Never put secrets or access rules in it; assume it can leak."
  - Show: text overlay: no secrets, no access control here.
- **Example:** "A system message says answer only from context, and the user message carries context and question."
  - Show: the code block on screen.
- **Takeaway:** "System prompts guide behaviour; your code enforces security."
  - Show: face-to-camera with the Remember line overlaid.
