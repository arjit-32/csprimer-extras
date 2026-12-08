# Authorization-Aware Retrieval: Filter Before the LLM

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#101)
- **Why it matters:** If restricted text reaches the prompt, the model can leak it; permissions must be enforced at retrieval.

## Overview
If retrieval ignores permissions, a junior employee's question can pull salary data into the prompt, and the model may summarise it. Telling the model "do not reveal confidential info" is not a security control.

## Diagram
```text
 user --> auth --> verified identity --> resolve groups
                                              |
        vector + keyword search WITH ACL filter
                                              |
              only chunks the user may read --> LLM prompt
```
*Permissions are enforced at retrieval, so the LLM never sees restricted text.*

## How It Works
- Store access control data on each chunk, mirrored from the source system.
- Take identity from the authenticated server-side session, never from the request body.
- Resolve the user's groups and pass them as a filter to both searches.
- Keep permissions in sync: when source permissions change, update chunk metadata.

## Example
```python
@app.get("/ask")
def ask(q: str, user=Depends(current_user)):    # from verified auth token
    groups = get_groups(user.id)
    hits = index.query(embed(q), top_k=10, filter={"acl": {"any_of": groups}})
    return answer_from(q, hits)
```
Filter syntax varies by store; the point is that groups come from the verified user.

## Watch Out
- Filtering after generation is too late, because the model already saw the secret.
- Do not leak restricted titles, citations or counts, and define how fast revocations must apply.

## Key Takeaways
- Enforce permissions at retrieval, not in the prompt.
- Identity comes from the server, never the client.
- Test with users of different permissions.

## Remember
If the LLM saw it, assume it can leak it, so enforce permissions at retrieval.
