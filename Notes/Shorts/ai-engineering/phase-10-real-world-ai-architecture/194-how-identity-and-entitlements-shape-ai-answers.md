# How Identity and Entitlements Shape AI Answers

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#194)
- **Why it matters:** Two employees asking the same question should get answers based only on what each is allowed to see.

## Overview
If the assistant retrieves everything and a prompt says "do not reveal secrets", it will eventually leak. Permissions must be enforced by code before the model sees any text.

## Diagram
```text
 "What is the bonus policy?"
 HR user    groups [hr, everyone] --+
 Other user groups [everyone]     --+--> ACL filter --> index
                                              |
              LLM sees only text this user could already open
```
*The filter runs in code before retrieval.*

## How It Works
- Authentication says who you are. Entitlements say what you may see or do.
- Resolve identity, tenant, groups and roles from a verified token.
- Documents carry access metadata copied from the source system, kept in sync including revocations.
- Call tools with the user's identity or a scoped token, not a powerful shared service account.

## Example
```python
def retrieve(q_vec, user):
    allowed = user.groups + [user.id, "everyone"]
    return index.query(q_vec, top_k=5,
                       filter={"acl": {"$in": allowed}})
```
- Filter syntax varies by vector database. The HR user gets HR documents and the other does not, so answers differ.

## Watch Out
- Never use prompt wording as a security control.
- Entitlement sync lag is a risk. Check live for sensitive sources, and apply the same filter to caches and citations.

## Key Takeaways
- Filter by entitlements in code, before retrieval.
- The model should only see what the user could open.
- Test with different roles on every release.

## Remember
If the user could not open it, the model must never see it.
