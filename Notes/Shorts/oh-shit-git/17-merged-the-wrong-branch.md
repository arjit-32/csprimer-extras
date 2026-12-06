# I Merged the Wrong Branch!

- **Series:** Oh Sh*t Git → Mistake Recovery (#17)
- **Why it matters:** Undoing a merge needs `-m 1`, and reverting it has a trap when you merge the branch again.

## Overview
You merged a broken feature branch into `main`. Undoing it depends on whether you pushed, and a merge commit needs `-m 1` to revert.

## Diagram
```text
  A---B-----M---R  <-- main
       \   /
        C-D        <-- bad-feature

  M has parent 1 = B (main) and parent 2 = D (feature)
  git revert -m 1 M  --> R undoes C and D, keeps main's line
```
*-m 1 tells Git to revert towards the main line.*

## How It Works
- A merge commit has two parents, so Git doesn't know which is the mainline to revert towards. Plain `git revert` refuses.
- `-m 1` picks parent 1 (the branch you were on, such as `main`), so the revert undoes everything the merged branch brought in.

## Example
```bash
# not pushed yet:
git reset --hard HEAD~1            # (or ORIG_HEAD right after the merge)

# already pushed:
git revert -m 1 <merge-commit-hash>
git push
```
- Unpushed: reset is simplest. `ORIG_HEAD` points to where `main` was before the merge.
- Pushed: always revert (see #5).

## Watch Out
- Gotcha: after reverting, Git thinks the branch is already merged, so merging the fixed feature later skips the old changes. Fix: first `git revert <the-revert-commit>`, or rebase/recreate the branch with new commits.
- Prevention: use PRs with review and CI, and check the branch name before merging.

## Remember
Merge commits need `git revert -m 1`. And re-merging later requires reverting the revert.

## Script Overview
- **Hook:** "You merged the wrong branch into main. Why does plain revert refuse?"
  - Show: Terminal showing the error from git revert on a merge commit.
- **Point 1:** "A merge commit has two parents, so Git doesn't know which side to keep."
  - Show: Diagram: M with parents B and D.
- **Point 2:** "Dash m 1 says keep parent one, the branch you merged into."
  - Show: Diagram: R undoing C and D.
- **Point 3:** "Re-merging the fixed branch later skips the reverted changes."
  - Show: Text overlay: revert the revert first.
- **Example:** "Unpushed: reset hard. Pushed: revert dash m 1 and push."
  - Show: Code block from Example.
- **Takeaway:** "Merge commits need revert dash m 1, and re-merging means reverting the revert."
  - Show: Text overlay of the Remember line.
