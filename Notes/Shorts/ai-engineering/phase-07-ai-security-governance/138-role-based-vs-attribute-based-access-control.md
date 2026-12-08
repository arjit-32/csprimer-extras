# Role-Based vs Attribute-Based Access Control

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#138)
- **Why it matters:** AI assistants touch many documents and tools; you need an access model that scales beyond a few roles.

## Overview
RBAC and ABAC are two ways to model access rules. Hard-coded "if user is admin" cannot express "managers see their department's documents, but not HR files", and inconsistent logic leaks.

## How It Works
- RBAC: permissions attach to roles (viewer, editor, admin) and users get roles. Simple and auditable.
- ABAC: rules over attributes of user, resource, action and context (department, sensitivity, region). Flexible and fine-grained, but harder to reason about.
- RBAC suffers role explosion as rules get specific. Many systems use roles for coarse access and attributes for document-level checks.
- For RAG, document metadata (department, sensitivity, tenant) is what the retrieval filter evaluates.

## Example
```python
def can_read(user, doc):
    if "reader" not in user["roles"]:                # RBAC: coarse
        return False
    return (user["dept"] == doc["dept"]              # ABAC: per document
            and doc["sensitivity"] <= user["clearance"])
```
- A finance reader with clearance 2 can read a finance doc at sensitivity 1 (`True`), but not an HR doc (`False`).

## Watch Out
- Use one policy decision point, called from both retrieval and tool execution.
- Stale attributes mean wrong access, so sync them from your identity provider.

## Key Takeaways
- Roles for coarse access, attributes for fine-grained.
- One shared policy for retrieval and tools.
- Policy engines (for example OPA) help once rules grow.

## Remember
Use roles for coarse access and attributes for fine-grained decisions, from one shared policy.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [WorkOS: RBAC vs ABAC (side-by-side images)](https://workos.com/blog/rbac-vs-abac) · credit: WorkOS
- [AWS Prescriptive Guidance: types of access control (RBAC, ABAC comparison table)](https://docs.aws.amazon.com/prescriptive-guidance/latest/saas-multitenant-api-access-authorization/access-control-types.html) · credit: AWS
