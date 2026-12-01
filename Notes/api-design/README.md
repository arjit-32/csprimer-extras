# API Design Notes

Short notes with one minimal runnable demo per topic. Each topic folder has a `NOTES.md` and a demo file.

## Roadmap

| Class | Module | Topics |
| :--- | :--- | :--- |
| **01** | `class01_foundations` | API Basics & Call Flow, HTTP Essentials, Data Formats, Network Performance |
| **02** | `class02_api_styles` | REST, GraphQL, RPC & gRPC, Real-Time & Event-Driven (SSE, WebSockets, Webhooks) |
| **03** | `class03_designing_apis` | Resource Design, Pagination/Filtering/Sorting, Error Handling (RFC 9457), Idempotency & Retries, Versioning & Deprecation, OpenAPI |
| **04** | `class04_security_and_performance` | AuthN/AuthZ for APIs, OWASP API Top 10, HTTP Caching, Performance Patterns & Rate Limiting |
| **05** | `class05_putting_it_together` | Coffee Shop API (capstone) |

## Quick Start

```bash
# Node.js 22+. Most demos use only built-ins: each starts a local server, calls it, and exits.
node path/to/SomeDemo.js

# Demos in a folder with a package.json use a library (graphql, gRPC, ws): install first.
cd class02_api_styles/s2_graphql && npm install && node GraphQLDemo.js
```
