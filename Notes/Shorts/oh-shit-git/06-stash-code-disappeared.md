# My Code Disappeared! (Stash)

- **Series:** Oh Sh*t Git → Mistake Recovery (#6)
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

## Key Takeaways
- Stash isn't deletion. Your changes sit on a stack, tied to no branch.
- `git stash list` to look, `git stash pop` to bring the latest back.
- Add `-u` to include untracked files, and name stashes with `-m`.

## Remember
`git stash list`, then `git stash pop`.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Kodeco, Advanced Git: chapter on stashes](https://www.kodeco.com/books/advanced-git/v1.0/chapters/3-stashes) · credit: Kodeco
- [CodeProject: Inside Git Stash (how a stash is stored as commits)](https://www.codeproject.com/Articles/5378745/Inside-Git-Stash) · credit: CodeProject
