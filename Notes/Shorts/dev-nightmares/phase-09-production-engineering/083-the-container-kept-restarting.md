# The Container Kept Restarting

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#83)
- **Why it matters:** Restart loops are a common first Docker/Kubernetes failure, and the cause is usually findable in minutes if you know where to look.

## Overview
A container that keeps restarting is a crashing process, not a broken image. The cause is usually findable in minutes if you read the logs and exit code first.

## How It Works
- A container lives as long as its main process; when it exits, a restart policy or Kubernetes starts it again (`CrashLoopBackOff`).
- Common causes: crash on startup (missing env var, unreachable DB, unhandled exception), exit code 137 (killed, often out of memory), a failing liveness probe, a wrong `CMD`, or a process with nothing left to run.
- Diagnose with `docker logs` and `docker inspect`; in Kubernetes, `kubectl logs --previous` and `kubectl describe pod`.

## Example
```bash
docker ps -a        # see exit status
docker logs my-app  # why did it die?
docker inspect my-app --format '{{.State.ExitCode}} {{.State.OOMKilled}}'
```
- Shows the exit code, the crash output, and whether the OOM killer stopped it.

## Watch Out
- Hours get lost rebuilding images when the real issue was a missing env var or too low a memory limit.
- Exit code 1 usually means an app error; 137 usually means killed.

## Key Takeaways
- A restarting container is a crashing process.
- Read the logs and exit code before rebuilding anything.
- 137 usually means killed, often for memory.

## Remember
A restarting container is a crashing process, so read the logs and exit code first.
