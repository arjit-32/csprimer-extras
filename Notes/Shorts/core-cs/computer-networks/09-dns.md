# DNS — What Happens When You Type google.com?

- **Series:** Core CS → Computer Networks (#9)
- **Why it matters:** Understand domain resolution.

## Overview
DNS (Domain Name System) is a distributed, hierarchical database that maps names (`google.com`) to IP addresses. Humans remember names; routers need IPs. DNS also lets a service move to a new IP without anyone changing the name.

## Diagram
```text
  Browser --> OS cache / hosts file --> miss
     |
     v
  Recursive resolver (8.8.8.8, 1.1.1.1) --> cache hit? done
     |-- 1. Root server --------> "ask the .com TLD"
     |-- 2. TLD server ---------> "ask google.com's nameserver"
     |-- 3. Authoritative NS ---> "142.250.x.x" (A record, TTL)
     v
  Browser gets IP, then opens TCP
```
*Cache first, then root, TLD and authoritative servers.*

## How It Works
- The browser/OS checks its **cache** (and the hosts file) first.
- If not found, it asks a **recursive resolver** (your ISP's, or e.g. `8.8.8.8`, `1.1.1.1`).
- With no cached answer, the resolver asks a **root server** (points to `.com` TLD servers), then the **TLD server** (points to the domain's nameservers), then the **authoritative nameserver**, which returns the answer.
- The resolver caches it for the record's **TTL** and returns the IP. Only then does the browser open a TCP connection.
- Common records: `A` (IPv4), `AAAA` (IPv6), `CNAME` (alias), `MX` (mail), `TXT`.

## Example
```js
const dns = require('dns/promises');
console.log(await dns.resolve4('google.com')); // array of IPv4 addresses
```
- `fetch('https://api.example.com')` first does a DNS lookup, then TCP, TLS and HTTP.
- Node connections use the OS resolver via `dns.lookup` by default; `dns.resolve*` queries DNS servers directly.

## Watch Out
- DNS translates names to IPs; it doesn't carry HTTP traffic. DHCP hands out your own IP. DNS usually uses UDP port 53 (TCP for large responses).
- "Works by IP but not by name" is a DNS issue; failures show as `ENOTFOUND`.
- TTLs explain slow propagation after record changes, and stale IPs after a migration.

## Remember
DNS is the internet's phone book, and caching makes it fast.

## Script Overview
- **Hook:** "What actually happens before google.com loads?"
  - Show: Face-to-camera, then a browser address bar with google.com typed in.
- **Point 1:** "DNS maps names to IPs. The browser checks its cache first."
  - Show: The top of the Diagram: browser, OS cache, hosts file.
- **Point 2:** "On a miss, the resolver walks root, then TLD, then the authoritative nameserver."
  - Show: The Diagram, highlighting steps 1 to 3 in order.
- **Point 3:** "The answer is cached for its TTL. Only then does TCP start."
  - Show: The last lines of the Diagram, with TTL circled.
- **Example:** "One line of Node resolves a name. Failures show up as ENOTFOUND."
  - Show: Terminal running the `dns.resolve4` snippet, then a failing lookup.
- **Takeaway:** "DNS is the internet's phone book, and caching makes it fast."
  - Show: Face-to-camera with text overlay of the Remember line.
