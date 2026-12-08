# I Force Pushed and Lost Everything!

- **Series:** Oh Sh*t Git → Mistake Recovery (#12)
- **Why it matters:** A bad force push can delete teammates' commits from the remote, but the commits usually still exist somewhere.

## Overview
You ran `git push --force` and overwrote the remote branch, so commits are missing on GitHub. They are usually unreachable, not erased.

## Diagram
```text
Before:       A---B---C---D        origin/main
You push:     A---B---X           origin/main (force)
                   \
                    C---D         unreachable on the server,
                                  still in reflogs and clones
```
*A force push moves the pointer; it does not erase commits.*

## How It Works
- A branch is a pointer. Force push moves the remote's pointer to your commit, even if that drops commits it didn't know about.
- The reflog is local to each clone. Your `origin/<branch>` ref has its own reflog, and teammates' clones still have the commits.
- Unreachable objects are not deleted immediately.

## Example
```bash
git reflog show origin/main        # old remote positions in your clone
git reflog                         # your local branch history
git branch rescue <old-hash>       # name the lost commit
git push --force-with-lease origin rescue:main   # restore remote
```
- Find the last good hash (before the force push) in the reflog output.
- Ask teammates: anyone who pulled before has the commits and can push from their copy.
- If you overwrote with `reset` or `rebase`, `git reset --hard <hash>` locally restores your own commits.

## Watch Out
- If nobody has them, GitHub Support can sometimes restore from the server, but don't count on it.
- `git gc` eventually prunes unreachable commits (reflog entries expire after 30+ days). Move fast.
- Prevention: use `--force-with-lease` (#13), protect `main` against force pushes, and never force push shared branches.

## Remember
Nothing is deleted at once: find the hash with reflog, point the branch back.

## Script Overview
- **Hook:** "You force pushed and your teammates' commits are gone from GitHub. Really?"
  - Show: Face-to-camera, then GitHub's branch page missing commits.
- **Point 1:** "A branch is a pointer, and force push just moved the remote's pointer."
  - Show: Diagram: C and D left dangling.
- **Point 2:** "The old commits still exist in your reflog and teammates' clones."
  - Show: Terminal: git reflog show origin/main with the old hash highlighted.
- **Example:** "Find the hash, branch it, and push it back with force-with-lease."
  - Show: Code block from Example run in the terminal.
- **Takeaway:** "Nothing is deleted at once: find the hash with reflog, point the branch back."
  - Show: Text overlay: move fast, gc prunes later.
