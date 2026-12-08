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
- Every ACK carries a **receive window**: how many more bytes the receiver can accept now.
- The sender keeps no more than that many unacknowledged bytes in flight.
- As the app reads, the window grows; as the buffer fills, it shrinks, down to **zero**.
- At zero the sender pauses and probes until space reappears.

## Example
```js
app.get('/big', (req, res) => {
  pipeline(fs.createReadStream('big.bin'), res, () => {}); // backpressure
});
```
- A slow client fills the socket buffer, `res.write()` returns `false`, and `pipeline` pauses the file read until `'drain'`.
- Ignoring that and writing anyway buffers everything in Node's memory.

## Watch Out
- Flow control protects the **receiver's** buffer; congestion control protects the **network**. The sender obeys the smaller of the two windows.
- A slow consumer slows the producer all the way down the stack (backpressure).

## Key Takeaways
- The receiver advertises how much room it has.
- The sender never exceeds that window.
- Honor backpressure in your code too.

## Remember
The receiver says how much room it has, and the sender never sends more than that.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Open University: TCP windowing and flow control](https://www.open.edu/openlearncreate/mod/oucontent/view.php?id=129631&section=4) · credit: The Open University
- [IBM: TCP flow control and the sliding window](https://www.ibm.com/docs/en/SSGSG7_7.1.1/com.ibm.itsm.perf.doc/c_network_sliding_window.html) · credit: IBM
