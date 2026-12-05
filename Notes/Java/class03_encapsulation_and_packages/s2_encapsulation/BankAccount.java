package class03_encapsulation_and_packages.s2_encapsulation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A well-encapsulated account. The INVARIANTS this class guarantees, no matter who calls it:
 *   1. balance is never negative
 *   2. the holder name is never blank
 *   3. balance only changes through deposit/withdraw, and every change is recorded in history
 * Outside code cannot break these because the representation (balance, history) is private
 * and there is deliberately NO setBalance().
 */
public class BankAccount {

    private final String accountNumber;      // final + no setter => immutable identity
    private String accountHolder;
    private double balance;
    private final List<Double> history = new ArrayList<>();   // +deposit, -withdrawal

    public BankAccount(String accountNumber, String accountHolder, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative: " + openingBalance);
        }
        this.accountNumber = accountNumber;
        setAccountHolder(accountHolder);      // reuse the validation (a subclass could override this - another reason to make it final or private later)
        this.balance = openingBalance;
    }

    // ---- Queries -------------------------------------------------------------------------
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance()       { return balance; }

    /**
     * Returns a READ-ONLY VIEW of the history. Returning 'history' itself would let callers
     * add/clear entries and silently corrupt our state (see LeakyAccountDemo).
     * Use List.copyOf(history) instead if you want a snapshot rather than a live view.
     */
    public List<Double> getHistory() {
        return Collections.unmodifiableList(history);
    }

    // ---- Commands: behaviour, not raw field access ---------------------------------------
    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder name must not be blank");
        }
        this.accountHolder = accountHolder.strip();
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive: " + amount);
        }
        balance += amount;
        history.add(amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive: " + amount);
        }
        if (amount > balance) {
            throw new IllegalStateException("Insufficient funds: balance=" + balance + ", requested=" + amount);
        }
        balance -= amount;
        history.add(-amount);
    }

    @Override
    public String toString() {
        return accountNumber + " [" + accountHolder + "] balance=" + balance;
    }
}
