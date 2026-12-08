# I'm Terrified to Force Push!

- **Series:** Oh Sh*t Git → Mistake Recovery (#13)
- **Why it matters:** After amend or rebase you must force push, and `--force-with-lease` does it without clobbering other people's work.

## Overview
You rebased or amended your PR branch and a normal push is rejected. You must force push but fear overwriting a teammate's commits.

## How It Works
- Rebase and amend rewrite commits, so your branch diverges from the remote and Git refuses a non-fast-forward push.
- `--force` overwrites the remote no matter what.
- `--force-with-lease` is conditional: it succeeds only if the remote branch is still where your `origin/<branch>` says. If someone pushed since your last fetch, it fails.

## Example
```bash
git push --force-with-lease
git push --force-with-lease --force-if-includes   # extra safety (Git 2.30+)
```
- Default lease compares with your remote-tracking ref.
- If rejected: fetch, look at what they pushed (`git log origin/feature`), rebase onto it, retry.
- More precise: `--force-with-lease=feature:<expected-hash>`.

## Watch Out
- If you `git fetch` (or an IDE auto-fetches) without looking at new commits, the lease is satisfied and you still overwrite them. `--force-if-includes` also checks you integrated them.
- Prevention: alias it so you never type plain `--force`, only force push your own branches, never `main`, and enable branch protection.

## Remember
`--force-with-lease`: force, but only if nobody else pushed.

## Script Overview
- **Hook:** "Need to force push but scared of wiping out a teammate's work?"
  - Show: Terminal showing a rejected push after a rebase.
- **Point 1:** "Rebase rewrites commits, so your branch diverges and a plain push fails."
  - Show: Terminal: the non-fast-forward rejection message.
- **Point 2:** "Plain force overwrites blindly. Force-with-lease checks the remote first."
  - Show: Text overlay comparing the two flags.
- **Point 3:** "If someone pushed since your last fetch, the lease fails."
  - Show: Terminal: rejected push with a stale info message.
- **Example:** "Push with force-with-lease, and add force-if-includes for extra safety."
  - Show: Code block from Example.
- **Takeaway:** "Force-with-lease: force, but only if nobody else pushed."
  - Show: Text overlay of the Remember line.
