# Data Formats

## 1. Comparison
| Format | Human readable | Size | Use |
| :--- | :--- | :--- | :--- |
| JSON | yes | medium | default for web APIs |
| XML | yes | large | legacy, SOAP, enterprise |
| Protobuf (binary) | no | small | gRPC, internal services; needs a schema |
| CSV | yes | small | flat tabular exports, bulk data |

- Content negotiation: client sends `Accept`, server answers with `Content-Type`.
- Binary formats are smaller and faster to parse because field names are replaced by numbers/positions.

## 2. JSON Gotchas
- JSON numbers are doubles in JS: integers above `2^53 - 1` lose precision. Send big IDs as **strings**.
- No date type: use ISO 8601 strings in UTC (`2025-01-31T10:00:00Z`).
- `undefined`, functions are dropped; `NaN`/`Infinity` become `null`; no comments allowed.

```js
JSON.parse("9007199254740993"); // 9007199254740992  (wrong!)
JSON.stringify({ d: new Date(0) }); // {"d":"1970-01-01T00:00:00.000Z"}
```

## 3. Gotchas
- A parsed date is a **string** again, convert it yourself.
- Binary formats are not self-describing: both sides need the same schema.

Demo: `node DataFormatsDemo.js`
