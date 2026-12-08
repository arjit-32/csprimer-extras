# I Made a Typo / Forgot a File!

- **Series:** Oh Sh*t Git → Mistake Recovery (#2)
- **Why it matters:** Fixing the last commit locally is a daily task, and `--amend` is the cleanest way.

## Overview
You just committed, then noticed a missing file or a typo in the message. `git commit --amend` replaces the last commit with a corrected one.

## Diagram
```text
before:   A---B---C   <-- main    (C forgot a file)
after:    A---B---C'  <-- main    (new hash, file included)
               \
                C                 (orphaned, only in reflog)
```
*Amend swaps the last commit for a new one.*

## How It Works
- A commit is a snapshot of the staging area, not the working directory, so unstaged or untracked files are left out.
- Commits are immutable. `--amend` creates a new commit with the same parent and swaps the branch pointer.
- The old commit lingers in the reflog, but the hash changes.

## Example
```bash
git add forgotten-file.js
git commit --amend                       # also opens editor for the message
git commit --amend --no-edit             # keep the message
git commit --amend -m "Correct message"  # message only
```
- `--amend` folds currently staged changes into the last commit.
- `-m` with nothing staged just rewrites the message.

## Watch Out
- Don't amend a commit you've already pushed: you'd rewrite shared history. If you must, use `git push --force-with-lease` (safer than `--force`), only on your own branch.
- Prevention: run `git status` and `git diff --staged` before committing.

## Key Takeaways
- `--amend` doesn't edit a commit. It replaces it with a new one (new hash).
- Forgot a file? `git add` it, then `git commit --amend --no-edit`.
- Only amend commits you haven't pushed.

## Remember
`git add`, then `git commit --amend`: it replaces the last commit, so only do it before pushing.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Atlassian: rewriting history, `git commit --amend` (amended commit shown as a new commit)](https://www.atlassian.com/git/tutorials/rewriting-history/git-commit--amend) · credit: Atlassian
- [DataCamp: git amend guide (diagram of how amend changes the commit)](https://www.datacamp.com/tutorial/git-amend) · credit: DataCamp
