# Subnet — Why Do We Need Subnets?

- **Series:** Core CS → Computer Networks (#5)
- **Why it matters:** Understand network segmentation.

## Overview
A subnet is a smaller logical network carved out of a larger IP range. One giant flat network means huge broadcast traffic, no isolation and messy routing. Subnets let you group machines, limit broadcasts, apply different security rules and keep routing tables small.

## Diagram
```text
  VPC 10.0.0.0/16
  +--------------------------+     +--------------------------+
  | public  10.0.1.0/24      |     | private 10.0.2.0/24      |
  |  Load balancer -> API    | --> |  PostgreSQL              |
  +--------------------------+     +--------------------------+
        ^                                  no route from internet
        |
     Internet
```
*A public and a private subnet inside one VPC.*

## How It Works
- An IP has a network part and a host part. The **subnet mask** marks the split (`255.255.255.0` = first 24 bits are network).
- Two hosts are on the **same subnet** if their IPs match under the mask; they talk directly (via switch, ARP).
- For a **different subnet**, the host sends the packet to its **default gateway** (router).
- Cloud example: a VPC `10.0.0.0/16` split into a public subnet `10.0.1.0/24` and a private subnet `10.0.2.0/24`.

## Example
- Express API in public subnet `10.0.1.0/24`, behind a load balancer.
- PostgreSQL in private subnet `10.0.2.0/24`, with no route from the internet.
- The API reaches the DB over the VPC's internal routing; outsiders can't, even knowing its IP.
- On one flat network, one compromised box could reach everything.

## Watch Out
- Subnet (Layer 3, IP grouping) is not VLAN (Layer 2, grouping of switch ports). They are often mapped one-to-one but are different things.
- Wrong subnet design causes classic "can't connect" bugs in VPCs and security groups.

## Remember
Subnets split one big network into smaller zones so you can isolate and control traffic.

## Script Overview
- **Hook:** "Why not put every device on one big network?"
  - Show: Face-to-camera, then a sketch of many devices on one flat line.
- **Point 1:** "A subnet is a smaller logical network carved out of a larger range."
  - Show: The VPC box in the Diagram being split into two subnets.
- **Point 2:** "The mask says which bits are network. Same subnet means direct delivery."
  - Show: Text overlay: 255.255.255.0 beside 10.0.1.x addresses.
- **Point 3:** "Different subnet? The packet goes to the default gateway."
  - Show: Arrow in the Diagram from the public subnet to the private one via a router.
- **Example:** "The API sits in a public subnet. The database sits in a private one, with no internet route."
  - Show: The Diagram, with the internet arrow stopping at the public subnet.
- **Takeaway:** "Subnets split one big network into zones, so you can isolate and control traffic."
  - Show: Face-to-camera with text overlay of the Remember line.
