# I Made a Typo / Forgot a File!

- **Series:** Oh Sh*t Git → Mistake Recovery (#3)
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
- Don't amend a commit you've already pushed: you'd rewrite shared history. If you must, use `git push --force-with-lease` (see #13), only on your own branch.
- Prevention: run `git status` and `git diff --staged` before committing.

## Remember
`git add`, then `git commit --amend`: it replaces the last commit, so only do it before pushing.

## Script Overview
- **Hook:** "Committed, then spotted a typo? You don't need a second commit."
  - Show: Face-to-camera, then a git log with a 'fix typo' commit following the original.
- **Point 1:** "A commit is a snapshot of the staging area, so unstaged files get left out."
  - Show: Terminal: git status showing the forgotten file untracked.
- **Point 2:** "Amend builds a new commit with the same parent and swaps the pointer."
  - Show: Diagram: C replaced by C prime, old C orphaned.
- **Example:** "Add the file, then commit amend, and the old commit is replaced."
  - Show: Code block from Example: git add, git commit --amend --no-edit, then git log.
- **Takeaway:** "Git add, then commit amend, but only before you push."
  - Show: Text overlay: amend = replace, not edit.
