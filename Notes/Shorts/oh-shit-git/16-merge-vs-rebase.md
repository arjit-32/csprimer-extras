# Merge vs Rebase Finally Makes Sense

- **Series:** Oh Sh*t Git → Mistake Recovery (#16)
- **Why it matters:** You must pick between merge, squash, and rebase on every PR, and rebase on shared branches causes real damage.

## Overview
You don't know which GitHub merge button to click, or whether to `git merge` or `git rebase` to update your branch. Both integrate changes; they differ in the history they leave.

## Diagram
```text
Start:    A---B---E  <-- main
               \
                C---D  <-- feature

Merge:    A---B---E-------M   (two parents, history kept)
               \         /
                C-------D

Rebase:   A---B---E---C'---D'  (linear, new hashes)
```
*Merge keeps the fork; rebase replays commits on top.*

## How It Works
- **Merge** adds a merge commit with two parents. History is preserved exactly but becomes non-linear.
- **Rebase** replays your commits on top of the target as new commits (new hashes). History is linear but rewritten.
- GitHub's buttons: "Create a merge commit" (merge), "Squash and merge" (one new commit), "Rebase and merge" (replays commits, linear).

## Example
```bash
# update my feature branch with latest main, linear history
git switch feature
git rebase main
# or, keep history as-is
git merge main
```
- Rebase your own unshared branch to tidy it. Merge when integrating shared work, or when others use the pushed branch.
- Rebasing your own pushed PR branch needs `--force-with-lease` (#13).

## Watch Out
- Golden rule: never rebase commits others have based work on, since it rewrites public history.
- "Rebase for personal, merge for team" is a rule of thumb. Teams differ and many pick squash-merge, so follow your team's convention.
- Prevention: agree on one policy and configure allowed merge methods on GitHub.

## Remember
Rebase to tidy your own work, merge to combine shared work, never rebase public history.

## Script Overview
- **Hook:** "Merge or rebase: both combine branches, so what actually differs?"
  - Show: Face-to-camera with two git log --graph outputs side by side.
- **Point 1:** "Merge adds a commit with two parents and keeps history exactly as it happened."
  - Show: Diagram: the Merge row.
- **Point 2:** "Rebase replays your commits on top, giving linear history with new hashes."
  - Show: Diagram: the Rebase row.
- **Point 3:** "Never rebase commits other people already built on."
  - Show: Text overlay: golden rule.
- **Example:** "Git rebase main for a tidy branch, or git merge main to keep history."
  - Show: Code block from Example.
- **Takeaway:** "Rebase to tidy your own work, merge to combine shared work."
  - Show: Text overlay of the Remember line.
