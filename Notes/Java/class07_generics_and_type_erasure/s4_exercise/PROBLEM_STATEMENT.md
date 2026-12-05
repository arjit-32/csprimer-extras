# Exercise: In-Memory Type-Safe Generic Entity Repository

## Objective
Design a generic in-memory database repository framework demonstrating:
1. **Bounded Entity Interface**: An `Identifiable<ID>` interface where ID extends `Comparable<ID>`.
2. **Generic Repository Interface**: An interface `Repository<T extends Identifiable<ID>, ID>` with methods:
   - `save(T entity)`
   - `findById(ID id)`
   - `findAll()`
   - `copyAllTo(List<? super T> destination)` (PECS Consumer Super demonstration).
3. **Concrete Implementation & Test Cases**:
   - Implement for a `User` entity and demonstrate type-safe querying.
