# Versioning & Deprecation

## 1. Breaking vs Non-Breaking
| Non-breaking (no new version) | Breaking (needs new version) |
|---|---|
| Add an optional response field | Remove or rename a field |
| Add a new endpoint | Change a field's type or meaning |
| Add an optional request param | Add a **required** request param |
| Add a new enum value* | Tighten validation, change status codes, auth rules |

*Only safe if clients are told to ignore unknown values.

## 2. Strategies
| Strategy | Example | Note |
|---|---|---|
| URL path | `/v1/drinks` | most common, easy to see and cache |
| Header | `Accept: application/vnd.api.v2+json` | clean URLs, harder to test |
| Query | `/drinks?version=2` | simple, easy to forget |
- Version the **whole API** with major numbers only (`v1`, `v2`). Prefer evolving additively over bumping.

## 3. Deprecation Signals
```
Deprecation: @1767225600
Sunset: Wed, 01 Jul 2026 00:00:00 GMT
Link: </v2/drinks>; rel="successor-version"
```
- `Deprecation` (**RFC 9745**): already deprecated; value is a Unix timestamp as a structured date (`@...`).
- `Sunset` (**RFC 8594**): the date the endpoint stops working (HTTP-date).
- Announce, add headers, monitor v1 traffic, then remove (often `410 Gone`) only after the sunset date.

## 4. Gotchas
- Support at most 2 versions at once; every version is a maintenance cost.
- Never ship a breaking change under the same version.

Demo: `node VersioningDemo.js`
