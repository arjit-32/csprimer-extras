# I Need to Undo a Public Commit!

- **Series:** Oh Sh*t Git → Mistake Recovery (#4)
- **Why it matters:** Resetting pushed commits breaks teammates' repos. Revert is the safe way to undo shared history.

## Overview
You pushed a bad commit and others have probably pulled it. `git revert` undoes it with a new commit instead of rewriting history.

## Diagram
```text
git revert C   (history only moves forward)

  A---B---C---R   <-- main
              ^
              R = new commit that undoes C
```
*Revert adds a commit instead of rewriting history.*

## How It Works
- Once pushed, commits are shared history. If you reset and force push, teammates still have the old commits and their next push can bring them back.
- `git revert` creates a new commit that applies the inverse of an earlier one.
- History only moves forward, so nobody's clone breaks.

## Example
```bash
git revert <commit-hash>   # new commit undoing that one
git push
```
- Get the hash from `git log --oneline`.
- Several commits: `git revert A..B` (excludes A) or `git revert HEAD~3..HEAD`.
- `--no-commit` (`-n`) stages the reversal so several reverts become one commit.
- Reverting a merge commit needs `-m 1` to pick which parent to keep.

## Watch Out
- Revert undoes the effect, not the record. If the commit contained a secret, see short 11.
- Prevention: use PRs, CI, and branch protection so bad code is caught before `main`.

## Key Takeaways
- Pushed means shared. Never rewrite shared history with reset plus force push.
- `git revert <hash>` adds a new commit that undoes the old one, so nobody's clone breaks.
- Revert hides a secret's effect, not its record. Leaked a secret? See short 11.

## Remember
Shared history: revert. Local history: reset.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Atlassian: git revert (resetting vs reverting diagram)](https://www.atlassian.com/git/tutorials/undoing-changes/git-revert) · credit: Atlassian
- [DataCamp: git reset vs revert (before/after diagrams)](https://www.datacamp.com/tutorial/git-reset-revert-tutorial) · credit: DataCamp
