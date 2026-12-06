# My Code Disappeared! (Stash)

- **Series:** Oh Sh*t Git → Mistake Recovery (#7)
- **Why it matters:** `git stash` is useful but easy to forget, and a stash is not part of any branch.

## Overview
You ran `git stash`, your changes vanished from the working directory, and you don't know how to get them back. They are safe on the stash stack.

## Diagram
```text
 working dir        git stash          stash stack
 +----------+     ------------->     +-----------+
 | changes  |                        | stash@{0} |
 +----------+     <-------------     | stash@{1} |
                  git stash pop      +-----------+
                  (or apply)
```
*Stash parks changes on a stack and pop brings them back.*

## How It Works
- `git stash` saves tracked changes (staged and unstaged) as special commits on a separate stack (`refs/stash`), then resets the working tree to HEAD.
- Untracked files are skipped unless you pass `-u`; ignored files need `-a`.
- Stashes aren't tied to a branch and stay until you drop them.

## Example
```bash
git stash list              # see all stashes
git stash show -p stash@{1} # preview a stash's diff
git stash pop               # apply latest stash and remove it
git stash apply stash@{1}   # apply a specific one, keep it
```
- `pop` = apply + drop. If it conflicts, Git keeps the stash.
- `apply` leaves the stash in the list, which is safer.
- Name stashes: `git stash push -m "login WIP"`.
- Dropped one by accident? The commit may still exist: `git fsck --unreachable | grep commit`, then `git stash apply <hash>`.

## Watch Out
- Forgotten stashes pile up. Run `git stash list` before ending the day.
- Prefer a WIP branch for anything long-lived.

## Remember
`git stash list`, then `git stash pop`.

## Script Overview
- **Hook:** "You ran git stash and your code vanished. Is it gone for good?"
  - Show: Face-to-camera, then an empty git diff after stashing.
- **Point 1:** "Stash saves your changes on a separate stack and resets the tree."
  - Show: Diagram: working dir to stash stack and back.
- **Point 2:** "Untracked files are skipped unless you pass dash u."
  - Show: Terminal: git stash with a new file still sitting there.
- **Point 3:** "Stashes stay until you drop them, tied to no branch."
  - Show: Terminal: git stash list with several entries.
- **Example:** "Stash list to look, stash pop to bring the latest back."
  - Show: Code block from Example: list, show -p, pop, apply.
- **Takeaway:** "Git stash list, then git stash pop."
  - Show: Text overlay of the two commands.
