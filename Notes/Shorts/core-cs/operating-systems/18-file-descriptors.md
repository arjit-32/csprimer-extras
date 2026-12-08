# File Descriptors: Why Your Server Has a File Limit

- **Series:** Core CS → Operating Systems (#18)
- **Why it matters:** Understand why files, sockets and pipes are limited resources, and how running out causes `EMFILE` and `too many open files` errors in servers.

## Overview
A file descriptor (FD) is a small integer a process uses to refer to an open file, socket, pipe or other I/O resource. Unix treats these uniformly ("everything is a file"), so the same `read` and `write` calls work on all of them. The kernel limits FDs to stop one process exhausting resources.

## How It Works
- `open()`, `socket()` or `accept()` returns an integer like 3, 4, 5; 0, 1, 2 are stdin, stdout, stderr.
- The kernel keeps a per-process table mapping each integer to an open resource.
- Every operation (`read`, `write`, `close`) takes the FD as its handle.
- Each process has a limit (`ulimit -n`, often 1024 by default, though many systems and services set higher) plus a system-wide limit; exceeding it fails with `EMFILE`.

## Example
```sh
ulimit -n                      # per-process limit
ls /proc/<pid>/fd | wc -l      # FDs in use
ulimit -n 65535                # raise (or LimitNOFILE in systemd)
```
Each incoming connection uses one FD, so 10,000 concurrent connections need roughly 10,000+. Outgoing HTTP calls, DB connections, files and log streams count too.

## Watch Out
- A path is a name on disk; an FD is a per-process handle. Sockets have no path but still use FDs.
- Forgetting to close or destroy streams (e.g. `fs.createReadStream`) leaks FDs.
- Leaks or high concurrency lead to `EMFILE: too many open files` or `accept` failures.

## Remember
Everything your server touches, files and connections alike, costs one numbered slot, and the slots are limited.

## Script Overview
- **Hook:** "Why does your server die with too many open files?"
  - Show: Face-to-camera, then a terminal showing EMFILE.
- **Point 1:** "A file descriptor is a small integer handle to a file, socket or pipe."
  - Show: Text overlay: 0 stdin, 1 stdout, 2 stderr, 3 ...
- **Point 2:** "Each process has a limited FD table, and every connection uses a slot."
  - Show: Terminal running ulimit -n.
- **Point 3:** "Unclosed streams leak FDs until you hit EMFILE."
  - Show: Text overlay: leak over time until EMFILE.
- **Example:** "Check ulimit -n and /proc/pid/fd, then raise the limit."
  - Show: Terminal running the three commands from the Example section.
- **Takeaway:** "Everything your server touches, files and connections alike, costs one numbered slot, and the slots are limited."
  - Show: Face-to-camera with the Remember line as text overlay.
