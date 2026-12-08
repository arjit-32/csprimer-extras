# Console.log Isn't Observability

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#86)
- **Why it matters:** Unstructured logs can't be searched or aggregated reliably when you're debugging production.

## Overview
Plain `console.log` text is hard to search or aggregate across many instances. Structured logging writes each event as JSON so a log platform can filter, aggregate and alert on it.

## How It Works
- Each event is JSON with consistent fields: level, timestamp, message, request id, user id, duration.
- Use a logger like `pino` or `winston` with levels (`debug`, `info`, `warn`, `error`); write to stdout and let the platform collect it.
- Log events with context, not just "error happened"; never log secrets, tokens or sensitive personal data.
- Pino is built for low overhead, which matters under heavy logging.

## Example
```js
const logger = require('pino')();

logger.info({ reqId, userId, durationMs: 42 }, 'order created');
logger.error({ reqId, err }, 'payment failed');
```
- Each call prints one JSON line. Query `level=error AND userId=123` instead of grepping; `reqId` finds every line for one request.

## Watch Out
- In an incident you can't answer "which users were affected?" from free-form text across ten servers.
- Redact sensitive fields before logging.

## Key Takeaways
- Log events as JSON with consistent fields.
- Include a request id on every line.
- Never log secrets.

## Remember
Log events as structured data, not sentences.
