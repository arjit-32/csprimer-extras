# The `.env` File Went Public

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#73)
- **Why it matters:** Committed secrets are found by bots quickly and deleting the commit does not fix it.

## Overview
A committed `.env` file leaks secrets, and deleting it in a later commit doesn't help. Bots scan public repos for credentials, so exposure can be exploited fast.

## How It Works
- Git keeps history; the secret stays in earlier commits, forks and clones.
- First response: rotate (revoke and replace) the secret. Cleaning history with `git filter-repo` or BFG is secondary.
- Prevention: ignore `.env` before the first commit, commit only a fake-valued `.env.example`, use secret scanning or pre-commit hooks.
- In production use a secrets manager or platform-injected environment variables.

## Example
```bash
echo ".env" >> .gitignore
git rm --cached .env   # untrack, keep local copy
```
- This only stops future commits. Old commits still contain the secret, so rotate it.

## Watch Out
- Leaked cloud keys lead to account compromise, data theft and large bills.
- Never log secrets or bake them into Docker images.

## Key Takeaways
- Deleting a committed secret does not remove it from history.
- Rotate first, clean history second.
- Ignore `.env` from day one and use a secrets manager.

## Remember
A leaked secret is a compromised secret, so rotate it.
