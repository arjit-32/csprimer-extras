# What Happens When a User Disconnects Mid-Response?

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#61)
- **Why it matters:** If you do not cancel the upstream model call, you keep paying for tokens nobody will read.

## Overview
Users close tabs, navigate away or lose network while an answer is streaming. Nothing automatically tells the model provider to stop, so your server keeps pulling tokens and billing continues.

## Diagram
```text
+---------+    +-------+    +-------------+    +----------+
| Browser |--->| Proxy |--->| Your server |--->| Provider |
+---------+    +-------+    +-------------+    +----------+
     X tab closed                  |
                                   v
                    detect disconnect, then:
                    1. close upstream stream --> tokens stop
                    2. release DB, locks, rate-limit slots
                    3. decide whether to save the partial reply
```
*Cancellation has to travel through every layer, from browser to provider.*

## How It Works
- The browser closes the connection; your framework can detect it (often a cancelled task or a disconnect check).
- On detection, stop iterating the provider stream and close it, which signals the provider to stop where it supports that.
- Providers typically bill for tokens generated up to cancellation, so cancelling early saves money.
- Release database connections, locks and rate-limit slots, and decide whether to persist the partial answer.
- A Stop button in the UI should trigger the same path.

## Example
```python
from fastapi import Request

async def stream(request: Request, provider_stream):
    async for chunk in provider_stream:
        if await request.is_disconnected():
            await provider_stream.aclose()  # stop upstream
            break
        yield f"data: {chunk}\n\n"
```

On each chunk we check whether the client is gone, and if so close the upstream stream. Exact cancellation and billing behaviour depend on the provider; check its docs.

## Watch Out
- Cancellation must travel through every layer: browser, proxy, your server, provider call.
- Use `finally` blocks so cleanup always runs; background tasks can keep running after the response ends.
- Save partial output deliberately if the conversation continues later.
- Count cancelled requests and wasted tokens in metrics.

## Remember
When the user leaves, the model call should leave too.

## Script Overview
- **Hook:** "You closed the tab mid-answer. Is the model still generating, and billing you?"
  - Show: Face-to-camera, then cut to the diagram with a red X on the browser box.
- **Point 1:** "Nothing tells the provider to stop. Your server has to notice the disconnect."
  - Show: Diagram: highlight the 'detect disconnect' step.
- **Point 2:** "Close the upstream stream and free connections, locks and rate-limit slots."
  - Show: Diagram: the numbered cleanup list.
- **Point 3:** "A Stop button should trigger the same cancel path."
  - Show: Text overlay: 'Stop button = same path'.
- **Example:** "Check the client per chunk; if gone, close the provider stream and break."
  - Show: Code block from Example, highlighting the is_disconnected line.
- **Takeaway:** "When the user leaves, the model call should leave too."
  - Show: Face-to-camera with the Remember line as a text overlay.
