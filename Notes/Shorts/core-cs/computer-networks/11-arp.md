# ARP — How Does Your Computer Find Another Device?

- **Series:** Core CS → Computer Networks (#11)
- **Why it matters:** Understand IP-to-MAC address resolution.

## Overview
ARP (Address Resolution Protocol) finds the **MAC address** that goes with an **IPv4 address** on the local network. IP chooses the destination, but Ethernet and Wi-Fi frames are delivered by MAC, so ARP bridges the two. (IPv6 uses Neighbor Discovery instead.)

## Diagram
```text
  192.168.1.10                  LAN                  192.168.1.20
       |                                                   |
       | -- ARP request (broadcast to all) --------------> |
       |    "Who has 192.168.1.20? Tell 192.168.1.10"      |
       | <-- ARP reply (unicast): "I do, MAC aa:bb:..." -- |
       |                                                   |
       | -- Ethernet frame to MAC aa:bb:... -------------> |

  Off-subnet destination: ARP for the default gateway instead
```
*Broadcast question, unicast answer, then the frame goes out.*

## How It Works
- Your machine wants to send to `192.168.1.20` and checks its **ARP cache** first.
- On a miss, it **broadcasts** an ARP request to the LAN: "Who has 192.168.1.20? Tell 192.168.1.10."
- The owner replies directly (unicast) with its MAC.
- The sender caches the mapping briefly and sends the frame to that MAC.
- For a destination outside the subnet, the machine ARPs for the **default gateway's** MAC, not the remote host's.

## Example
```bash
arp -a   # show the local ARP cache (IP to MAC)
```
- `fetch('http://192.168.1.20:3000')` on the LAN: the OS sends an ARP request first (invisible to Node), then TCP proceeds.
- Calling `api.stripe.com`: the OS only ARPs for the router.

## Watch Out
- DNS maps name to IP; ARP maps IP to MAC and only works on the local segment.
- ARP has no authentication, so a malicious device can lie (ARP spoofing).
- A slow first LAN request or "host unreachable" can be an ARP failure: wrong subnet, device offline or isolated.

## Remember
ARP asks the whole room "who has this IP?" and the owner answers with its MAC.

## Script Overview
- **Hook:** "IP is the address, so why do frames need a MAC?"
  - Show: Face-to-camera, then an Ethernet frame sketch with a MAC field highlighted.
- **Point 1:** "Ethernet and Wi-Fi deliver by MAC. ARP finds the MAC for an IP."
  - Show: Text overlay: IP chooses, MAC delivers.
- **Point 2:** "It broadcasts who has this IP, and the owner replies with its MAC."
  - Show: The Diagram, request arrow then reply arrow.
- **Point 3:** "For off-subnet traffic, it ARPs for the gateway, not the remote host."
  - Show: The bottom line of the Diagram, highlighted.
- **Example:** "`arp -a` shows the cache. Calling Stripe only ARPs for your router."
  - Show: Terminal running `arp -a`.
- **Takeaway:** "ARP asks the room who has an IP, and the owner answers with its MAC."
  - Show: Face-to-camera with text overlay of the Remember line.
