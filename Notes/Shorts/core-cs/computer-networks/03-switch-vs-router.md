# Switch vs Router: What's the Difference?

- **Series:** Core CS → Computer Networks (#3)
- **Why it matters:** Understand network infrastructure.

## Overview
A **switch** connects devices inside one network and forwards Ethernet frames by MAC address (Layer 2). A **router** connects different networks and forwards IP packets by IP address (Layer 3). Switches build a LAN; routers link LANs together and to the internet.

## Diagram
```text
  Laptop A --+                          +-- Internet
  Laptop B --+--[ SWITCH ]--[ ROUTER ]--+
  Server   --+   by MAC       by IP     (default gateway)

  A -> B : stays inside the switch (MAC table)
  A -> api.stripe.com : switch -> router -> internet (IP prefix)
```
*The switch builds the LAN; the router is the way out.*

## How It Works
- Switch: learns which MAC lives on which port from source MACs, keeps a MAC table, and sends each frame only to the right port. Unknown destinations are flooded.
- Router: reads the destination IP, finds the best matching prefix in its routing table, and forwards to the next hop.
- A router separates **broadcast domains**; a basic switch does not.
- A home "router" is really a router, switch, Wi-Fi access point, DHCP server and NAT in one box.

## Example
- Laptop to laptop on the same switch (`192.168.1.20`): switched by MAC, no router.
- `api.stripe.com`: sent to the default gateway (router), which forwards by IP.
- Microservice in another subnet unreachable? Suspect routes or firewall rules, not the switch.

## Watch Out
- A hub repeats every signal to all ports; a switch sends frames only where needed.
- Leaving your local network always goes through the default gateway.

## Key Takeaways
- Switch: inside a network, by MAC.
- Router: between networks, by IP.
- The default gateway is your door out.

## Remember
A switch moves frames inside a network by MAC; a router moves packets between networks by IP.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Cloudflare: what is a network switch, and switch vs router](https://www.cloudflare.com/learning/network-layer/what-is-a-network-switch) · credit: Cloudflare
- [TechTarget: router, switch and hub differences (hub vs switch diagram)](https://searchnetworking.techtarget.com/answer/Difference-between-a-router-switch-and-a-hub) · credit: TechTarget
