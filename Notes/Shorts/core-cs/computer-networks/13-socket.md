# Socket — What Exactly Is a Network Socket?

- **Series:** Core CS → Computer Networks (#13)
- **Why it matters:** Understand application-level network communication.

## Overview
A socket is the operating system's endpoint for network communication: the API your program uses to send and receive data over TCP or UDP. It lets apps use the network like a file (open, read, write, close). On Unix-like systems a socket is a file descriptor.

## Diagram
```text
  SERVER                                  CLIENT
  socket()                                socket()
  bind(ip, port)
  listen()    <-- listening socket
  accept()  <------ handshake ------>     connect()
     |
     +--> new connected socket per client
  send() / recv()  <--- byte stream --->  send() / recv()
  close()                                 close()
```
*The server keeps one listening socket and gets a new socket per client.*

## How It Works
- **Server:** `socket()`, `bind()` to an IP and port, `listen()`, then `accept()` returns a **new socket** per client.
- **Client:** `socket()` then `connect()`; the OS picks an ephemeral source port.
- After the handshake both sides send and receive bytes. TCP is a **byte stream** with no message boundaries.
- Types: stream (TCP), datagram (UDP), and Unix domain sockets (local only).

## Example
```js
const net = require('net');
net.createServer(sock => sock.write('hello\n')).listen(4000);
```
- Express sits on Node's `http`, which sits on `net.Server`, a TCP listening socket.
- Each client gets its own `net.Socket`, available as `req.socket`.

## Watch Out
- A port is just a number; a socket is the endpoint bound to IP, port and protocol. A **WebSocket** is different: an application protocol running on top of a TCP socket.
- Too many open connections can hit the file descriptor limit (`EMFILE`).

## Key Takeaways
- A socket is your program's handle to the network.
- Servers: one listening socket, one connected socket per client.
- TCP gives a byte stream, not messages.

## Remember
A socket is a file-like handle to one end of a network conversation.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [IBM: a typical client-server program flow chart](https://www.ibm.com/support/knowledgecenter/en/SSLTBW_2.3.0/com.ibm.zos.v2r3.halc001/o4ag1.htm) · credit: IBM
- [Kutztown University: socket programming flowchart (TCP client/server timeline)](https://faculty.kutztown.edu/frye/secure/CSC311/Handouts/SocketProgrammingFlowchart.pdf) · credit: Kutztown University
