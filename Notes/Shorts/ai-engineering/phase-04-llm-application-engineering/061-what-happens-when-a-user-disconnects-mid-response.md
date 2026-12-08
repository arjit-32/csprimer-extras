# What Happens When a User Disconnects Mid-Response?

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#61)
- **Why it matters:** If you do not cancel the upstream model call, you keep paying for tokens nobody will read.

## Overview
Users close tabs mid-answer. Nothing automatically tells the provider to stop, so your server keeps pulling tokens and you keep paying unless you cancel the upstream call.

## Diagram
```text
Browser -> Proxy -> Your server -> Provider
   X tab closed         |
        detect disconnect, then:
        1 close upstream stream (tokens stop)
        2 release DB, locks, rate-limit slots
        3 decide: save the partial reply?
```
*Cancellation must travel through every layer.*

## How It Works
- Your framework can detect the closed connection (a disconnect check or a cancelled task).
- Stop iterating and close the provider stream. Providers typically bill for tokens generated up to cancellation.
- Release resources, and decide whether to persist the partial answer.
- A Stop button should trigger the same path.

## Example
```python
async for chunk in provider_stream:
    if await request.is_disconnected():
        await provider_stream.aclose()   # stop upstream
        break
    yield f"data: {chunk}\n\n"
```

## Watch Out
- Use `finally` so cleanup always runs. Exact cancel and billing behaviour varies by provider.
- Track cancelled requests and wasted tokens.

## Key Takeaways
- A disconnect does not stop the model call by itself.
- Cancel upstream and release resources.
- Measure wasted tokens.

## Remember
When the user leaves, the model call should leave too.
