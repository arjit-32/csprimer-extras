# How Does TCP Tell You to Slow Down?

- **Series:** Core CS → Computer Networks (#17)
- **Why it matters:** Understand receiver-side traffic control.

## Overview
Flow control stops a fast sender from overwhelming a slow receiver. The receiver has a limited buffer; if data arrives faster than the application reads it, the buffer overflows and data is dropped.

## Diagram
```text
 Sender                                   Receiver
   |---- 4 KB data ------------------------>|
   |<--- ACK, window = 2 KB ----------------|  app reading slowly
   |---- 2 KB data ------------------------>|
   |<--- ACK, window = 0 -------------------|  buffer full
   |     (sender pauses, sends probes)      |
   |<--- ACK, window = 4 KB ----------------|  app caught up
   |---- more data ------------------------>|
```
*Each ACK advertises the receive window; at zero the sender waits.*

## How It Works
- Every TCP acknowledgement carries a **receive window**: how many more bytes the receiver can accept right now.
- The sender may only have that many unacknowledged bytes in flight.
- As the application reads, the window grows; if the buffer fills, it shrinks, down to **zero**.
- At zero the sender pauses and periodically probes until the receiver advertises space again.

## Example
Streaming a large file to a slow client: the socket buffer fills, TCP's window shrinks, and `res.write()` starts returning `false`. `pipeline` pauses the file read until `'drain'`, so memory stays flat. Ignoring the `false` and writing anyway buffers everything in Node's memory.

```js
app.get('/big', (req, res) => {
  pipeline(fs.createReadStream('big.bin'), res, () => {}); // handles backpressure
});
```

## Watch Out
- **Commonly confused with congestion control:** flow control protects the **receiver's** buffer; congestion control protects the **network**.
- The sender obeys both: it is limited by the smaller of the receive window and the congestion window.
- A slow consumer automatically slows the producer, all the way down the stack (backpressure).

## Remember
The receiver says how much room it has, and the sender never sends more than that.

## Script Overview
- **Hook:** "How does a slow receiver tell a fast sender to slow down?"
  - Show: Face-to-camera, then the flow-control diagram.
- **Point 1:** "Every ACK carries a receive window: how many more bytes the receiver can take."
  - Show: Diagram: highlight the window values in the ACK lines.
- **Point 2:** "The sender keeps no more than that in flight; a zero window pauses it."
  - Show: Diagram: highlight the window = 0 line and the pause line.
- **Point 3:** "That protects the receiver. Congestion control protects the network; the sender obeys both."
  - Show: Text overlay: "receiver buffer vs network capacity".
- **Example:** "Streaming a file with pipeline pauses reading on drain, so memory stays flat."
  - Show: Code block with the pipeline route from this file.
- **Takeaway:** "The receiver says how much room it has, and the sender never sends more than that."
  - Show: Face-to-camera with the Remember line as a text overlay.
