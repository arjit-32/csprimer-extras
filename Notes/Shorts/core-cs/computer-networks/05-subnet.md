# Subnet — Why Do We Need Subnets?

- **Series:** Core CS → Computer Networks (#5)
- **Why it matters:** Understand network segmentation.

## Overview
A subnet is a smaller logical network carved out of a larger IP range. One giant flat network means heavy broadcast traffic, no isolation and messy routing. Subnets let you group machines, limit broadcasts and apply different security rules.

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
- Two hosts are on the **same subnet** if their IPs match under the mask; they talk directly.
- For a different subnet, the host sends the packet to its **default gateway**.
- In a VPC, you split the range into subnets with different routing.

## Example
- Express API in the public subnet, behind a load balancer.
- PostgreSQL in the private subnet, with no route from the internet.
- The API reaches the DB over internal routing; outsiders can't, even knowing its IP.

## Watch Out
- A subnet (Layer 3, IP grouping) is not a VLAN (Layer 2, grouping of switch ports). They are often mapped one-to-one but differ.
- Wrong subnet or route design causes classic "can't connect" bugs in VPCs.

## Key Takeaways
- A subnet is a smaller network inside a bigger range.
- Same subnet means direct; different subnet goes via the gateway.
- Put databases in private subnets.

## Remember
Subnets split one big network into smaller zones so you can isolate and control traffic.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Cloudflare: what is a subnet and how subnetting works](https://www.cloudflare.com/learning/network-layer/what-is-a-subnet) · credit: Cloudflare
