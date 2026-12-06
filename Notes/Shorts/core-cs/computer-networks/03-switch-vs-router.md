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
- Switch: learns which MAC lives on which port by watching source MACs, keeps a MAC table, and sends each frame only to the right port. Unknown destinations are flooded to all ports.
- Router: reads the destination IP, finds the best matching prefix in its routing table, and forwards to the next hop.
- A router separates **broadcast domains**; a basic switch does not.
- A home "router" is really a router, switch, Wi-Fi access point, DHCP server and NAT in one box.

## Example
- Two laptops on the same switch: `fetch('http://192.168.1.20:3000')` stays on the LAN, switched by MAC, no router needed.
- `api.stripe.com` goes to the default gateway (router), which forwards by IP across the internet.
- If a microservice in another subnet is unreachable, suspect the router, routes or firewall rules, not the switch.

## Watch Out
- A hub repeats every signal to all ports (no intelligence, collisions); a switch sends frames only where needed.
- "Same network" means traffic stays on the switch; leaving it goes through the default gateway.

## Remember
A switch moves frames inside a network by MAC; a router moves packets between networks by IP.

## Script Overview
- **Hook:** "Switch and router look alike. What is the difference?"
  - Show: Face-to-camera, with a text overlay of the two words.
- **Point 1:** "A switch learns which MAC lives on which port, and forwards frames inside one network."
  - Show: The Diagram, highlighting the switch and the A to B path.
- **Point 2:** "A router reads the destination IP and forwards between networks."
  - Show: The Diagram, highlighting the router and the Stripe path.
- **Point 3:** "Your home router is really a router, switch, access point, DHCP server and NAT in one box."
  - Show: Text overlay listing the five roles.
- **Example:** "Same-LAN traffic is switched by MAC. Stripe traffic leaves via the default gateway."
  - Show: The two `fetch` calls from the Example next to the Diagram paths.
- **Takeaway:** "A switch moves frames inside a network; a router moves packets between networks."
  - Show: Face-to-camera with text overlay of the Remember line.
