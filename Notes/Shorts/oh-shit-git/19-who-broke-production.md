# Who Broke Production?!

- **Series:** Oh Sh*t Git → Mistake Recovery (#19)
- **Why it matters:** `git bisect` finds the bad commit in about log2(N) steps, so 1000 commits take about 10 tests.

## Overview
Something is broken, it worked last week, and hundreds of commits landed since. `git bisect` binary-searches history to find the culprit.

## Diagram
```text
 good                                                   bad
  o---o---o---o---o---o---o---o---o---o---o---o---o---o

 Step 1: test the middle -> bad  -> keep the left half
 Step 2: test its middle -> good -> keep the right part
 ... about 10 steps for 1000 commits -> "first bad commit"
```
*Each test halves the range of suspects.*

## How It Works
- Checking commits one by one is slow.
- You give Git a good commit and a bad commit; it checks out the middle, you test, and it halves the range each time.
- 1000 commits take about 10 steps.

## Example
```bash
git bisect start
git bisect bad                 # current commit is broken
git bisect good v1.2.0         # a commit/tag known to work
# Git checks out the middle: test, then run good or bad
git bisect good    # or: git bisect bad
git bisect reset   # when done, go back to your branch
```
- When finished, Git prints "<hash> is the first bad commit".
- Automate: `git bisect run npm test`. The script exits 0 for good, 1-127 (except 125) for bad, 125 to skip.
- `git bisect skip` skips an untestable commit.

## Watch Out
- Always `git bisect reset` afterward, or you stay detached at the bisect commit.
- Prevention: small commits and CI on every commit make bisect precise. Write a failing test first.

## Remember
Good, bad, repeat: binary search through history.

## Script Overview
- **Hook:** "A thousand commits, one bug. How do you find the culprit in ten steps?"
  - Show: Terminal with git log scrolling past hundreds of commits.
- **Point 1:** "Bisect binary-searches history between a good commit and a bad one."
  - Show: Diagram: the row of commits.
- **Point 2:** "Each test halves the range, so a thousand commits takes about ten tests."
  - Show: Diagram: Step 1 and Step 2 lines.
- **Example:** "Start, mark bad, mark good, repeat. Or automate it with bisect run."
  - Show: Terminal: bisect session from Example ending in 'first bad commit'.
- **Takeaway:** "Good, bad, repeat: binary search through history."
  - Show: Text overlay of the Remember line.
