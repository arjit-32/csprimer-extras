# What Actually Happens in an HTTP Request?

- **Series:** Core CS → Computer Networks (#20)
- **Why it matters:** Understand the foundation of web communication.

## Overview
HTTP is a request-response protocol at the application layer: a client sends a request, the server sends one response. It gives every web client and server one shared format for asking for and returning resources.

## Diagram
```text
 Client                                  Server
   |-- DNS lookup (hostname -> IP) -------->|
   |-- TCP handshake ---------------------->|
   |-- TLS handshake (HTTPS only) --------->|
   |-- GET /users/42                        |
   |   Host: api.example.com -------------->|
   |<-- 200 OK + headers -------------------|
   |<-- body -------------------------------|
```
*One request-response, with the setup steps that come before it.*

## How It Works
- The client resolves the name (DNS), opens TCP and, for HTTPS, completes TLS.
- It sends a **method** (`GET`, `POST`), a **path**, headers (`Host`, `Content-Type`) and an optional body.
- The server replies with a **status code** (`200`, `404`, `500`), headers and a body.
- HTTP is **stateless**: each request stands alone; state comes from cookies, tokens or the database.

## Example
```js
app.get('/users/:id', (req, res) => {
  res.status(200).json({ id: req.params.id });
});
```
- Express matches the route and the handler builds the response.
- Return the right status: `404` for not found, not `200` with an error message.

## Watch Out
- TCP moves a reliable byte stream; HTTP defines what those bytes mean.
- Stateless does not mean no state: sessions are layered on with cookies or tokens.

## Key Takeaways
- One request, one response, nothing remembered between them.
- DNS, TCP and TLS happen before the first HTTP byte.
- Status codes are part of your API's contract.

## Remember
HTTP is a text-based conversation: one request, one response, nothing remembered in between.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MDN: overview of HTTP (client, proxies and server exchange)](https://developer.mozilla.org/docs/Web/HTTP/Guides/Overview) · credit: MDN Web Docs
- [MDN: how the web works (simplified client-server diagram)](https://developer.mozilla.org/en-US/docs/Learn/Getting_started_with_the_web/How_the_Web_works) · credit: MDN Web Docs
