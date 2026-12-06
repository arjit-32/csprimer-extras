# Socket — What Exactly Is a Network Socket?

- **Series:** Core CS → Computer Networks (#13)
- **Why it matters:** Understand application-level network communication.

## Overview
A socket is the operating system's endpoint for network communication: the API your program uses to send and receive data over TCP or UDP. It lets apps use the network like a file (open, read, write, close) without handling packets. On Unix-like systems a socket is a file descriptor.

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
- After the handshake, both sides `send`/`recv` bytes. TCP is a **byte stream** with no message boundaries.
- One **listening socket** per port, one **connected socket** per client, identified by `(src IP, src port, dst IP, dst port)`.
- Types: stream (TCP), datagram (UDP), and Unix domain sockets (local only, via a file path).

## Example
```js
const net = require('net');
net.createServer(sock => sock.write('hello\n')).listen(4000);
```
- Express sits on Node's `http`, which sits on `net.Server`, a TCP listening socket.
- Each client gets its own `net.Socket`, available as `req.socket`.

## Watch Out
- A port is only a number; a socket is the endpoint bound to IP, port and protocol.
- A **WebSocket** is different: an application protocol (upgraded from HTTP) running on top of a TCP socket.
- Too many open connections can hit the OS file descriptor limit (`EMFILE`).
- Raw `net` servers must handle messages split or merged across `data` events.

## Remember
A socket is a file-like handle to one end of a network conversation.

## Script Overview
- **Hook:** "What is a socket, really?"
  - Show: Face-to-camera, then the word socket with "file descriptor" appearing beneath it.
- **Point 1:** "It is the OS endpoint your program reads and writes, just like a file."
  - Show: Text overlay: open, read, write, close.
- **Point 2:** "Servers bind, listen and accept. Each client gets its own connected socket."
  - Show: The Diagram, highlighting the server column and the accept line.
- **Point 3:** "A TCP socket gives you a byte stream, not messages."
  - Show: Text overlay of two sends arriving as one chunk.
- **Example:** "A tiny net server writes hello. Express is built on exactly this."
  - Show: The `net.createServer` code block, then `nc localhost 4000` in a terminal.
- **Takeaway:** "A socket is a file-like handle to one end of a network conversation."
  - Show: Face-to-camera with text overlay of the Remember line.
