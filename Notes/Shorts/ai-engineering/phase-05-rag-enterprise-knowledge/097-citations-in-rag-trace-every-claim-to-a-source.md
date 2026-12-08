# Citations in RAG: Trace Every Claim to a Source

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#97)
- **Why it matters:** Citations let users verify answers and let you audit the system.

## Overview
Enterprise users need to check where an answer came from, especially for policy, legal and finance. Citations link each claim to a document and page, but only if the system, not the model's imagination, produced the link.

## How It Works
- Give each retrieved chunk an ID and keep its metadata (document, page, section).
- Ask the model to mark claims with those IDs.
- Parse the output and map IDs back to stored metadata; never let the model write file names or URLs freely.
- Reject or flag citations whose IDs were not in the supplied context.
- Show the user a title, page and link, ideally with the quoted passage.

## Example
```python
import re
supplied = {"P1": meta1, "P2": meta2}
cited = set(re.findall(r"\[(P\d+)\]", answer))
unknown = cited - supplied.keys()
if unknown or not cited:
    flag_for_review(answer)
sources = [supplied[c] for c in cited if c in supplied]
```
A citation like [P9] that was never supplied is caught, and displayed sources come from stored metadata.

## Watch Out
- A real citation does not prove the claim is supported; sample-check that cited text backs it.
- Store page numbers and stable document versions to make links precise.
- Never show citations to documents the user cannot access.
- Link to the version that was used, not necessarily the latest.
- Common mistake: letting the model generate source names, which can be fabricated.

## Remember
The model picks the IDs, your system supplies the sources, and you always validate the link.

## Script Overview
- **Hook:** "Your AI cites 'Employee Handbook, page 47', and that page does not exist."
  - Show: Text overlay of the fake citation.
- **Point 1:** "Models can invent citations, so never let them write sources freely."
  - Show: Text overlay: model writes IDs only.
- **Point 2:** "Give chunks IDs like P1, and let code map IDs back to stored metadata."
  - Show: Text overlay: P1 maps to title, page, link.
- **Point 3:** "A real citation still needs sample-checking, and an access check."
  - Show: Text overlay: valid ID is not the same as supported claim.
- **Example:** "The model cites P9 which was never supplied, and the code flags it."
  - Show: The Python code block, highlighting the unknown set.
- **Takeaway:** "The model picks IDs, your system supplies sources, and you always validate the link."
  - Show: Face to camera with the line as a text overlay.
