# The Container Kept Restarting

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#83)
- **Why it matters:** Restart loops are a common first Docker/Kubernetes failure, and the cause is usually findable in minutes if you know where to look.

## Overview
A container that keeps restarting is a crashing process, not a broken image. The cause is usually findable in minutes if you read the logs and exit code first.

## How It Works
- Misconception: the container is broken, so rebuild the image.
- A container lives as long as its main process; when it exits, a restart policy or Kubernetes starts it again (`CrashLoopBackOff`).
- Common causes: crash on startup (missing env var, unreachable DB, unhandled exception), exit code 137 (killed, often `OOMKilled`), a failing liveness probe, a wrong `CMD`/entrypoint, or a script with nothing left to run.
- Diagnose with `docker logs`, `docker inspect`, and in Kubernetes `kubectl logs --previous` and `kubectl describe pod`.

## Example
```bash
docker ps -a                       # see exit status
docker logs my-app                 # why did it die?
docker inspect my-app --format '{{.State.ExitCode}} {{.State.OOMKilled}}'
```
Shows stopped containers with exit codes, the crash output, and whether the kernel OOM killer stopped it.

## Watch Out
- Hours get lost rebuilding images when the real issue was a missing env var or too low a memory limit.
- Exit code 1 usually means an app error; 137 usually means killed.

## Remember
A restarting container is a crashing process, so read the logs and exit code first.

## Script Overview
- **Hook:** "The container keeps restarting; don't rebuild the image yet."
  - Show: Face-to-camera with a terminal showing `CrashLoopBackOff`.
- **Point 1:** "A container lives only as long as its main process."
  - Show: Text overlay: "process exits = container exits".
- **Point 2:** "Check the exit code: 1 is an app error, 137 usually means killed."
  - Show: Terminal running `docker inspect` showing the exit code and OOMKilled.
- **Point 3:** "Then read `docker logs` or `kubectl logs --previous` for the crash."
  - Show: Terminal showing the crash message in the logs.
- **Example:** "`docker ps -a`, `docker logs` and `docker inspect` find the cause."
  - Show: The code block in Example run in a terminal, one command at a time.
- **Takeaway:** "A restart loop means a crashing process; read the logs first."
  - Show: Face-to-camera with the Remember line as a text overlay.
