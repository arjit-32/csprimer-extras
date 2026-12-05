# Exercise: High-Concurrency Bank Account Settlement

## Objective
Design a multi-threaded banking settlement system demonstrating:
1. **Thread-Safe Account Model**:
   - `BankAccount(String accountNumber, double initialBalance)`
   - Methods: `deposit(double amount)` and `withdraw(double amount)` guarded by synchronization or explicit locks.
2. **Concurrent Transaction Simulation**:
   - Create 100 concurrent deposit tasks ($100 each) and 100 concurrent withdrawal tasks ($50 each).
   - Execute all 200 tasks across a fixed thread pool of 10 threads.
3. **Consistency Verification**:
   - Verify that final balance mathematically matches:
     $$\text{Final Balance} = \text{Initial Balance} + (100 \times 100) - (100 \times 50)$$
