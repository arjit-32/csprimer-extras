# Dev Nightmares

```markdown
# Dev Nightmares — YouTube Shorts Prompt

I'm creating a YouTube Shorts series called **Dev Nightmares**.

The goal is to explain real developer mistakes, misconceptions, and unexpected behavior in a simple, interesting, and technically accurate way.

## Topic
[INSERT TOPIC HERE]

## Part 1 — Understand the Concept

Teach me this topic first.

Explain only what's relevant:

1. **The misconception:** What do developers usually think?
2. **The reality:** What actually happens and why?
3. **Code example:** Show a small example and explain it step by step.
4. **Real-world impact:** How can this cause bugs in actual applications?
5. **Takeaway:** What's the one thing developers should remember?

Keep the explanation focused. Don't introduce unrelated concepts or overwhelm me with too much information.

## Part 2 — YouTube Short Script

Turn the explanation into a roughly 30-second script.

Follow this format:

**1. HOOK — Face Front**
- Start with a surprising statement or developer misconception.
- No greetings.

**2. EXPLANATION — Whiteboard**
- Show a minimal code example or visual.
- Explain what happens step by step.
- Reveal why the behavior is surprising.

**3. ENDING — Face Front**
- Explain the key lesson in one memorable line.
- Keep the ending strong.

## Style

- Simple, technical, and conversational.
- Teach one main concept per video.
- Use minimal code and clear visuals.
- No unnecessary analogies, jargon, or filler.
- Don't sacrifice technical accuracy for engagement.
- Don't force extra information into a 30-second video.

## Final Output

1. Focused technical explanation.
2. Minimal code example.
3. 30-second script.
4. Simple visual suggestions for the whiteboard.
5. One related topic for the next Short.
```

# 😱 Dev Nightmares

# Node.js & Backend Engineering — Curated Shorts Roadmap

**Goal:** Build a structured YouTube Shorts series that takes developers from JavaScript fundamentals to understanding how production Node.js backend systems work, scale, and fail.

**Curation rule:** Keep topics that improve JavaScript, Node.js, backend, database, distributed systems, security, performance, or production engineering knowledge. Merge duplicates. Remove unrelated frontend topics and avoid technology coverage just for the sake of mentioning a tool.

---

## Phase 1 — JavaScript: The Foundations Behind Backend Bugs

*10 Shorts*

| # | Short Title | Topic |
| --- | --- | --- |
| 1 | Why `==` Betrayed Me | Type coercion |
| 2 | `NaN` Isn't Equal to Itself?! | NaN behavior |
| 3 | `0.1 + 0.2` Broke My Calculation | Floating-point precision |
| 4 | Two Variables Changed the Same Object | References and mutation |
| 5 | I Copied the Object… Didn't I? | Shallow vs deep copying |
| 6 | My Variable Didn't Exist… Yet | Hoisting and Temporal Dead Zone |
| 7 | My Closure Remembered the Wrong Value | Closures and scope |
| 8 | Why `this` Became `undefined` | This binding and arrow functions |
| 9 | Zero Became "Missing" | Truthiness and default values |
| 10 | One Missing `await` Changed Everything | Promises and asynchronous behavior |

## Phase 2 — Node.js Internals

*10 Shorts*

| # | Short Title | Topic |
| --- | --- | --- |
| 11 | Why Node.js Is So Fast | Node.js architecture |
| 12 | The Biggest Myth About Node.js | Single-threaded vs multithreaded |
| 13 | The Event Loop Finally Explained | Event loop |
| 14 | Microtasks vs Macrotasks | Event loop queues |
| 15 | Promises Don't Create Threads | Promises and concurrency |
| 16 | The Secret Engine Behind Node.js | libuv |
| 17 | How Node Handles Thousands of Users | Non-blocking I/O |
| 18 | Why CPU Tasks Kill Node.js | CPU-bound vs I/O-bound work |
| 19 | What Happens When an API Request Arrives? | HTTP request lifecycle |
| 20 | Streams Beat Buffers for Large Data | Node.js streams |

## Phase 3 — Express.js & API Engineering

*10 Shorts*

| # | Short Title | Topic |
| --- | --- | --- |
| 21 | My Middleware Never Ran | Middleware order |
| 22 | One Route Stole Another Route | Route matching and ordering |
| 23 | My Async Error Vanished | Express error handling |
| 24 | The API Returned 200 After Failing | Correct HTTP error handling |
| 25 | The Request Body Was Empty | Body parsing and middleware |
| 26 | One Upload Crashed the Server | Streaming uploads and payload limits |
| 27 | Users Were Randomly Logged Out | Cookie and session configuration |
| 28 | CORS Worked Locally but Failed in Production | CORS and browser security |
| 29 | My API Hung Because One Dependency Hung | Downstream timeouts |
| 30 | One Request Read Another User's Data | Request-scoped state and isolation |

## Phase 4 — Async Programming & Concurrency

*10 Shorts*

