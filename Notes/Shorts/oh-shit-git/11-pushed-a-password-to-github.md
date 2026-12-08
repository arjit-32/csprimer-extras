# I Pushed a Password to GitHub!

- **Series:** Oh Sh*t Git → Mistake Recovery (#11)
- **Why it matters:** Bots scan public repos within minutes. Deleting the file doesn't remove the secret from history.

## Overview
You committed `.env` or AWS keys and pushed to GitHub. Treat the secret as compromised: rotating it is the real fix, and scrubbing history is only cleanup.

## How It Works
- Every commit is a permanent snapshot. A later commit that deletes the secret leaves it in earlier commits anyone can read.
- Forks, clones, caches, and pull request refs may keep copies too.
- Automated scanners harvest leaked keys very quickly.

## Example
1. **Revoke and rotate the credential first.** Check provider logs for misuse.
2. Then optionally scrub history:
```bash
pip install git-filter-repo
git filter-repo --invert-paths --path .env     # remove file from all history
# or replace text: git filter-repo --replace-text expressions.txt
git push --force --all
```
- `git filter-repo` is recommended (the older `git filter-branch` is discouraged). BFG Repo-Cleaner is an alternative.
- `filter-repo` removes the `origin` remote as a safety measure; re-add it before pushing.

## Watch Out
- All collaborators must re-clone, otherwise they can push the old history back.
- Forks, clones, and cached views can still hold the secret. On GitHub, contact Support to purge cached views and PR refs. Treat it as burned regardless.
- Prevention: `.gitignore` before the first commit, secrets from env vars or a secret manager, GitHub secret scanning and push protection, and a pre-commit scanner like gitleaks.

## Key Takeaways
- Deleting the file doesn't remove the secret. It lives in history.
- Rotate and revoke the credential first. Scrubbing history is cleanup, not the fix.
- Prevent it: `.gitignore` early, env vars, secret scanning, a pre-commit scanner.

## Remember
Rotate the key first, and scrubbing history comes second.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [GitHub Docs: removing sensitive data from a repository (official steps, no diagram)](https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/removing-sensitive-data-from-a-repository) · credit: GitHub
