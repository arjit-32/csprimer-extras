# OWASP API Security Top 10 (2023)

## 1. The List
| # | Risk | In one line |
|---|---|---|
| API1 | Broken Object Level Authorization (BOLA) | `/orders/42` returned without checking it is **yours** |
| API2 | Broken Authentication | weak/missing login, token, key handling |
| API3 | Broken Object Property Level Authorization | over-exposed fields + **mass assignment** |
| API4 | Unrestricted Resource Consumption | no rate limits, size caps, timeouts |
| API5 | Broken Function Level Authorization | normal user calls admin endpoints |
| API6 | Unrestricted Access to Sensitive Business Flows | bots abuse signup, checkout, ticket buying |
| API7 | Server-Side Request Forgery | API fetches an attacker-supplied URL |
| API8 | Security Misconfiguration | debug on, open CORS, missing headers, verbose errors |
| API9 | Improper Inventory Management | forgotten old versions / shadow endpoints |
| API10 | Unsafe Consumption of APIs | blindly trusting third-party API data |

## 2. The Two to Know Cold
- **BOLA**: authentication is not enough; check `resource.ownerId === caller.id` on **every** object access. Unguessable IDs help but are not a fix.
- **Mass assignment**: never `Object.assign(user, req.body)`. Copy only an **allow-list** of fields (not `role`, `isAdmin`, `ownerId`).

```js
const { name, email } = req.body; // allow-list
```

## 3. Gotchas
- Return 404 (not 403) for other users' objects if existence is sensitive.
- Block lists fail; allow-lists win.

Demo: `node OwaspDemo.js`
