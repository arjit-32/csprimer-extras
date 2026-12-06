# PII Redaction Before Logging LLM Requests

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#141)
- **Why it matters:** Prompts contain names, emails and IDs; logging them raw spreads sensitive data into systems with weaker controls.

## Overview
LLM observability tools store full prompts and responses. Without redaction, emails, health details or card numbers end up in log stores, dashboards, vendors and backups. Log what you need to debug, not the person: replace sensitive values with typed placeholders before the log line is written.

## Diagram
```text
user prompt --> [ PII redaction ] --> log / trace / analytics
                       |
 "Email jane@corp.com, |  detect: regex + NER / PII service
  card 4111 ..."       |  replace: typed placeholders
                       v
        "Email [EMAIL], card [CARD]"

raw text lives only in memory while serving the request
```
*Redact before any log line is written, not after.*

## How It Works
- Identify PII classes you handle: emails, phones, names, government IDs, card numbers, addresses, health data.
- Detect with regex for structured values, and NER models or a dedicated PII service for names and free text.
- Replace with typed placeholders, or reversible tokens in a secure vault if you must map back.
- Redact before logging, tracing and analytics; keep the raw request only in the memory needed to serve it.
- Set retention limits and access controls on remaining logs.

## Example
Output: `Email [EMAIL], card [CARD]`. Regex catches structured data only; names need NER or a dedicated tool, and no redactor is perfect, so also limit retention.

```python
import re
PATTERNS = {"EMAIL": r"[\w.+-]+@[\w-]+\.[\w.]+", "CARD": r"\b(?:\d[ -]?){13,16}\b"}

def redact(text):
    for label, pat in PATTERNS.items():
        text = re.sub(pat, f"[{label}]", text)
    return text

print(redact("Email jane@corp.com, card 4111 1111 1111 1111"))
```

## Watch Out
- Redact in one shared logging wrapper so no code path logs raw prompts.
- Measure redaction recall on a labeled sample; misses are leaks.
- Check that vendor tracing SDKs also receive redacted data.
- Common mistake: redacting app logs but leaving raw prompts in the tracing tool or error reports.

## Remember
Redact before you log, because a prompt you never stored cannot leak.

## Script Overview
- **Hook:** "Your LLM logs are quietly storing customers' emails and card numbers."
  - Show: Face-to-camera, then a log viewer showing a raw prompt with an email.
- **Point 1:** "Observability tools store full prompts, so PII spreads to dashboards and backups."
  - Show: Text overlay: logs, dashboards, vendors, backups.
- **Point 2:** "Detect with regex for structured values, NER or a PII service for names."
  - Show: The Diagram, highlighting the detect line.
- **Point 3:** "Replace with typed placeholders before the log line is written, then limit retention."
  - Show: The Diagram, tracing the redaction step before logging.
- **Example:** "One email and one card number become [EMAIL] and [CARD]."
  - Show: The Python code block and its printed output.
- **Takeaway:** "Redact before you log, because a prompt you never stored cannot leak."
  - Show: Face-to-camera with the Remember line as a text overlay.
