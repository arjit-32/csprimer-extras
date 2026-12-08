# What Actually Makes HTTPS Secure?

- **Series:** Core CS → Computer Networks (#21)
- **Why it matters:** Understand encryption, certificates and secure connections.

## Overview
HTTPS is HTTP carried inside a TLS-encrypted connection. Plain HTTP can be read and modified by anyone on the path. TLS provides **confidentiality** (encryption), **integrity** (tampering is detected) and **authentication** (you are talking to the real server).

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
- After TCP, the client sends its cipher suites and a key share; the server replies with its choice, key share and **certificate**.
- Both sides derive the same **session keys** (ephemeral Diffie-Hellman), so keys never cross the wire.
- The client validates the certificate: signed by a trusted **CA**, not expired, matching the domain.
- Traffic is then encrypted with fast symmetric encryption. TLS 1.3 needs one round trip.

## Example
```js
const https = require('node:https');
https.createServer({ key, cert }, app).listen(443);
```
- In production NGINX or a load balancer usually terminates TLS and forwards plain HTTP to Express.
- Then set `app.set('trust proxy', 1)` so `req.secure` is correct, and use `secure: true` cookies.

## Watch Out
- Encryption without authentication stops eavesdroppers but not an impersonator; the certificate check prevents that.
- HTTPS does not fully hide the domain name (SNI), and cannot protect you from a malicious server.

## Key Takeaways
- TLS gives encryption, integrity and server authentication.
- Keys are derived, never sent.
- Certificate errors mean untrusted CA, expiry or domain mismatch.

## Remember
TLS proves who the server is, then both sides derive a secret key to encrypt everything.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Cloudflare: what happens in a TLS handshake](https://www.cloudflare.com/learning/ssl/ssl-vs-tls/) · credit: Cloudflare
- [The Illustrated TLS 1.3 Connection (byte-by-byte walkthrough)](https://tls13.xargs.org/) · credit: tls13.xargs.org
