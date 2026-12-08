# Role-Based vs Attribute-Based Access Control

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#138)
- **Why it matters:** AI assistants touch many documents and tools; you need an access model that scales beyond a few roles.

## Overview
RBAC and ABAC are two ways to model access rules. Hard-coding "if user is admin" does not scale to rules like "managers see their department's documents, but not HR files, unless on the legal team", and inconsistent logic leaks.

## How It Works
- **RBAC:** permissions attach to roles (viewer, editor, admin) and users get roles. Simple and auditable.
- **ABAC:** policies are rules over attributes of user, resource, action and context (department, sensitivity, region, time). More flexible and fine-grained, but harder to reason about.
- RBAC suffers role explosion when rules get specific; ABAC computes from attributes instead.
- Many systems combine them: roles for coarse access, attributes for document-level conditions.
- For RAG, document metadata (department, sensitivity, tenant) is the resource attribute set the retrieval filter uses.

## Example
Output: `True` then `False`. The role gates coarse access; attributes decide per document.

```python
def can_read(user, doc):
    if "reader" not in user["roles"]:                # RBAC
        return False
    return (user["dept"] == doc["dept"]              # ABAC
            and doc["sensitivity"] <= user["clearance"])

u = {"roles": ["reader"], "dept": "finance", "clearance": 2}
print(can_read(u, {"dept": "finance", "sensitivity": 1}))
print(can_read(u, {"dept": "hr", "sensitivity": 1}))
```

## Watch Out
- Use one policy decision point, called from retrieval and tool execution alike.
- Keep attributes accurate and synced from your identity provider; stale attributes mean wrong access.
- Policy engines (for example OPA) help once rules grow.
- Common mistake: separate permission logic in the app, vector store and tools that drift apart.

## Remember
Use roles for coarse access and attributes for fine-grained decisions, from one shared policy.

## Script Overview
- **Hook:** "Managers see their department's files, except HR, unless they are legal. Is that a role?"
  - Show: Face-to-camera, then that rule as a text overlay.
- **Point 1:** "RBAC attaches permissions to roles: simple and auditable."
  - Show: Text overlay: user -> role -> permissions.
- **Point 2:** "ABAC evaluates attributes of user, resource and context: flexible but harder to reason about."
  - Show: Text overlay: department, sensitivity, region, time.
- **Point 3:** "Combine them: roles for coarse access, attributes for per-document decisions."
  - Show: Text overlay: 'role gate, then attribute check'.
- **Example:** "One finance reader gets True for a finance doc and False for an HR doc."
  - Show: The Python code block and its two printed results.
- **Takeaway:** "Roles for coarse access, attributes for fine-grained decisions, one shared policy."
  - Show: Face-to-camera with the Remember line as a text overlay.
