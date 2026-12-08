# ARP — How Does Your Computer Find Another Device?

- **Series:** Core CS → Computer Networks (#11)
- **Why it matters:** Understand IP-to-MAC address resolution.

## Overview
ARP (Address Resolution Protocol) finds the **MAC address** that goes with an **IPv4 address** on the local network. IP picks the destination, but Ethernet and Wi-Fi frames are delivered by MAC, so ARP bridges the two. (IPv6 uses Neighbor Discovery instead.)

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
- The machine checks its **ARP cache** for the target IP first.
- On a miss, it **broadcasts** "Who has 192.168.1.20?" to the LAN.
- The owner replies directly (unicast) with its MAC; the sender caches it briefly and sends the frame.
- For a destination outside the subnet, it ARPs for the **default gateway's** MAC instead.

## Example
```bash
arp -a   # show the local ARP cache (IP to MAC)
```
- `fetch('http://192.168.1.20:3000')` on the LAN: the OS ARPs first (invisible to Node), then TCP proceeds.
- Calling `api.stripe.com`: the OS only ARPs for the router.

## Watch Out
- DNS maps name to IP; ARP maps IP to MAC and only works on the local segment.
- ARP has no authentication, so a malicious device can lie (ARP spoofing).

## Key Takeaways
- ARP turns an IPv4 address into a MAC on the local link.
- Broadcast to ask, unicast to answer, then cache.
- Off-subnet traffic ARPs for the gateway.

## Remember
ARP asks the whole room "who has this IP?" and the owner answers with its MAC.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Splunk: what is ARP, with a LAN diagram of Machine A reaching Machine B](https://www.splunk.com/en_us/blog/learn/address-resolution-protocol-arp) · credit: Splunk
- [Cougarnet (Univ. of Houston): ARP request packet diagram and host flowchart](https://cot-cn.cougarnet.uh.edu/docs/compnet/030-arp.html) · credit: University of Houston
