# What Actually Makes HTTPS Secure?

- **Series:** Core CS → Computer Networks (#21)
- **Why it matters:** Understand encryption, certificates and secure connections.

## Overview
HTTPS is HTTP carried inside a TLS-encrypted connection. Plain HTTP can be read and modified by anyone on the path (Wi-Fi, ISPs, routers). TLS provides **confidentiality** (encryption), **integrity** (tampering is detected) and **authentication** (you are talking to the real server).

## Diagram
```text
 Client                                     Server
   |-- ClientHello (ciphers, key share) ---->|
   |<-- ServerHello (key share) + cert ------|
   |   check cert: trusted CA, expiry, domain|
   |   both derive the same session keys     |
   |<======= encrypted HTTP traffic ========>|
```
*Simplified TLS 1.3 handshake: keys are derived on both sides, never sent.*

## How It Works
- After the TCP handshake, the client sends its cipher suites and a key share; the server replies with its choice, key share and **certificate**.
- Both sides derive the same **session keys** via key exchange (ephemeral Diffie-Hellman), so keys are never sent over the wire.
- The client validates the certificate: signed by a trusted **Certificate Authority**, not expired, matching the domain.
- Traffic is then encrypted with fast **symmetric** encryption. TLS 1.3 completes the handshake in one round trip.

## Example
In production NGINX or a load balancer usually terminates TLS and forwards plain HTTP to Express on a private network; then set `app.set('trust proxy', 1)` so `req.secure` is correct. Node can also serve HTTPS directly. Set cookies with `secure: true`.

```js
const https = require('node:https');
https.createServer({ key, cert }, app).listen(443);
```

## Watch Out
- **Commonly confused with encryption alone:** encryption without authentication stops eavesdroppers but not someone impersonating the server; the certificate check prevents that.
- HTTPS does not fully hide the domain name (SNI) and does not protect against a malicious server itself.
- Certificate errors usually mean an untrusted CA, expiry or a domain mismatch.

## Remember
TLS proves who the server is, then both sides derive a secret key to encrypt everything.

## Script Overview
- **Hook:** "HTTPS is just HTTP plus a lock icon. What does the lock actually prove?"
  - Show: Face-to-camera, then the TLS handshake diagram.
- **Point 1:** "TLS gives encryption, tamper detection and proof of who the server is."
  - Show: Text overlay: three labels, confidentiality, integrity, authentication.
- **Point 2:** "Both sides derive the same session key with key exchange; it never crosses the wire."
  - Show: Diagram: highlight the two key share lines.
- **Point 3:** "The client checks the certificate: trusted CA, not expired, matching domain."
  - Show: Diagram: highlight the check-cert line.
- **Example:** "In production a proxy usually terminates TLS; Express needs trust proxy behind it."
  - Show: Code block with the https.createServer snippet, plus a text overlay for trust proxy.
- **Takeaway:** "TLS proves who the server is, then both sides derive a secret key to encrypt everything."
  - Show: Diagram with the Remember line as a text overlay.
