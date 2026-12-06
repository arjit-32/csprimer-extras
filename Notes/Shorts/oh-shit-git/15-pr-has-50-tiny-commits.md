# My PR Has 50 Tiny Commits...

- **Series:** Oh Sh*t Git → Mistake Recovery (#15)
- **Why it matters:** Clean history makes reviews, reverts, and bisecting easier. Interactive rebase tidies it up.

## Overview
Your PR is full of "wip", "typo", "fix again" commits. Committing often is good while working, but the history should be tidied before review.

## Diagram
```text
Before:  A---w1---w2---typo---fix   <-- feature

   git rebase -i HEAD~4
   pick w1 / squash w2 / squash typo / squash fix

After:   A---F   <-- feature   (F = all changes, new hash)
```
*Interactive rebase collapses many commits into one.*

## How It Works
- `git rebase -i` lets you rewrite a range of commits: reorder, squash, reword, or drop.
- It replays them as new commits, so hashes change.
- `squash` combines and lets you edit the message; `fixup` combines and discards the message.

## Example
```bash
git rebase -i HEAD~5      # or: git rebase -i origin/main
# in the editor: keep the first "pick", change others to "squash" (s) or "fixup" (f)
# save, edit the combined message, done
git push --force-with-lease
```
- Other options: `reword` (change message), `drop` (delete commit), reorder by moving lines.
- Conflicts: fix them, `git add`, `git rebase --continue`, or `git rebase --abort`.
- Shortcut: `git commit --fixup <hash>` while working, then `git rebase -i --autosquash`.

## Watch Out
- Force push is needed since history changed. Do it only on your own branch.
- Alternative: GitHub's "Squash and merge" collapses the PR into one commit on merge.
- Prevention: use `--fixup` commits, or plan on squash-merge.

## Remember
`git rebase -i`, keep one pick, squash the rest.

## Script Overview
- **Hook:** "Your PR has fifty commits named wip and typo. Reviewers won't read that."
  - Show: Terminal with git log --oneline full of wip commits.
- **Point 1:** "Interactive rebase lets you squash, reword, reorder or drop commits."
  - Show: Editor showing the rebase todo list.
- **Point 2:** "Keep the first pick and change the rest to squash."
  - Show: Diagram: many commits collapsing into F.
- **Example:** "Rebase dash i, squash, then force-with-lease because history changed."
  - Show: Code block from Example, ending in a one-line git log.
- **Takeaway:** "Git rebase dash i, keep one pick, squash the rest."
  - Show: Text overlay of the Remember line.
