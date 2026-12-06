# The URL Parameter Became an SSRF

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#80)
- **Why it matters:** Server-side fetching of user URLs lets attackers reach internal services and cloud metadata that they can't reach directly.

## Overview
In Server-Side Request Forgery (SSRF) your server fetches a user-supplied URL from inside your network. Attackers can reach internal services and cloud metadata they couldn't reach directly.

## Diagram
```text
attacker --> GET /preview?url=http://169.254.169.254/...
                |
                v
        +----------------+   internal request   +------------------+
        | your server    | -------------------> | cloud metadata / |
        | (fetches URL)  | <------------------- | Redis / admin    |
        +----------------+   credentials        +------------------+
                |  response forwarded to the attacker
```
*Your server is trusted inside the network, so the attacker borrows its reach.*

## How It Works
- Misconception: fetching a user's URL is just a harmless HTTP request.
- Features like link previews, webhooks, image import and PDF generators are typical entry points.
- Targets: `http://localhost:6379`, internal admin panels, private IPs like `10.x.x.x`, and the cloud metadata endpoint `http://169.254.169.254/`, which can expose instance credentials.
- Defenses: allowlist hosts; resolve the hostname and block private, loopback and link-local IPs, rechecking after redirects (or disable them) to avoid DNS rebinding; allow only `http`/`https`; set timeouts and size limits; restrict egress; require IMDSv2 on AWS.
- Blocklisting strings like "localhost" alone is easy to bypass.

## Example
```js
// vulnerable
app.get('/preview', async (req, res) => {
  const r = await fetch(req.query.url);
  res.send(await r.text());
});
// attacker: /preview?url=http://169.254.169.254/latest/meta-data/
```
The server fetches any URL; the metadata IP is reachable only from inside the instance, and the response, possibly with credentials, goes back to the attacker.

## Watch Out
- SSRF has been involved in major cloud breaches via exposed instance credentials and internal systems.
- Redirects and DNS tricks bypass naive host checks.

## Remember
If your server fetches user-controlled URLs, assume the attacker can aim it anywhere inside your network.

## Script Overview
- **Hook:** "Your link-preview feature can be used to attack your own network."
  - Show: Face-to-camera, then a text overlay: "/preview?url=...".
- **Point 1:** "The user gives a URL, and your server fetches it from inside the network."
  - Show: The Diagram: attacker, server and the request arrow.
- **Point 2:** "Point it at an internal address or the cloud metadata endpoint."
  - Show: Diagram: highlight the metadata box and the credentials arrow.
- **Point 3:** "Allowlist hosts, block private IPs, and watch redirects."
  - Show: Text overlay listing the three defenses.
- **Example:** "A `/preview` endpoint that fetches the metadata IP."
  - Show: The code block in Example; highlight the attacker URL in the comment.
- **Takeaway:** "A user-supplied URL makes your server the attacker's proxy."
  - Show: Face-to-camera with the Remember line as a text overlay.
