# Authorization-Aware Retrieval: Filter Before the LLM

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#101)
- **Why it matters:** If restricted text reaches the prompt, the model can leak it; permissions must be enforced at retrieval.

## Overview
Not everyone can read every document. If retrieval ignores permissions, a junior employee's question can pull salary data into the prompt, and the model may summarise it. Telling the model "do not reveal confidential info" is not a security control; permissions must be enforced at retrieval.

## Diagram
```text
 user --> auth --> verified identity (server-side)
                          |
                          v
                   resolve groups
                          |
                          v
 +-----------------------------------------+
 | vector + keyword search WITH ACL filter |
 +--------------------+--------------------+
                      v
        only chunks the user may read
                      v
                    LLM prompt
```
*Permissions are enforced at retrieval, so the LLM never sees restricted text.*

## How It Works
- Store access control data on each chunk (users, groups or roles), mirrored from the source system.
- Take identity from the authenticated server-side session, never from the request body.
- Resolve the user's groups and pass them as a filter to vector and keyword search.
- Only chunks the user may read become candidates; the LLM never sees the rest.
- Keep permissions in sync: when source permissions change, update chunk metadata.

## Example
```python
@app.get("/ask")
def ask(q: str, user=Depends(current_user)):   # from verified auth token
    groups = get_groups(user.id)
    hits = index.query(embed(q), top_k=10,
                       filter={"acl": {"any_of": groups}})   # syntax varies by store
    return answer_from(q, hits)
```
Filter syntax differs per vector database. The key point is that groups come from the verified user, not from the client.

## Watch Out
- Permission sync lag is a real risk; define how fast revocations must apply.
- Do not leak restricted titles, citations or counts in the response.
- Do not rely on prompt instructions to hide data.
- Test with users of different permissions and assert different results.
- Common mistake: filtering after generation, when the model already saw the secret.

## Remember
If the LLM saw it, assume it can leak it, so enforce permissions at retrieval.

## Script Overview
- **Hook:** "An intern asks a harmless question and your AI answers from the CEO's salary sheet."
  - Show: Face to camera, then a text overlay: salary sheet in the prompt.
- **Point 1:** "If retrieval ignores permissions, restricted text lands in the prompt."
  - Show: The Diagram, pointing at the LLM prompt box.
- **Point 2:** "A prompt saying 'do not reveal' is not a security control."
  - Show: Text overlay: instruction is not enforcement.
- **Point 3:** "Store ACLs on chunks, and filter by the server-verified user's groups."
  - Show: The Diagram's ACL filter box.
- **Example:** "An endpoint resolves groups from the auth token and passes them as a search filter."
  - Show: The FastAPI code block, highlighting get_groups and the filter.
- **Takeaway:** "If the LLM saw it, assume it can leak it, so enforce permissions at retrieval."
  - Show: Face to camera with the line as a text overlay.
