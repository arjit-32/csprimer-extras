# Network Layers — Why Does Networking Have Layers?

- **Series:** Core CS → Computer Networks (#1)
- **Why it matters:** Understand how network communication works.

## Overview
Network communication is split into layers (OSI has 7, the practical TCP/IP model has 4). Each layer solves one problem and talks only to the layers above and below it, so you can swap Wi-Fi for Ethernet, or HTTP/1.1 for HTTP/2, without rewriting the rest.

## Diagram
```text
+-------------------------------+
| Application  HTTP, DNS        |  data
+-------------------------------+
| Transport    TCP/UDP + ports  |  [TCP hdr | data]
+-------------------------------+
| Internet     IP addresses     |  [IP | TCP | data]
+-------------------------------+
| Link         MAC addresses    |  [Eth | IP | TCP | data]
+-------------------------------+
   sending: wrap going down; receiving: unwrap going up
```
*Each layer adds its own header on the way down.*

## How It Works
- **Application** (HTTP, DNS): the data your code cares about.
- **Transport** (TCP/UDP): adds ports and, for TCP, reliability.
- **Internet** (IP): adds source and destination IPs so routers can forward packets.
- **Link** (Ethernet, Wi-Fi): adds MAC addresses and moves frames across one hop. Sending wraps (encapsulation); receiving unwraps.

## Example
```js
// You only write this layer. Everything below is the OS and hardware.
app.get('/ping', (req, res) => res.send('pong'));
```
- Express builds the HTTP response; the OS adds TCP, IP and Ethernet/Wi-Fi headers.
- Your code never touches IP or MAC addresses.

## Watch Out
- OSI is a 7-layer teaching model (adds Session and Presentation). TCP/IP is the model the internet actually runs on.
- Layers are a debugging map: is it DNS, TCP, TLS, or my HTTP code?

## Key Takeaways
- Each layer does one job and only reads its own header.
- Data is wrapped going down and unwrapped going up.
- Layers let you debug one problem at a time.

## Remember
Each layer wraps the one above in its own envelope, and only reads its own envelope.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [TechTarget: intro to encapsulation and decapsulation in networking](https://www.techtarget.com/it-infrastructure/tip/Intro-to-encapsulation-and-decapsulation-in-networking) · credit: TechTarget
- [Oracle IP Services guide: how a packet travels through the TCP/IP stack](https://docs.oracle.com/cd/E19683-01/806-4075/ipov-32) · credit: Oracle
