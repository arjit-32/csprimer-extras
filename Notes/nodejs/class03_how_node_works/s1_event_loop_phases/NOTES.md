# Event Loop Phases (Node-specific)

Microtasks vs macrotasks, the call stack and starvation are covered in `../../../javascript/class05_async_and_event_loop/s1_event_loop_task_queues`. This note adds only the Node parts.

## 1. libuv Phases (one loop turn)
| # | Phase | Runs |
|---|---|---|
| 1 | Timers | expired `setTimeout` / `setInterval` |
| 2 | Pending callbacks | some deferred system callbacks |
| 3 | Idle / prepare | internal only |
| 4 | **Poll** | I/O callbacks; waits for new I/O if idle |
| 5 | **Check** | `setImmediate` callbacks |
| 6 | Close | `socket.on("close")` style cleanup |

## 2. Between Callbacks
- After each callback: drain `process.nextTick` queue first, then promise microtasks.
- `nextTick` is its own queue, not a promise microtask. Recursive `nextTick` starves I/O.

## 3. setTimeout(0) vs setImmediate
- At top level: order **not guaranteed** (depends on process start timing).
- Inside an I/O callback: `setImmediate` **always** runs first (Poll -> Check -> Timers).

## 4. Rule of Thumb
- Sync code, then `nextTick`, then promises, then the loop phases.
- Never block the loop with long sync work: every request waits.

Demo: `node EventLoopPhasesDemo.js`
