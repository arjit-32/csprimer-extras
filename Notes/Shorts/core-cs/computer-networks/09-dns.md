# DNS — What Happens When You Type google.com?

- **Series:** Core CS → Computer Networks (#9)
- **Why it matters:** Understand domain resolution.

## Overview
DNS (Domain Name System) is a distributed, hierarchical database that maps names (`google.com`) to IP addresses. Humans remember names; routers need IPs. DNS also lets a service move to a new IP without changing its name.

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
- The browser/OS checks its **cache** and the hosts file first.
- On a miss, it asks a **recursive resolver** (your ISP's, or `8.8.8.8`, `1.1.1.1`).
- The resolver asks a **root server** (points to `.com`), then the **TLD server** (points to the domain's nameservers), then the **authoritative nameserver**, which answers.
- The resolver caches the answer for its **TTL**. Only then does the browser open TCP.

## Example
```js
const dns = require('dns/promises');
console.log(await dns.resolve4('google.com')); // IPv4 addresses
```
- `fetch('https://api.example.com')` does DNS, then TCP, TLS, HTTP.
- Node's connections use the OS resolver via `dns.lookup`; `dns.resolve*` queries DNS servers directly.

## Watch Out
- DNS maps names to IPs; it doesn't carry HTTP traffic. It usually runs on UDP port 53 (TCP for large responses).
- "Works by IP but not by name" is a DNS issue (`ENOTFOUND`). TTLs explain slow propagation after record changes.

## Key Takeaways
- DNS turns names into IPs before any connection opens.
- Caches at every level make it fast.
- TTL controls how long an answer is remembered.

## Remember
DNS is the internet's phone book, and caching makes it fast.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [freeCodeCamp: how DNS works, the internet's address book](https://www.freecodecamp.org/news/how-dns-works-the-internets-address-book/) · credit: freeCodeCamp
- [ManageEngine: how does a DNS work (root, TLD, authoritative steps)](https://www.manageengine.com/clouddns/blog/how-does-a-dns-work.html) · credit: ManageEngine