| # | Short Title | Topic |
| --- | --- | --- |
| 31 | Two Requests Bought the Last Item | Race conditions |
| 32 | The Counter Lost 90% of Its Updates | Lost updates |
| 33 | My Check-Then-Update Wasn't Atomic | TOCTOU and atomic operations |
| 34 | The Same Payment Happened Twice | Idempotency |
| 35 | Promise.all Created a Traffic Spike | Uncontrolled concurrency |
| 36 | The Same Job Ran Twice | Duplicate job processing |
| 37 | The Lock Didn't Actually Lock | Distributed locking |
| 38 | My Mutex Deadlocked the Application | Deadlocks |
| 39 | The Retry Created Duplicate Orders | Safe retries |
| 40 | The Event Arrived Before the Data | Event ordering and race conditions |

## Phase 5 — Database Engineering

*10 Shorts*

| # | Short Title | Topic |
| --- | --- | --- |
| 41 | One Query Took 30 Seconds | Slow queries |
| 42 | The Connection Pool Ran Out | Connection pooling |
| 43 | One API Request Created 1,000 Queries | N+1 problem |
| 44 | One Missing Index Killed the API | Database indexes |
| 45 | EXPLAIN Found the Real Problem | Query execution plans |
| 46 | OFFSET Pagination Destroyed Performance | Cursor pagination |
| 47 | The Transaction Didn't Protect Us | Transactions and isolation |
| 48 | Two Transactions Deadlocked at 2AM | Database locking and deadlocks |
| 49 | The Read Replica Lied to Me | Replication lag |
| 50 | The Migration Failed Halfway Through | Database migrations and recovery |

## Phase 6 — Caching & Background Processing

*10 Shorts*

| # | Short Title | Topic |
| --- | --- | --- |
| 51 | Why Redis Exists | Caching fundamentals |
| 52 | The Cache Returned Yesterday's Data | Cache invalidation |
| 53 | The TTL Mistake Everyone Makes | Cache expiration |
| 54 | 10,000 Requests Missed the Cache | Cache stampede |
| 55 | We Cached the Wrong User's Data | Cache key design and tenant isolation |
| 56 | Stop Doing Heavy Work Inside APIs | Background jobs |
| 57 | What Happens When a Worker Crashes? | Queue acknowledgements and redelivery |
| 58 | A Retry Storm Took Down the Service | Retry strategies and backoff |
| 59 | The Dead-Letter Queue Saved the Investigation | Dead-letter queues |
| 60 | Our Queue Consumer Fell Six Hours Behind | Queue lag and consumer scaling |

## Phase 7 — Node.js Performance & Scaling

*10 Shorts*

| # | Short Title | Topic |
| --- | --- | --- |
| 61 | Why Your API Is Slow | Performance profiling |
| 62 | Node Ate All My RAM | Memory leaks and heap |
| 63 | Garbage Collection in 60 Seconds | Garbage collection |
| 64 | JSON.parse Became the Bottleneck | JSON processing |
| 65 | What Is Backpressure? | Streams and backpressure |
| 66 | Benchmark Before You Optimize | Benchmarking |
| 67 | Run Node on Every CPU Core | Cluster and worker processes |
| 68 | One Server Isn't Enough | Horizontal scaling |
| 69 | Sticky Sessions Can Break Scaling | Stateless APIs and session storage |
| 70 | Why Every Backend Uses a Reverse Proxy | NGINX, load balancing and reverse proxies |

## Phase 8 — Backend Security

*10 Shorts*

| # | Short Title | Topic |
| --- | --- | --- |
| 71 | Our Search Box Ran SQL | SQL injection |
| 72 | MongoDB Wasn't the Safe Database We Thought | NoSQL injection |
| 73 | The `.env` File Went Public | Secret management |
| 74 | The JWT Was Valid After Logout | Token lifecycle and revocation |
| 75 | OAuth Finally Makes Sense | OAuth 2.0 |
| 76 | Authentication Worked. Authorization Didn't. | Authentication vs authorization |
| 77 | A User Changed Someone Else's ID | IDOR and broken access control |
| 78 | CSRF Hit Our State-Changing Endpoint | CSRF |
| 79 | One Upload Wrote Anywhere on Disk | File-upload security and path traversal |
| 80 | The URL Parameter Became an SSRF | Server-side request forgery |

## Phase 9 — Production Engineering & System Design

*10 Shorts*

| # | Short Title | Topic |
| --- | --- | --- |
| 81 | SIGTERM Didn't Stop My App | Graceful shutdown |
| 82 | Health Checks Saved the Server | Health, readiness and liveness |
| 83 | The Container Kept Restarting | Docker and container failures |
| 84 | Zero-Downtime Deployments Explained | Rolling, blue-green and canary deployment |
| 85 | The Rollback Made It Worse | Deployment and recovery strategies |
| 86 | Console.log Isn't Observability | Structured logging |
| 87 | Find One Request Across 20 Services | Correlation IDs and distributed tracing |
| 88 | Logs vs Metrics vs Traces | Observability fundamentals |
| 89 | The Monitoring Was Green During the Outage | Alerting and incident investigation |
| 90 | How Amazon Survives Black Friday | High-traffic system design |

---