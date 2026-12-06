# Git Says "Detached HEAD"?!

- **Series:** Oh Sh*t Git → Mistake Recovery (#8)
- **Why it matters:** The scary warning is harmless if you know it, but commits made in this state can be lost.

## Overview
You checked out an old commit, tag, or `origin/main`, and Git warns "You are in 'detached HEAD' state." It just means `HEAD` isn't on a branch.

## Diagram
```text
Normal:    HEAD --> main --> C
Detached:  HEAD --> B            main --> C

           A---B---C  <-- main
                \
                 D    <-- HEAD (no branch: lost if you switch away)
```
*Detached HEAD points at a commit, not a branch.*

## How It Works
- Normally `HEAD` points to a branch, and the branch points to a commit.
- Checking out a commit directly makes `HEAD` point at the commit itself.
- Commits made here aren't on any branch. After you switch away they become unreachable and eventually get garbage collected (the reflog keeps them for a while).

## Example
```bash
git switch -c my-branch   # keep your work: new branch here
git switch main           # just looking? go back, nothing lost
git switch -              # return to where you were
```
- `git switch -c` (older: `git checkout -b`) attaches a new branch at the current commit.
- Already committed and switched away? `git reflog`, find the hash, `git switch -c rescue <hash>`.

## Watch Out
- Browsing without committing is safe. `git switch --detach <commit>` does it on purpose.
- Prevention: check out branches, not commits, for real work.

## Remember
Detached HEAD means no branch. Make one with `git switch -c`.

## Script Overview
- **Hook:** "Git says you're in detached HEAD. Did you just break something?"
  - Show: Terminal showing the detached HEAD warning after checking out a commit.
- **Point 1:** "Normally HEAD points to a branch. Here it points straight at a commit."
  - Show: Diagram: Normal versus Detached lines.
- **Point 2:** "Commits made here belong to no branch, so switching away orphans them."
  - Show: Diagram: commit D hanging off B with HEAD only.
- **Example:** "Switch dash c makes a branch right here and keeps your work."
  - Show: Terminal: git switch -c my-branch, then git log showing the branch label.
- **Takeaway:** "Detached HEAD means no branch. Make one with git switch dash c."
  - Show: Text overlay of the Remember line.
