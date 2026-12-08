# Your Data Doesn't Travel as One Message

- **Series:** Core CS → Computer Networks (#19)
- **Why it matters:** Understand packet switching.

## Overview
A packet is a small chunk of data with a header (source, destination, control info) that travels independently across the network. The internet uses **packet switching** instead of reserving a line per conversation, so many users share links efficiently and failures can be routed around.

## How It Works
- Data is split to fit the **MTU** (typically 1500 bytes on Ethernet), leaving about 1460 bytes of TCP payload after IP and TCP headers.
- Each packet carries source and destination IPs; routers forward each one hop by hop, possibly on different paths.
- Packets can arrive out of order, duplicated or lost. TCP reorders and retransmits; UDP leaves it to you.
- The receiver reassembles the original data.

## Example
```js
app.use(require('compression')()); // fewer bytes, fewer packets
```
- `res.json(bigObject)` with 1 MB of JSON becomes roughly 700 or more packets.
- Your code sees one write; the network sees many. One lost packet makes TCP retransmit and delays the response.

## Watch Out
- The old phone network used circuit switching (a dedicated path per call). Packet switching reserves nothing and delivery is best effort.
- The network never sees your message, only packets, so bigger payloads mean more chances of delay.

## Key Takeaways
- Data is split into small packets that travel independently.
- Packets can be lost, duplicated or reordered; TCP repairs that.
- Smaller responses mean fewer packets and fewer chances of delay.

## Remember
The network never sees your message, only small packets, delivered best effort and reassembled at the end.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Baeldung: circuit switching vs packet switching](https://www.baeldung.com/cs/circuit-switching-vs-packet-switching) · credit: Baeldung
- [Infosec Write-ups: how data travels, packet vs circuit switching](https://infosecwriteups.com/how-data-travels-packet-switching-vs-circuit-switching-f097ca6e2d9b) · credit: Infosec Write-ups
