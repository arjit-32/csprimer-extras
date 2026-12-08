# Port — IP Finds the Machine. Port Finds the Application.

- **Series:** Core CS → Computer Networks (#12)
- **Why it matters:** Understand how network traffic reaches applications.

## Overview
A port is a 16-bit number (0-65535) that, with the protocol (TCP or UDP), identifies which application on a machine should receive incoming traffic. A machine has one IP but runs many network programs, so IP alone can't pick the program.

## How It Works
- The Transport layer (TCP/UDP) puts source and destination ports in its header.
- A server **listens** on a port (HTTP 80, HTTPS 443, SSH 22, PostgreSQL 5432) and the OS delivers matching traffic to that process.
- A client gets a temporary **ephemeral port** as source (IANA suggests 49152-65535; Linux commonly uses 32768-60999).
- A connection is identified by `(src IP, src port, dst IP, dst port)` plus protocol, so one server port can serve thousands of clients.
- Ports 0-1023 are "well-known" and typically need elevated privileges to bind on Unix-like systems.

## Example
```js
app.listen(process.env.PORT || 3000);
```
- This tells the OS: send TCP traffic for this port to this process.
- A second app on the same port fails with `EADDRINUSE`.
- Docker `-p 8080:3000` maps host port 8080 to container port 3000.

## Watch Out
- A port is just a number; a socket is the OS endpoint tied to IP, port and protocol.
- TCP port 53 and UDP port 53 are separate.
- "Connection refused" means the machine is reachable but nothing listens on that port.

## Remember
IP picks the machine, port picks the program.

## Script Overview
- **Hook:** "One IP, many programs. How does data find the right one?"
  - Show: Face-to-camera, then a terminal listing listening ports.
- **Point 1:** "A port is a 16-bit number that, with the protocol, names the application."
  - Show: Text overlay: 0 to 65535, with 80, 443, 22 and 5432 labelled.
- **Point 2:** "Servers listen on known ports. Clients get temporary ephemeral ports."
  - Show: Text overlay of a client port 51000 connecting to server port 443.
- **Point 3:** "Source IP, source port, destination IP, destination port: that tuple identifies a connection."
  - Show: Text overlay of the 4-tuple, repeated with different client ports.
- **Example:** "`app.listen(3000)` claims the port. A second app gets EADDRINUSE."
  - Show: The code block, then two terminals where the second one fails.
- **Takeaway:** "IP picks the machine, port picks the program."
  - Show: Face-to-camera with text overlay of the Remember line.
