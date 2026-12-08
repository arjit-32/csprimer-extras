# Citations in RAG: Trace Every Claim to a Source

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#97)
- **Why it matters:** Citations let users verify answers and let you audit the system.

## Overview
Enterprise users need to check where an answer came from, especially for policy, legal and finance. A citation only helps if your system, not the model's imagination, produced the link.

## How It Works
- Give each retrieved chunk an ID and keep its metadata (document, page, section).
- Ask the model to mark claims with those IDs.
- Map the IDs back to stored metadata; never let the model write file names or URLs.
- Flag any ID that was not in the supplied context, and show the user title, page and link.

## Example
```python
supplied = {"P1": meta1, "P2": meta2}
cited = set(re.findall(r"\[(P\d+)\]", answer))
if not cited or cited - supplied.keys():
    flag_for_review(answer)
sources = [supplied[c] for c in cited if c in supplied]
```
A made-up [P9] is caught, and displayed sources come from stored metadata.

## Watch Out
- A real citation does not prove the claim is supported; sample-check that the cited text backs it.
- Never show citations to documents the user cannot access, and link to the version that was actually used.

## Key Takeaways
- The model picks IDs; your system supplies the sources.
- Validate every citation against what was retrieved.
- A valid citation still needs spot checks.

## Remember
The model picks the IDs, your system supplies the sources, and you always validate the link.
