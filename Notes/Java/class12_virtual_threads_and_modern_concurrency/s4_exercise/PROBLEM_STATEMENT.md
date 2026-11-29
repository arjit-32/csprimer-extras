# Exercise: High-Throughput E-Commerce Checkout Gateway

## Scenario
You are modernizing an e-commerce checkout gateway that experiences massive traffic spikes.
Under the previous platform-thread architecture, a fixed thread pool of 200 threads was easily exhausted when 5,000 customers attempted to checkout simultaneously, resulting in `504 Gateway Timeout` errors and connection drops.

## Architectural Objectives
1. **Virtual Thread Execution Engine**:
   - Utilize `Executors.newVirtualThreadPerTaskExecutor()` within modern `try-with-resources` blocks to manage checkout requests without platform thread pool limits.
2. **Concurrent Subtask Fan-Out**:
   - For every checkout request, fan out three independent remote I/O calls concurrently:
     - `checkInventory(orderId)` ($\approx 30\text{ ms}$ simulated I/O)
     - `validatePayment(orderId, amount)` ($\approx 50\text{ ms}$ simulated I/O)
     - `calculateShipping(orderId, zipCode)` ($\approx 40\text{ ms}$ simulated I/O)
   - Coordinate the results so the total checkout duration is bounded by the slowest subtask ($\approx 50\text{ ms}$ instead of sequential $120\text{ ms}$).
3. **Non-Pinning Synchronization**:
   - Maintain shared gateway metrics (e.g. total volume, total revenue, success count).
   - Use `ReentrantLock` instead of `synchronized` to ensure carrier threads are never pinned when updating shared state.
4. **Resilience & Throttling**:
   - Protect downstream payment systems by capping concurrent payment validations using a `Semaphore`.
5. **Execution Verification**:
   - Run a benchmark simulating 2,000 to 5,000 concurrent checkout requests and report total throughput and latency.
