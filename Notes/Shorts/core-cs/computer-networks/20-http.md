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
*One HTTP request-response, with the setup steps that come before it.*

## How It Works
- The client resolves the hostname (DNS), opens a TCP connection and, for HTTPS, completes a TLS handshake.
- It sends a **method** (`GET`, `POST`...), a **path**, headers (`Host`, `Content-Type`...) and an optional body.
- The server replies with a **status code** (`200`, `404`, `500`...), headers and a body.
- HTTP is **stateless**: each request stands alone; state comes from cookies, tokens or the database.
- Connections can be reused (keep-alive); HTTP/2 multiplexes requests; HTTP/3 runs over QUIC (UDP).

## Example
The browser sends `GET /users/42` with `Host: api.example.com`. Express matches the route and the handler builds the response. Return the right status: `404` for not found, not `200` with an error message.

```js
app.get('/users/:id', (req, res) => {
  res.status(200).json({ id: req.params.id });
});
```

## Watch Out
- **Commonly confused with TCP:** TCP moves a reliable byte stream; HTTP defines what those bytes mean.
- Stateless does not mean no state: sessions are layered on with cookies or tokens.
- API bugs, header issues, caching and CORS errors all sit on this layer.

## Remember
HTTP is a text-based conversation: one request, one response, nothing remembered in between.

## Script Overview
- **Hook:** "What actually happens when you make an HTTP request?"
  - Show: Face-to-camera, then the request-flow diagram.
- **Point 1:** "DNS, TCP, and TLS for HTTPS come first; then the request goes out."
  - Show: Diagram: highlight the first three setup lines.
- **Point 2:** "A request is method, path, headers and an optional body; a response is status, headers and body."
  - Show: Diagram: highlight the GET line and the 200 OK line.
- **Point 3:** "HTTP is stateless: cookies and tokens add memory."
  - Show: Text overlay: "each request stands alone".
- **Example:** "In Express, res.status(200).json(user) sends the status line, headers and body."
  - Show: Code block with the /users/:id route from this file.
- **Takeaway:** "HTTP is one request, one response, nothing remembered in between."
  - Show: Face-to-camera with the Remember line as a text overlay.
