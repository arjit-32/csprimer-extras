# The `.env` File Went Public

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#73)
- **Why it matters:** Committed secrets are found by bots quickly and deleting the commit does not fix it.

## Overview
A committed `.env` file leaks secrets, and deleting it in a later commit doesn't help. Bots scan public repos for credentials, so exposure can be exploited fast.

## How It Works
- Misconception: I deleted the file and pushed again, so the secret is gone.
- Reality: Git keeps history; the secret stays in earlier commits, forks and clones.
- First response: rotate (revoke and replace) the secret. Cleaning history with `git filter-repo` or BFG is secondary.
- Prevention: `.gitignore` `.env` before the first commit, commit only a fake-valued `.env.example`, use secret scanning or pre-commit hooks.
- In production use a secrets manager (cloud secret managers, Vault) or platform-injected environment variables.

## Example
```bash
# .gitignore
.env

# if already committed, untrack it (history still has it!)
git rm --cached .env
```
`.gitignore` blocks new accidental commits; `git rm --cached` untracks the file but keeps your local copy. Old commits still contain the secret, so rotate it.

## Watch Out
- Leaked cloud keys lead to compromised accounts, data theft and large unexpected bills.
- Never log secrets or bake them into Docker images.
- Cleaning history without rotating leaves you exposed.

## Remember
A leaked secret is a compromised secret, so rotate it.

## Script Overview
- **Hook:** "You pushed your `.env` file, then deleted it right after. Too late."
  - Show: Face-to-camera next to a GitHub commit showing the deleted `.env`.
- **Point 1:** "Git remembers every commit, so the secret is still in history."
  - Show: Terminal running `git log -p -- .env` revealing the old value.
- **Point 2:** "Bots scan public repos for keys within minutes."
  - Show: Text overlay: "Public repo = scanned".
- **Point 3:** "Rotate the secret first, then clean up the history."
  - Show: Text overlay with two numbered steps: 1. Rotate, 2. Clean.
- **Example:** "`.gitignore` blocks new commits and `git rm --cached` untracks the file."
  - Show: The code block in Example in a terminal.
- **Takeaway:** "If a secret was exposed, it's compromised; rotate it."
  - Show: Face-to-camera with the Remember line as a text overlay.
