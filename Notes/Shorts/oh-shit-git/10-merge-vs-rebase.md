# Merge vs Rebase Finally Makes Sense

- **Series:** Oh Sh*t Git → Mistake Recovery (#10)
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
- Rebasing your own pushed PR branch needs `git push --force-with-lease`.

## Watch Out
- Golden rule: never rebase commits others have based work on, since it rewrites public history.
- "Rebase for personal, merge for team" is a rule of thumb. Teams differ and many pick squash-merge, so follow your team's convention.
- Prevention: agree on one policy and configure allowed merge methods on GitHub.

## Key Takeaways
- Merge keeps history as it happened. Rebase rewrites it into a straight line.
- Rebase your own local work. Merge shared work.
- Never rebase commits others have built on. Follow your team's convention.

## Remember
Rebase to tidy your own work, merge to combine shared work, never rebase public history.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Atlassian: merging vs rebasing (conceptual diagrams)](https://www.atlassian.com/git/tutorials/merging-vs-rebasing) · credit: Atlassian
