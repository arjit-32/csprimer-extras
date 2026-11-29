# Exercise: Multi-Provider Payment Gateway Framework

## Objective
Design a multi-provider payment processing engine demonstrating:
1. **Abstract Base Class**: An abstract `AbstractPaymentGateway` managing shared credentials and common validation.
2. **Interfaces**: An `Auditable` interface with default and static methods.
3. **Sealed Class Hierarchy**: A sealed `PaymentResponse` hierarchy permitting `Success`, `Failure`, and `RequiresOtp`.
4. **Object Overrides**: Proper `equals()`, `hashCode()`, and `toString()` on domain request models.
