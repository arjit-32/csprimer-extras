# File Descriptors: Why Your Server Has a File Limit

- **Series:** Core CS → Operating Systems (#18)
- **Why it matters:** Understand why files, sockets and pipes are limited resources, and how running out causes `EMFILE` and `too many open files` errors in servers.

## Overview
A file descriptor (FD) is a small integer a process uses to refer to an open file, socket, pipe or other I/O resource. Unix treats these uniformly ("everything is a file"), so the same `read` and `write` calls work on all of them. The kernel limits FDs so one process can't exhaust the system.

## Diagram
```text
   per-process FD table        kernel
   0 -> stdin
   1 -> stdout
   2 -> stderr
   3 -> open file ----------> file on disk
   4 -> socket ------------> network connection
```
*An FD is an index into a per-process table of open resources.*

## How It Works
- `open()`, `socket()` or `accept()` returns an integer like 3, 4, 5; 0, 1, 2 are stdin, stdout, stderr.
- The kernel keeps a per-process table mapping each integer to an open resource.
- `read`, `write` and `close` all take the FD as their handle.
- Each process has a limit (`ulimit -n`, often 1024 by default, though many services set higher) plus a system-wide limit; exceeding it fails with `EMFILE`.

## Example
```sh
ulimit -n                      # per-process limit
ls /proc/<pid>/fd | wc -l      # FDs in use
ulimit -n 65535                # raise (or LimitNOFILE in systemd)
```
- Each incoming connection uses one FD, so 10,000 concurrent connections need roughly 10,000+. DB connections, files and log streams count too.

## Watch Out
- Forgetting to close or destroy streams (e.g. `fs.createReadStream`) leaks FDs.
- A path is a name on disk; an FD is a per-process handle. Sockets have no path but still use FDs.

## Key Takeaways
- Files, sockets and pipes are all numbered FDs.
- Each process has a finite FD limit.
- Leaks or high concurrency end in `EMFILE: too many open files`.

## Remember
Everything your server touches, files and connections alike, costs one numbered slot, and the slots are limited.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [CUHK: file descriptor, file table and inode table figure](https://www.cse.cuhk.edu.hk/~ericlo/teaching/os/lab/11-FS/fd.html) · credit: Eric Lo, CUHK
- [man7.org: Linux file I/O slides (FDs, open file descriptions, inodes)](https://www.man7.org/training/download/lusp_fileio_slides-mkerrisk-man7.org.pdf) · credit: Michael Kerrisk, man7.org
