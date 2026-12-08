# Console.log Isn't Observability

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#86)
- **Why it matters:** Unstructured logs can't be searched or aggregated reliably when you're debugging production.

## Overview
Plain `console.log` text is hard to search or aggregate across many instances. Structured logging writes each event as JSON so a log platform can filter, aggregate and alert on it.

## How It Works
- Misconception: console.log is enough for production debugging.
- Each event is JSON with consistent fields: level, timestamp, message, request id, user id, duration.
- Use a logger like `pino` or `winston` with levels (`debug`, `info`, `warn`, `error`); write to stdout and let the platform collect it.
- Log events with context, not just "error happened"; never log secrets, tokens or sensitive personal data.
- `console.log` to a terminal or pipe can be synchronous in some cases, so heavy logging can slow the app; async-oriented loggers like pino reduce that overhead.

## Example
```js
const logger = require('pino')();

logger.info({ reqId, userId, durationMs: 42 }, 'order created');
logger.error({ reqId, err }, 'payment failed');
```
Each call outputs one JSON line with `level`, `time` and the fields; `reqId` finds all lines for one request, and you can query "level=error AND userId=123" instead of grepping.

## Watch Out
- In an incident you can't answer "which users were affected?" from free-form text across ten servers.
- Redact sensitive fields before logging.

## Remember
Log events as structured data, not sentences.

## Script Overview
- **Hook:** "Console.log is how you debug, not how you run production."
  - Show: Face-to-camera next to a wall of unstructured log text.
- **Point 1:** "Text is for people; JSON is for queries."
  - Show: Split screen: a plain log line and a pino JSON line.
- **Point 2:** "With fields like `userId` you can filter errors for one user across every server."
  - Show: Text overlay of a query: `level=error AND userId=123`.
- **Point 3:** "And never log secrets, tokens or personal data."
  - Show: Text overlay: "Redact before you log".
- **Example:** "A pino JSON log carrying `reqId` and `userId`."
  - Show: The code block in Example, with the JSON output line shown beneath it.
- **Takeaway:** "If you can't query your logs, you can't debug with them."
  - Show: Face-to-camera with the Remember line as a text overlay.
