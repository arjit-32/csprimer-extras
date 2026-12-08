# Network Layers — Why Does Networking Have Layers?

- **Series:** Core CS → Computer Networks (#1)
- **Why it matters:** Understand how network communication works.

## Overview
Network communication is split into layers (OSI has 7, the practical TCP/IP model has 4). Each layer solves one problem and talks only to the layers above and below it. This lets you swap Wi-Fi for Ethernet, or HTTP/1.1 for HTTP/2, without rewriting everything else.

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
- **Transport** (TCP/UDP): adds ports and, for TCP, reliability. Splits data into segments.
- **Internet** (IP): adds source and destination IP addresses so routers can forward packets.
- **Link** (Ethernet, Wi-Fi): adds MAC addresses and moves frames across one hop.
- Sending is **encapsulation**: each layer wraps the data in its own header on the way down. Receiving strips headers on the way up.

## Example
```js
// You only write this layer. Everything below is the OS and hardware.
app.get('/ping', (req, res) => res.send('pong'));
```
Express builds the HTTP response (Application). The OS TCP stack adds ports, then IP packets and Ethernet/Wi-Fi frames wrap it. Your code never touches IP or MAC addresses.

## Watch Out
- OSI is a 7-layer teaching model (adds Session and Presentation). TCP/IP is the 4-layer model the internet actually runs on.
- Layers give you a debugging map: is it DNS, a TCP connection, TLS, or my HTTP code?

## Remember
Each layer wraps the one above in its own envelope, and each only reads its own envelope.

## Script Overview
- **Hook:** "Why does one HTTP request involve four different addressing systems?"
  - Show: Face-to-camera, then the four layer names appear as text overlay.
- **Point 1:** "Networking is split into layers. Each solves one problem and ignores the rest."
  - Show: The layer stack in the Diagram, highlighting one layer at a time.
- **Point 2:** "Going down, each layer wraps the data in its own header: ports, then IP, then MAC."
  - Show: The right-hand column of the Diagram growing header by header.
- **Point 3:** "Layers are swappable. Wi-Fi to Ethernet, and HTTP never notices."
  - Show: Cross out Link in the Diagram and write Wi-Fi/Ethernet; Application stays untouched.
- **Example:** "This one line is only the Application layer. The OS handles everything below."
  - Show: The `app.get('/ping'...)` code block, then the Diagram with only the top box lit.
- **Takeaway:** "Each layer wraps the one above in its own envelope, and only reads its own."
  - Show: Face-to-camera with text overlay of the Remember line.
