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
- The CPU switches to kernel mode and jumps to the kernel's handler, which checks arguments and permissions, does the work, and returns.

## Example
```sh
strace -f -e trace=network node server.js
# socket, bind, listen   <- app.listen(3000)
# accept, read, write    <- each connection
```
- On Linux, Node waits for readiness with `epoll_wait` instead of blocking per connection.

## Watch Out
- A syscall is not a plain library call: `Math.max` is pure user-space code, while a syscall crosses the boundary and costs more.
- Many library functions, like `printf`, eventually make a syscall (`write`), so blocking and performance problems show up here.

## Key Takeaways
- Syscalls are the only way an app asks the kernel for services.
- Libraries wrap them: your code rarely calls them directly.
- `strace` shows exactly which ones your program makes.

## Remember
A syscall is how your app asks the kernel to do what it isn't allowed to do itself.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [User-space, Kernel-space, and System Calls (Linux diagrams)](https://vuquangtrong.github.io/blog/linux/system-call) · credit: Quang Trong Vu
- [Wikipedia: System call](https://www.wikipedia.org/wiki/Syscall) · credit: Wikipedia contributors
