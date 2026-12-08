# I Need to Undo a Public Commit!

- **Series:** Oh Sh*t Git → Mistake Recovery (#5)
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
- A merge commit needs `-m 1` (see #17).

## Watch Out
- Revert undoes the effect, not the record. If the commit contained a secret, see #18.
- Prevention: use PRs, CI, and branch protection so bad code is caught before `main`.

## Remember
Shared history: revert. Local history: reset.

## Script Overview
- **Hook:** "You pushed a bad commit and teammates pulled it. Why can't you just reset?"
  - Show: Face-to-camera, then a git log on two machines that disagree.
- **Point 1:** "Reset plus force push rewrites shared history and breaks their clones."
  - Show: Text overlay: reset = rewrite, teammates diverge.
- **Point 2:** "Revert adds a new commit that does the exact opposite."
  - Show: Diagram: A, B, C followed by R undoing C.
- **Example:** "Git revert with the hash, then a plain git push."
  - Show: Terminal: git log --oneline, git revert, git push from Example.
- **Takeaway:** "Shared history: revert. Local history: reset."
  - Show: Text overlay of the Remember line.
