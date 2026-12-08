# Git Says "Detached HEAD"?!

- **Series:** Oh Sh*t Git → Mistake Recovery (#7)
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

## Key Takeaways
- Detached HEAD just means HEAD points at a commit, not a branch.
- Looking around is safe. Making commits here without a branch is the danger.
- Keep your work with `git switch -c my-branch`, or go back with `git switch -`.

## Remember
Detached HEAD means no branch. Make one with `git switch -c`.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Wizard Zines: detached HEAD state comic (dotted line off HEAD)](https://wizardzines.com/comics/detached-head-state) · credit: Julia Evans / Wizard Zines
- [CircleCI: Git detached HEAD (normal vs detached diagrams)](https://circleci.com/blog/git-detached-head-state/) · credit: CircleCI
- [GoLinuxCloud: detached HEAD explained (before/after diagram)](https://www.golinuxcloud.com/git-detached-head-examples/) · credit: GoLinuxCloud
