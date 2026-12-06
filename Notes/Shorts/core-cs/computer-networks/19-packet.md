# Your Data Doesn't Travel as One Message

- **Series:** Core CS → Computer Networks (#19)
- **Why it matters:** Understand packet switching.

## Overview
A packet is a small chunk of data with a header (source, destination, control info) that travels independently across the network. The internet uses **packet switching** instead of reserving a line per conversation, so many users share links efficiently and failures can be routed around.

## How It Works
- Data is split to fit the **MTU** (typically 1500 bytes on Ethernet), leaving about 1460 bytes of TCP payload after IP and TCP headers.
- Each packet gets an IP header with source and destination addresses.
- Routers forward each packet hop by hop, independently; packets of one message may take different paths.
- Packets can arrive out of order, duplicated or lost. TCP reorders and retransmits; UDP leaves it to you.
- The receiver reassembles the original data.

## Example
`res.json(bigObject)` with 1 MB of JSON becomes roughly 700 or more packets. Your code sees one write; the network sees many. One lost packet makes TCP wait and retransmit, delaying the whole response, so smaller responses mean fewer chances of delay.

```js
app.use(require('compression')()); // fewer bytes, fewer packets
```

## Watch Out
- **Commonly confused with circuit switching:** the old phone network reserved a dedicated path per call; packet switching reserves nothing and delivery is best effort.
- Large payloads cost more than small ones, which is part of why latency and loss behave as they do.
- The network never sees your message, only packets.

## Remember
The network never sees your message, only small packets, delivered best effort and reassembled at the end.

## Script Overview
- **Hook:** "Your data never travels as one message. So what does the network see?"
  - Show: Face-to-camera with a text overlay: "1 MB JSON".
- **Point 1:** "It is split into packets that fit the MTU, about 1500 bytes on Ethernet."
  - Show: Text overlay: 1 MB / 1460 bytes = about 700 packets.
- **Point 2:** "Routers forward each packet independently, so they can arrive out of order or get lost."
  - Show: Text overlay: packets 1 to 5 shown arriving as 1, 3, 2, 5.
- **Point 3:** "TCP reorders and retransmits; UDP leaves that to you."
  - Show: Text overlay: TCP vs UDP, two short labels.
- **Example:** "A 1 MB JSON response becomes hundreds of packets; compression means fewer of them."
  - Show: Code block with the compression middleware line from this file.
- **Takeaway:** "The network never sees your message, only packets, reassembled at the end."
  - Show: Face-to-camera with the Remember line as a text overlay.
