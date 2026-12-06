# System Calls: How Your App Talks to the Operating System

- **Series:** Core CS → Operating Systems (#4)
- **Why it matters:** Understand how applications access OS services.

## Overview
A system call (syscall) is the controlled doorway from user mode into the kernel. Apps can't touch files, sockets or processes directly, so they request these services through a fixed, validated interface.

## Diagram
```text
   readFile()  -->  libuv  -->  libc read()
                                    |
                      put syscall number in registers
                      execute `syscall` instruction
                                    v
   ================= user / kernel boundary =================
                                    |
                      kernel handler: check args, permissions
                      do the work (disk, socket, ...)
                                    v
                      return result --> back to user mode
```
*From a library call to the kernel and back.*

## How It Works
- Your code calls a library function (`read()` in libc, or `fs.readFile` in Node, which goes through libuv and then libc).
- The library puts a syscall number and arguments in registers and executes a special instruction (`syscall` on x86-64).
- The CPU switches to kernel mode and jumps to the kernel's syscall handler.
- The kernel checks arguments and permissions, does the work, returns a result, and execution drops back to user mode.

## Example
- `app.listen(3000)` triggers `socket`, `bind` and `listen` syscalls.
- Each connection: `accept`; reading the request: `read` or `recv`; responding: `write` or `send`.
- On Linux, Node waits for readiness with `epoll_wait` instead of blocking per connection.
- Watch them with `strace -f -e trace=network node server.js`.

## Watch Out
- Not a plain library call: `Math.max` is user-space code; a syscall crosses the boundary, which costs more (mode switch, argument checks).
- Some library functions, like `printf`, eventually make a syscall (`write`).
- Syscalls are where blocking and performance problems show up.

## Remember
A syscall is how your app asks the kernel to do what it isn't allowed to do itself.

## Script Overview
- **Hook:** "Your app can't open a file or socket by itself, so how does it?"
  - Show: Face-to-camera, then a terminal with strace output.
- **Point 1:** "A system call is the controlled doorway into the kernel."
  - Show: The Diagram: highlight the boundary line.
- **Point 2:** "The library loads a syscall number into registers, then traps; the kernel validates and runs it."
  - Show: Diagram: walk top to bottom.
- **Point 3:** "Plain library calls stay in user space, so syscalls cost more."
  - Show: Text overlay: user-space call vs kernel crossing.
- **Example:** "strace shows socket, bind, listen, accept and epoll_wait for an Express server."
  - Show: Terminal running strace -f -e trace=network node server.js.
- **Takeaway:** "A syscall is how your app asks the kernel to do what it isn't allowed to do itself."
  - Show: Text overlay of the Remember line.
