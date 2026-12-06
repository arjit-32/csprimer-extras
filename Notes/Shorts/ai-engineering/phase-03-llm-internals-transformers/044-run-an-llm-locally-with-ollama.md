# Run an LLM Locally with Ollama

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#44)
- **Why it matters:** Ollama lets you run open-weight models on your laptop in minutes, which is ideal for private experiments and offline prototyping.

## Overview
Running an open-weight model by hand means downloading weights, picking a format, setting up an inference engine and managing memory. Ollama packages that: one command pulls a model, another serves it, and your code talks to it over local HTTP like a cloud API.

## Diagram
```text
+-------------+  HTTP POST   +---------------------+   +---------+
| your code   | -----------> | Ollama server       |-->| model   |
| (Python...) | <----------- | localhost:11434     |   | weights |
+-------------+  JSON reply  | /api/generate       |   | on disk |
                             | /api/chat, /v1/...  |   +---------+
                             +---------------------+

 ollama pull llama3.2   -->  download weights
 ollama run  llama3.2   -->  chat in terminal
```
*Ollama wraps an open-weight model in a local HTTP API.*

## How It Works
- **Install** Ollama from its website, then `ollama pull llama3.2` to download a model (names change; browse the Ollama library).
- **Chat in terminal:** `ollama run llama3.2`.
- **Server:** a REST API on port 11434, e.g. `POST /api/generate` and `POST /api/chat`, plus an OpenAI-compatible endpoint under `/v1`, so many client libraries work by changing the base URL.
- **Hardware:** models are often quantised; bigger models need more RAM or GPU memory. Small models run on ordinary laptops, slowly on CPU only.
- **Quality:** depends on model size and hardware; do not expect parity with top hosted models.

## Example
```python
import json, urllib.request

body = json.dumps({"model": "llama3.2", "prompt": "Say hi in 3 words.",
                   "stream": False}).encode()
req = urllib.request.Request("http://localhost:11434/api/generate", data=body,
                             headers={"Content-Type": "application/json"})
print(json.load(urllib.request.urlopen(req))["response"])
# e.g. Hello, how are you?  (varies by model and run)
```
Needs Ollama running with the model pulled. `stream: False` returns one JSON object (otherwise JSON lines), and the text is in `response`.

## Watch Out
- Great for development, demos, privacy-sensitive prototypes and offline work; production at scale usually uses dedicated inference servers and GPUs.
- Test quality on your own tasks; small local models are weaker at reasoning and long instructions.
- The OpenAI-compatible endpoint lets you swap between local and hosted models with little code change.
- Common mistake: exposing the local Ollama port to a network without authentication.

## Remember
Ollama turns an open-weight model into a local HTTP server, so your code can treat your laptop like an API.

## Script Overview
- **Hook:** "Run an LLM on your laptop with two commands."
  - Show: terminal typing ollama pull then ollama run.
- **Point 1:** "Ollama downloads, stores and serves open-weight models."
  - Show: the Diagram's right-hand boxes.
- **Point 2:** "Your code calls localhost on port 11434, with an OpenAI-compatible endpoint too."
  - Show: the Diagram's arrows between code and server.
- **Point 3:** "Local models are smaller and weaker, and the port must not be exposed unauthenticated."
  - Show: text overlay: do not expose port 11434.
- **Example:** "A short Python request to /api/generate returns the response field."
  - Show: the code block and a terminal run.
- **Takeaway:** "Ollama makes your laptop an LLM API for private prototyping."
  - Show: face-to-camera with the Remember line overlaid.
