# Who Wrote This Garbage?! (It Was Me)

- **Series:** Oh Sh*t Git → Mistake Recovery (#20)
- **Why it matters:** `git blame` shows the history behind a line, which is for understanding the reason, not for assigning fault.

## Overview
There's a baffling line of code and you need to know who changed it and why. Often it turns out to be you.

## How It Works
- `git blame` walks history for each line and shows the last commit that changed it: hash, author, date.
- That last change may be only a reformat or rename, not the origin.
- The author is only the start: the commit message and linked PR give the why.

## Example
```bash
git blame -L 10,25 app.js            # only lines 10-25
git blame -w -C app.js               # ignore whitespace, follow moved code
git show <hash>                      # read the whole commit and message
git log -S"someFunction" --oneline   # find when a string was added/removed
git log -L :someFunction:app.js      # history of a function
```
- Ignore formatting-only commits: list them in a file and run `git config blame.ignoreRevsFile .git-blame-ignore-revs`.
- GitHub and VS Code (GitLens) show blame inline, and GitHub's Blame view links to the PR.

## Watch Out
- Use blame for context, not as a weapon: code ownership belongs to the team.
- Prevention: write commit messages that explain why, and keep formatting changes in separate commits.

## Remember
Blame the commit, not the person. Ask why, not who.

## Script Overview
- **Hook:** "That baffling line of code? Git can tell you who wrote it and why."
  - Show: Editor on a confusing line of code, face-to-camera shrug.
- **Point 1:** "Blame shows the last commit that touched each line: hash, author, date."
  - Show: Terminal: git blame -L 10,25 output.
- **Point 2:** "The commit message and PR hold the why, not just the who."
  - Show: Terminal: git show on the hash.
- **Example:** "Blame with dash w and dash C, then log dash S to find when it appeared."
  - Show: Code block from Example.
- **Takeaway:** "Blame the commit, not the person. Ask why, not who."
  - Show: Text overlay of the Remember line.
