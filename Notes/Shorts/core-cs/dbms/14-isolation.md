# Isolation — Why Can Two Queries See Different Data?

- **Series:** Core CS → DBMS (#14)
- **Why it matters:** Understand concurrent transaction behavior.

## Overview
Isolation is the "I" in ACID. It controls how much a running transaction can see of changes made by other concurrent transactions. Perfect isolation is expensive, so databases let you choose how strict to be.

## How It Works
- Many transactions run at once, reading and writing the same tables.
- Without isolation, a transaction could read another's half-finished, uncommitted changes.
- The database uses locks or versioned snapshots (see MVCC) to hide in-progress work.
- The strictness is set by the **isolation level**: stricter means fewer surprises but more waiting or aborted transactions.

## Example
- Request A starts a transaction and reads a product's stock: 1.
- Request B buys the last item and commits.
- Request A reads again, or acts on its first read, and uses stale data. Whether its second read shows 0 or 1 depends on the isolation level.

## Watch Out
- Commonly confused with atomicity: atomicity is one transaction, all or nothing. Isolation is how several transactions see each other.
- Bugs like overselling stock, double-spending or wrong totals come from not understanding isolation.
- They tend to appear only under real concurrent traffic, not in testing.

## Remember
Isolation decides what concurrent transactions are allowed to see of each other's work.

## Script Overview
- **Hook:** "Same query twice, different answers. Is your database broken?"
  - Show: Face-to-camera, then two identical SELECTs on screen returning 1 then 0.
- **Point 1:** "Isolation is the I in ACID: what can I see of others?"
  - Show: Text overlay: ACID with the I highlighted.
- **Point 2:** "Perfect isolation is slow, so databases give you a dial."
  - Show: Text overlay: a slider labelled 'isolation level' from loose to strict.
- **Point 3:** "It is not atomicity. Atomicity is one transaction, isolation is many."
  - Show: Two-column text overlay: Atomicity vs Isolation.
- **Example:** "A reads stock of one, B buys it, A acts on stale data."
  - Show: Terminal with two sessions side by side, A and B, following the Example bullets.
- **Takeaway:** "Isolation decides what concurrent transactions may see of each other's work."
  - Show: Face-to-camera with the Remember line as text overlay.
