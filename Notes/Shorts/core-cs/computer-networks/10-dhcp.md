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
The exchange is called **DORA**, run over UDP (client port 68, server port 67):
- **Discover:** the new device broadcasts "any DHCP server?" (no IP yet, so source is `0.0.0.0`).
- **Offer:** a DHCP server (usually your router) offers an address from its pool.
- **Request:** the client broadcasts that it accepts the offer.
- **Acknowledge:** the server confirms and grants a **lease** for a set time; the client renews before it expires.

## Example
- A laptop joins Wi-Fi, gets `192.168.1.23` via DHCP, and runs `app.listen(3000)`.
- A week later the lease changes to `192.168.1.41` and a teammate's saved URL breaks.
- Fix: a **DHCP reservation** on the router (binds the IP to the MAC), or use hostnames or service discovery.
- Production servers usually get static or reserved IPs, or sit behind a stable DNS name or load balancer.

## Watch Out
- DHCP gives you *your* address and the DNS server to use; DNS turns *names* into addresses.
- A static IP is set manually and never leased.
- Leases explain why IPs change and why two devices can briefly clash.

## Remember
DHCP is a receptionist who lends your device an address and the network settings that go with it.

## Script Overview
- **Hook:** "Who gave your computer its IP address? You never asked for one."
  - Show: Face-to-camera, then terminal output of your current IP.
- **Point 1:** "DHCP hands out IP, mask, gateway and DNS the moment you join a network."
  - Show: Text overlay listing the four settings.
- **Point 2:** "It runs as DORA: Discover, Offer, Request, Acknowledge."
  - Show: The Diagram, revealing one arrow at a time.
- **Point 3:** "The address is a lease. It expires, and it can change."
  - Show: The ACK line of the Diagram with the lease highlighted.
- **Example:** "A laptop's IP changed after a week and broke a teammate's URL. Reserve it, or use hostnames."
  - Show: Two terminal snippets showing 192.168.1.23 then 192.168.1.41.
- **Takeaway:** "DHCP lends your device an address and the settings that go with it."
  - Show: Face-to-camera with text overlay of the Remember line.
