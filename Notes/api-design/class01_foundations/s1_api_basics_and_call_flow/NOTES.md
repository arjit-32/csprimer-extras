# API Basics and Call Flow

## 1. What an API Is
- An API is a **contract**: "send me this request, I return that response". The caller does not need to know the internals.
- Web APIs use **client-server**: the client starts every exchange, the server only answers. Server stays stateless between requests.

## 2. What Happens in One Call
1. **DNS**: name to IP address.
2. **TCP** handshake, then **TLS** handshake (for `https`).
3. Client sends the **request**: request line + headers + optional body.
4. Server routes, runs auth and logic, hits the database.
5. Server sends the **response**: status line + headers + body.
6. Connection is reused (keep-alive) or closed.

## 3. Anatomy
```
POST /drinks HTTP/1.1          <- method + path + version
Host: api.example.com          <- headers
Content-Type: application/json

{"name":"latte"}               <- body

HTTP/1.1 201 Created           <- status line
Location: /drinks/1            <- headers
{"id":1,"name":"latte"}        <- body
```

## 4. Gotchas
- Every request must carry all it needs (auth, context); the server remembers nothing about you.
- The status code is part of the contract, not just the body.
- Most latency is network + database, not your handler code.

Demo: `node ApiBasicsDemo.js`
