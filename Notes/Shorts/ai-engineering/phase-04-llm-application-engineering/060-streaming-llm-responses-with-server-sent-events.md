# Streaming LLM Responses with Server-Sent Events

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#60)
- **Why it matters:** LLMs generate token by token; streaming lets users see text immediately instead of waiting for the whole answer.

## Overview
LLMs generate token by token, and a long answer takes many seconds. Streaming sends text as it is generated over one open HTTP connection, so users see the first token fast. It does not make the model faster.

## Diagram
```text
model --tokens--> backend --SSE--> browser
Content-Type: text/event-stream
data: Leave\n\n
data:  is\n\n
data:  24\n\n
```
*One response, one `data:` message per chunk, a blank line ends each.*

## How It Works
- Your backend forwards each provider chunk as a Server-Sent Event.
- SSE is one-way text over HTTP. Browsers read it with `EventSource` or `fetch` plus a stream reader.
- Usage numbers often arrive in the last chunk, so log cost at the end.
- The 200 status is already sent, so mid-stream errors need an error event.

## Example
```python
def tokens():
    for w in ["Leave", " is", " 24", " days."]:
        yield f"data: {w}\n\n"

@app.get("/chat")
def chat():
    return StreamingResponse(tokens(), media_type="text/event-stream")
```

## Watch Out
- Turn off proxy buffering (nginx, CDNs) or chunks arrive in a lump.
- Validate structured output only once the full text is in.

## Key Takeaways
- Streaming cuts perceived latency to time-to-first-token.
- SSE is the simple one-way transport.
- Plan for mid-stream errors and disconnects.

## Remember
Streaming does not speed up the model, it makes the wait feel short.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Chrome for Developers: how LLMs stream responses](https://developer.chrome.com/docs/ai/streaming?hl=en) · credit: Google Chrome for Developers
