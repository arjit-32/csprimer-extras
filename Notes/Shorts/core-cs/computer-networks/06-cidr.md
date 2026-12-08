# CIDR — What Does /24 Actually Mean?

- **Series:** Core CS → Computer Networks (#6)
- **Why it matters:** Understand IP address ranges.

## Overview
CIDR (Classless Inter-Domain Routing) writes an IP range as `address/prefix-length`. The number after the slash is how many leading bits are the **network** part. It replaced the old fixed Class A/B/C scheme, which wasted addresses, and allows ranges of any size.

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
- `/24` fixes the first 24 bits; the remaining `32 - 24 = 8` bits are for hosts.
- Addresses = `2^(32 - prefix)`: `/24` = 256, `/16` = 65,536, `/32` = 1 (a single host).
- `10.0.1.0/24` covers `10.0.1.0` to `10.0.1.255`, and equals the mask `255.255.255.0`.
- In traditional IPv4 subnets the first address is the network address and the last is broadcast, leaving 254 usable hosts. Cloud providers reserve a few more.
- A bigger number after the slash means a smaller range.

## Example
```js
// uses the 'ipaddr.js' package
const ipaddr = require('ipaddr.js');
const ok = ipaddr.parse(req.ip).match(ipaddr.parseCIDR('10.0.1.0/24'));
```
Checks whether the client IP falls in an allowed range, e.g. for an admin-only route. A security group rule allowing port 5432 only from `10.0.1.0/24` works the same way.

## Watch Out
- CIDR and a subnet mask carry the same information: `/24` is `255.255.255.0`.
- `0.0.0.0/0` means "everything"; putting it on a database port is a classic mistake.

## Remember
`/N` means N bits are locked as the network, so the rest decide how many addresses you get.

## Script Overview
- **Hook:** "What does the /24 in an IP range actually mean?"
  - Show: Face-to-camera, then `10.0.1.0/24` as large text.
- **Point 1:** "The number after the slash is how many leading bits are the network part."
  - Show: The bit breakdown in the Diagram with the 24 network bits highlighted.
- **Point 2:** "Addresses equal two to the power of 32 minus the prefix. So /24 is 256."
  - Show: The Diagram bottom lines, with the /16 and /32 sizes.
- **Point 3:** "Bigger number, smaller range. And /24 is just the mask 255.255.255.0."
  - Show: Text overlay showing /24 and 255.255.255.0 side by side.
- **Example:** "Allow the database port only from 10.0.1.0/24. Never open it to 0.0.0.0/0."
  - Show: A security-group rule on screen, with 0.0.0.0/0 crossed out in red.
- **Takeaway:** "Slash N locks N bits as network; the rest set the range size."
  - Show: Face-to-camera with text overlay of the Remember line.
