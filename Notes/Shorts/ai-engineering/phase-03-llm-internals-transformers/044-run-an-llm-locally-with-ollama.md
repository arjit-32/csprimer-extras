# Run an LLM Locally with Ollama

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#44)
- **Why it matters:** Ollama runs open-weight models on your laptop in minutes, ideal for private experiments and offline prototyping.

## Overview
Ollama packages weights, format and inference engine. One command pulls a model, and your code talks to it over local HTTP like a cloud API.

## Diagram
```text
your code --HTTP POST--> Ollama server (localhost:11434) --> model weights on disk
          <--JSON reply-- /api/generate, /api/chat, /v1/...
```
*Ollama wraps an open-weight model in a local HTTP API.*

## How It Works
- `ollama pull llama3.2` downloads a model (names change; browse the library). `ollama run llama3.2` chats in the terminal.
- The server listens on port 11434 with `/api/generate`, `/api/chat` and an OpenAI-compatible `/v1`, so many client libraries work by changing the base URL.
- Bigger models need more RAM or GPU memory; small ones run slowly on CPU.

## Example
```python
import json, urllib.request
body = json.dumps({"model": "llama3.2", "prompt": "Say hi in 3 words.", "stream": False}).encode()
req = urllib.request.Request("http://localhost:11434/api/generate", data=body,
                             headers={"Content-Type": "application/json"})
print(json.load(urllib.request.urlopen(req))["response"])
```
Needs Ollama running with the model pulled. `stream: False` returns one JSON object, with the text in `response`.

## Watch Out
- Great for dev, demos and privacy-sensitive prototypes; production at scale uses dedicated inference servers. Test quality on your own tasks.
- Do not expose the Ollama port to a network without authentication.

## Key Takeaways
- Ollama turns an open-weight model into a local API.
- The OpenAI-compatible endpoint makes swapping local and hosted easy.
- Local is for prototyping, not scale.

## Remember
Ollama turns an open-weight model into a local HTTP server, so your laptop acts like an API.
