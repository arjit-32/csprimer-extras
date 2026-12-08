# System Prompts vs User Prompts

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#49)
- **Why it matters:** Message roles decide who the model treats as the rule-setter and who as the requester, and this affects both quality and security.

## Overview
A model needs standing rules kept separate from changing input. The system message is the job description, the user message is today's request, and assistant messages are what the model said earlier.

## How It Works
- Messages are an ordered list of role + content (some providers take the system prompt as a separate field).
- Models tend to weight system instructions more, but that is a tendency, not enforcement.
- Put stable rules in system and per-request data (question, retrieved text) in user.
- Users and retrieved documents can try to override rules (prompt injection).

## Example
```python
messages = [
  {"role": "system", "content": "Answer only from the context. Be brief."},
  {"role": "user", "content": "Context: Leave is 24 days.\nQ: How many leave days?"},
]
```
- Who may see which document is checked in your code, not in this text.

## Watch Out
- Never put secrets or access rules in the system prompt; assume it can leak.
- Stable system text goes first so prompt caching can reuse it.

## Key Takeaways
- System sets rules, user carries the request.
- The system prompt guides but cannot enforce.
- Security belongs in code.

## Remember
The system prompt sets the rules but cannot enforce them.
