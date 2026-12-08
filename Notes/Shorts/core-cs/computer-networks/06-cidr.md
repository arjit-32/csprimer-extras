# CIDR — What Does /24 Actually Mean?

- **Series:** Core CS → Computer Networks (#6)
- **Why it matters:** Understand IP address ranges.

## Overview
CIDR (Classless Inter-Domain Routing) writes an IP range as `address/prefix-length`. The number after the slash is how many leading bits are the **network** part. It replaced the old fixed Class A/B/C scheme and allows ranges of any size.

## Diagram
```text
  10.0.1.0/24

  00001010.00000000.00000001 . 00000000
  |<------- 24 network bits ------->|  |<- 8 host bits ->|
                                        2^8 = 256 addresses

  /16 -> 65,536     /24 -> 256     /32 -> 1
  mask for /24 = 255.255.255.0
```
*The prefix length is how many leading bits are locked as network.*

## How It Works
- `/24` fixes the first 24 bits; the other `32 - 24 = 8` bits are for hosts.
- Addresses = `2^(32 - prefix)`: `/24` = 256, `/16` = 65,536, `/32` = 1 host.
- `10.0.1.0/24` covers `10.0.1.0` to `10.0.1.255` and equals mask `255.255.255.0`.
- Traditionally the first and last addresses are network and broadcast (254 usable); cloud providers reserve a few more. A bigger prefix number means a smaller range.

## Example
```js
const ipaddr = require('ipaddr.js');
const range = ipaddr.parseCIDR('10.0.1.0/24');
const ok = ipaddr.parse(req.ip).match(range);
```
- Checks if the client IP is in an allowed range.
- A security group rule allowing port 5432 only from `10.0.1.0/24` works the same way.

## Watch Out
- CIDR and a subnet mask carry the same information: `/24` is `255.255.255.0`.
- `0.0.0.0/0` means "everything"; on a database port it is a classic mistake.

## Key Takeaways
- `/N` means N bits are network.
- Addresses in the range = `2^(32-N)`.
- Bigger N, smaller range.

## Remember
`/N` locks N bits as the network; the rest decide how many addresses you get.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Linuxize: CIDR notation and subnetting explained (network vs host bits)](https://linuxize.com/post/cidr-notation-and-subnetting-explained/) · credit: Linuxize
- [DigitalOcean: understanding IP addresses, subnets and CIDR notation](https://www.digitalocean.com/community/tutorials/understanding-ip-addresses-subnets-and-cidr-notation-for-networking) · credit: DigitalOcean
