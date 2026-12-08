# Streaming LLM Responses with Server-Sent Events

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#60)
- **Why it matters:** LLMs generate token by token; streaming lets users see text immediately instead of waiting for the whole answer.

## Overview
LLMs generate token by token, and a long answer can take many seconds, so a blank screen feels broken. Streaming sends text as it is generated over one open HTTP connection, cutting perceived latency to the time of the first token.

## Diagram
```text
model --tokens--> your backend --SSE--> browser
                                |
 HTTP/1.1 200  Content-Type: text/event-stream
 data: Leave\n\n
 data:  is\n\n
 data:  24\n\n
 data:  days.\n\n

 one open connection, one message per chunk, blank line ends each
```
*Server-Sent Events carry each chunk as a data line over a single HTTP response.*

## How It Works
- The provider streams chunks of text as it generates them, and your backend forwards each chunk to the browser.
- **Server-Sent Events (SSE):** a one-way, text-based stream over HTTP with content type `text/event-stream`. Messages look like `data: ...` followed by a blank line.
- Browsers consume it with `EventSource` or `fetch` plus a stream reader.
- Usage numbers often arrive at the end, so cost logging must wait for the final chunk.
- Errors can occur mid-stream after a 200 status was already sent, so send an error event.

## Example
```python
from fastapi import FastAPI
from fastapi.responses import StreamingResponse

app = FastAPI()

def tokens():
    for w in ["Leave", " is", " 24", " days."]:
        yield f"data: {w}\n\n"

@app.get("/chat")
def chat():
    return StreamingResponse(tokens(), media_type="text/event-stream")
```
FastAPI streaming, where the generator stands in for a model stream. Each `yield` becomes one SSE message the browser can render as it arrives.

## Watch Out
- Disable proxy buffering (nginx and CDNs can hold chunks back) and send keep-alive comments for long gaps.
- Handle mid-stream errors and client disconnects (#61).
- Validate structured output only after the full text is available.
- Moderation or guardrails on partial text are harder; plan for it.

## Remember
Streaming does not make the model faster, it makes the wait feel short by showing tokens as they arrive.

## Script Overview
- **Hook:** "Nobody wants to stare at a blank screen for ten seconds."
  - Show: screen recording of a chat that stays blank, then streams.
- **Point 1:** "The provider streams chunks and your backend forwards them."
  - Show: the Diagram's top line.
- **Point 2:** "SSE is a one-way text stream over HTTP, with data lines and blank-line separators."
  - Show: the Diagram's raw event lines.
- **Point 3:** "Watch for proxy buffering, mid-stream errors and late usage numbers."
  - Show: text overlay listing the three gotchas.
- **Example:** "A FastAPI endpoint yields four SSE messages."
  - Show: the code block and the browser rendering tokens.
- **Takeaway:** "Streaming does not speed up the model; it makes the wait feel short."
  - Show: face-to-camera with the Remember line overlaid.
