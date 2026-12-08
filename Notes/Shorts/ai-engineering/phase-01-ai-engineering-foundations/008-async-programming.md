# Why Async Python Matters for AI

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#8)
- **Why it matters:** LLM calls take seconds; async lets one server handle many waiting requests instead of blocking on each.

## Overview
An LLM call is mostly waiting on the network. If your server blocks during that wait, it serves nobody else. Async lets the program do other work while waiting, the same event-loop idea as Node.js, via `asyncio`.

## Diagram
```text
time -->   0s            1s
call a:    |--- waiting ---|
call b:    |--- waiting ---|     one event loop, one thread
call c:    |--- waiting ---|
total with gather: ~1s       one after another: ~3s
```
*Waiting overlaps, so three one-second calls finish in about one second.*

## How It Works
- `async def` defines a coroutine; `await` is where it pauses and hands control to the event loop.
- The loop runs other ready coroutines, then resumes this one when its wait finishes.
- `asyncio.gather` runs several coroutines concurrently.
- Async helps with waiting (I/O), not heavy computation; CPU work still blocks the loop.

## Example
```python
async def fake_llm(q):
    await asyncio.sleep(1)                # pretend network wait
    return f"answer to {q}"

async def main():
    return await asyncio.gather(*(fake_llm(q) for q in "abc"))

print(asyncio.run(main()))   # all three in about 1 second, not 3
```

## Watch Out
- A sync call (`time.sleep`, a blocking SDK) inside async code blocks the whole event loop.
- Unbounded `gather` over thousands of requests hits provider rate limits; cap concurrency with a semaphore.

## Key Takeaways
- Async overlaps waiting, so throughput goes up.
- It doesn't make any single model call faster.
- One blocking call can freeze everything.

## Remember
Async lets one process juggle many waiting calls, as long as you never block the event loop.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [FastAPI docs: "Concurrent Burgers" illustrated async/await analogy](https://fastapi.tiangolo.com/async/) · credit: Sebastian Ramirez / FastAPI
