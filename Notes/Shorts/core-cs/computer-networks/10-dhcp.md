# DHCP — Who Gave Your Computer Its IP Address?

- **Series:** Core CS → Computer Networks (#10)
- **Why it matters:** Understand automatic network configuration.

## Overview
DHCP (Dynamic Host Configuration Protocol) automatically gives a device its network settings when it joins: IP address, subnet mask, default gateway and DNS servers. Without it, you would configure every device by hand and avoid IP conflicts yourself.

## Diagram
```text
  New device                              DHCP server (router)
      | --- DISCOVER (broadcast, src 0.0.0.0) --> |
      | <-- OFFER  192.168.1.23 + mask/gw/DNS --- |
      | --- REQUEST (I accept 192.168.1.23) ----> |
      | <-- ACK  lease: 24h ---------------------- |

  UDP: client port 68, server port 67
```
*DORA: Discover, Offer, Request, Acknowledge.*

## How It Works
The exchange is **DORA**, over UDP (client port 68, server port 67):
- **Discover:** the new device broadcasts "any DHCP server?" (source `0.0.0.0`, since it has no IP yet).
- **Offer:** a server (usually your router) offers an address from its pool.
- **Request:** the client says it accepts that offer.
- **Acknowledge:** the server confirms and grants a **lease**; the client renews before it expires.

## Example
- A laptop gets `192.168.1.23` from DHCP and runs `app.listen(3000)`.
- A week later the lease changes to `192.168.1.41` and a teammate's saved URL breaks.
- Fix: a **DHCP reservation** on the router (binds the IP to the MAC), or use hostnames.

## Watch Out
- DHCP gives you *your* address and the DNS server to use; DNS turns *names* into addresses.
- Production servers use static or reserved IPs, or sit behind a stable DNS name or load balancer.

## Key Takeaways
- DHCP hands out IP, mask, gateway and DNS automatically.
- Addresses are leased, so they can change.
- Use reservations or names when an address must stay stable.

## Remember
DHCP is a receptionist who lends your device an address and the settings that go with it.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Educative: the DHCP DORA process (four-step diagram)](https://educative.io/answers/what-is-the-dhcp-dora-process) · credit: Educative
