# I Pushed a Password to GitHub!

- **Series:** Oh Sh*t Git → Mistake Recovery (#18)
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

## Remember
Rotate the key first, and scrubbing history comes second.

## Script Overview
- **Hook:** "You pushed your password to GitHub. Is deleting the commit enough?"
  - Show: Face-to-camera, then GitHub showing a file with a leaked key.
- **Point 1:** "Every commit is a permanent snapshot, and clones and forks may hold copies."
  - Show: Text overlay: clones, forks, caches.
- **Point 2:** "Bots scrape leaked keys in minutes, so assume it's compromised."
  - Show: Text overlay: assume it's burned.
- **Point 3:** "Rotate the key first. Scrubbing history is cleanup, not the fix."
  - Show: Text overlay: 1. Revoke 2. Rotate 3. Scrub.
- **Example:** "Git filter-repo removes the file from all history, then force push."
  - Show: Code block from Example.
- **Takeaway:** "Rotate the key first, and scrubbing history comes second."
  - Show: Text overlay of the Remember line.
