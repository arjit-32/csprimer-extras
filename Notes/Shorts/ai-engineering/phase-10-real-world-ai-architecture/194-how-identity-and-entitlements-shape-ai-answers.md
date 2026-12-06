# How Identity and Entitlements Shape AI Answers

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#194)
- **Why it matters:** Two employees asking the same question should get answers based only on what each is allowed to see.

## Overview
Documents have different access levels. If the assistant retrieves everything and relies on a prompt saying "do not reveal secrets", it will eventually leak. Permissions must be enforced by code before the model sees the text.

## Diagram
```text
 Same question: "What is the bonus policy?"

 HR user    --> groups: [hr, everyone] --+
                                         +--> ACL filter --> index
 Other user --> groups: [everyone]     --+         |
                                                   v
              HR sees HR docs + public docs; Other sees public only
                                                   |
                                                   v
                                         LLM sees only allowed text
```
*The filter runs in code before retrieval, so the model never sees forbidden text.*

## How It Works
- Authentication says who you are; entitlements say what you may see or do. The model should only receive text the user could already open.
- Authenticate (for example a verified token) and resolve identity, tenant, groups and roles.
- Documents carry access metadata copied from the source system; keep it in sync, including revoked access.
- Retrieval filters by the user's entitlements, so unauthorized chunks are never fetched.
- Call tools or MCP servers with the user's identity or a scoped on-behalf-of token, not a powerful shared service account; log access decisions and apply the same checks to caches and citations.

## Example
```python
def retrieve(q_vec, user):
    allowed = user.groups + [user.id, "everyone"]
    return index.query(q_vec, top_k=5,
                       filter={"acl": {"$in": allowed}})
```
Filter syntax varies by vector database. Two users, same question: the HR user sees HR documents and the other does not, so answers differ. The model never sees what the filter excluded.

## Watch Out
- Never rely on prompt wording as a security control.
- Entitlement sync lag is a risk; consider live checks at query time for sensitive sources.
- Even a document's existence can be sensitive; do not leak titles in error messages.
- Avoid a shared service account that reads everything; test with different roles on every release.

## Remember
Filter by entitlements in code before retrieval, so the model never sees what the user could not open.

## Script Overview
- **Hook:** "Two employees ask the same question and should get different answers."
  - Show: face-to-camera with a text overlay: same question, two users
- **Point 1:** "Authentication is who you are; entitlements are what you may see."
  - Show: text overlay: authn versus entitlements
- **Point 2:** "Filter retrieval by the user's groups, so forbidden text never reaches the model."
  - Show: the diagram, tracing the two users through the ACL filter
- **Point 3:** "Use on-behalf-of tokens for tools, not a shared super account."
  - Show: text overlay: user-scoped token versus shared service account
- **Example:** "A query filter on ACL groups; HR sees HR documents, others do not."
  - Show: the retrieve() code block
- **Takeaway:** "Enforce permissions in code, not in the prompt."
  - Show: face-to-camera with the Remember line as text overlay
