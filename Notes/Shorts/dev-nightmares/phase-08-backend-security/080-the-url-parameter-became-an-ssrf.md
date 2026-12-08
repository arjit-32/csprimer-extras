# The URL Parameter Became an SSRF

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#80)
- **Why it matters:** Server-side fetching of user URLs lets attackers reach internal services and cloud metadata that they can't reach directly.

## Overview
In Server-Side Request Forgery (SSRF) your server fetches a user-supplied URL from inside your network. Attackers can reach internal services and cloud metadata they couldn't reach directly.

## Diagram
```text
attacker --> GET /preview?url=http://169.254.169.254/...
                |
        +---------------+  internal request  +------------------+
        | your server   | -----------------> | cloud metadata / |
        | (fetches URL) | <----------------- | Redis / admin    |
        +---------------+   credentials      +------------------+
                | response forwarded to the attacker
```
*Your server is trusted inside the network, so the attacker borrows its reach.*

## How It Works
- Link previews, webhooks, image import and PDF generators are typical entry points.
- Targets: `localhost:6379`, internal admin panels, private IPs, and the cloud metadata endpoint `169.254.169.254`, which can expose instance credentials.
- Defenses: allowlist hosts; resolve the hostname and block private, loopback and link-local IPs, rechecking after redirects; allow only `http`/`https`; set timeouts; restrict egress; require IMDSv2 on AWS.
- Blocklisting the string "localhost" alone is easy to bypass.

## Example
```js
app.get('/preview', async (req, res) => {
  const r = await fetch(req.query.url); // any URL, anywhere
  res.send(await r.text());
});
```
- `?url=http://169.254.169.254/latest/meta-data/` returns instance data to the attacker.

## Watch Out
- SSRF has been involved in major cloud breaches via exposed instance credentials.
- Redirects and DNS tricks bypass naive host checks.

## Key Takeaways
- A server fetching user URLs can be aimed inside your network.
- Allowlist destinations and block private IP ranges.
- Lock down the metadata endpoint.

## Remember
If your server fetches user-controlled URLs, assume the attacker can aim it anywhere inside your network.
