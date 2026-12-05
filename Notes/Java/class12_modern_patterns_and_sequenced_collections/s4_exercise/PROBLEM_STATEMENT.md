# Exercise: Modern E-Commerce Order & Audit Pipeline

## Scenario
You are designing the core order settlement and audit tracking engine for a modern financial platform.
The platform handles various payment types, enforces strict state transitions, and maintains an in-memory chronological audit journal.

## Architectural Requirements
1. **Domain Modeling with Modern Java Records & Sealed Types**:
   - Model `PaymentMethod` as a sealed interface permitting:
     - `CreditCard(String panLast4, String expiry, double limit)`
     - `UpiPayment(String vpa, String bankCode)`
     - `CryptoWallet(String walletAddress, String network)`
   - Model `OrderEvent` as a record:
     - `record OrderEvent(String eventId, String orderId, LocalDateTime timestamp, String description)`
2. **Order Settlement Engine (Pattern Matching Switch + Record Patterns)**:
   - Implement `processPayment(PaymentMethod payment, double amount)` using a `switch` expression with:
     - Guarded patterns (`when`) to flag suspicious or out-of-limit transactions.
     - Record deconstruction to unpack components (e.g. VPA, limit, wallet network) directly in the case head.
     - Exhaustive sealed type handling without a fallback `default` branch.
3. **Sequenced Audit Log (Sequenced Collections)**:
   - Maintain an audit journal of `OrderEvent` objects using a `SequencedCollection`.
   - Provide methods to:
     - Log events at the end (`addLast`).
     - Retrieve the most recent event (`getLast`) and the genesis event (`getFirst`).
     - Produce a chronological and a reverse-chronological view of recent audits using `reversed()`.
4. **Compile & Run**:
   - Execute the solution and ensure zero compiler warnings, zero raw types, and no legacy idioms.
