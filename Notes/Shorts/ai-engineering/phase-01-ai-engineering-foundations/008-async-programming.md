# Why Async Python Matters for AI

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#8)
- **Why it matters:** LLM calls take seconds; async lets one server handle many waiting requests instead of blocking on each.

## Overview
An LLM call is mostly waiting on the network, often for seconds. If your server blocks during that wait, it can serve nobody else. Async lets the program do other work while waiting, the same event-loop idea as Node.js, via `asyncio`.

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
- `async def` defines a coroutine, a function that can pause.
- `await` marks where it pauses and hands control back to the event loop.
- The loop runs other ready coroutines; when the awaited thing finishes, the coroutine resumes.
- `asyncio.gather` runs several coroutines concurrently and collects the results.
- Async helps with waiting (I/O), not heavy computation; CPU work still blocks the loop.

## Example
```python
import asyncio, time

async def fake_llm(q):
    await asyncio.sleep(1)       # pretend network wait
    return f"answer to {q}"

async def main():
    t = time.time()
    res = await asyncio.gather(*(fake_llm(q) for q in "abc"))
    print(res, round(time.time() - t))

asyncio.run(main())
```
Output: `['answer to a', 'answer to b', 'answer to c'] 1`. Three one-second waits finish in about one second, not three.

## Watch Out
- A sync call (`time.sleep`, a blocking SDK) inside async code blocks the whole event loop.
- Unbounded `gather` over thousands of requests will hit provider rate limits; cap concurrency, for example with a semaphore.
- Async doesn't make the model faster; it improves throughput.

## Remember
Async lets one process juggle many waiting calls, as long as you never block the event loop.

## Script Overview
- **Hook:** "One LLM call takes seconds. What does your server do meanwhile?"
  - Show: Face-to-camera, then a stopwatch graphic.
- **Point 1:** "await pauses a coroutine so the event loop can serve others."
  - Show: Code: the async def and await sleep lines.
- **Point 2:** "asyncio.gather runs independent calls at the same time."
  - Show: The timeline diagram, three bars overlapping.
- **Point 3:** "It helps with waiting, not CPU work, and you must cap concurrency."
  - Show: Text overlay: I/O yes, CPU no, use a semaphore.
- **Example:** "Three one-second calls finish in about one second."
  - Show: Terminal running the Example code and showing the output.
- **Takeaway:** "Async juggles many waiting calls; never block the event loop."
  - Show: Face-to-camera, Remember line as a text overlay.
