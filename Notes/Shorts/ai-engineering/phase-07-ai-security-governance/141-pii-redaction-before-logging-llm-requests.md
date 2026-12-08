# PII Redaction Before Logging LLM Requests

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#141)
- **Why it matters:** Prompts contain names, emails and IDs; logging them raw spreads sensitive data into systems with weaker controls.

## Overview
LLM observability tools store full prompts and responses, so raw PII ends up in log stores, dashboards, vendors and backups. Replace sensitive values with typed placeholders before the log line is written.

## Diagram
```text
user prompt --> [ PII redaction ] --> log / trace / analytics
"Email jane@corp.com,                 "Email [EMAIL],
 card 4111 ..."                        card [CARD]"
raw text lives only in memory while serving the request
```
*Redact before any log line is written, not after.*

## How It Works
- List the PII you handle: emails, phones, names, IDs, card numbers, health data.
- Detect structured values with regex, and names or free text with NER or a dedicated PII service.
- Replace with typed placeholders, or vault-backed tokens if you must map back.
- Apply it before logging, tracing and analytics, and set retention limits on what remains.

## Example
```python
import re
PATTERNS = {"EMAIL": r"[\w.+-]+@[\w-]+\.[\w.]+", "CARD": r"\b(?:\d[ -]?){13,16}\b"}

def redact(text):
    for label, pat in PATTERNS.items():
        text = re.sub(pat, f"[{label}]", text)
    return text   # "Email [EMAIL], card [CARD]"
```
- Regex misses names, and no redactor is perfect, so also limit retention.

## Watch Out
- Redact in one shared logging wrapper, and check that vendor tracing SDKs receive redacted data too.
- Measure recall on a labeled sample; misses are leaks.

## Key Takeaways
- Redact before logging, not after.
- Use typed placeholders so logs stay debuggable.
- Regex is a start; measure what it misses.

## Remember
Redact before you log, because a prompt you never stored cannot leak.
