package class09_multithreading_and_concurrency.s5_exercise;

import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;

/**
 * ConcurrentBankingApp — Complete Solution for Class 9 Capstone Exercise.
 */
public class ConcurrentBankingApp {

    public static class ThreadSafeAccount {
        private final String accountNumber;
        private double balance;
        private final ReentrantLock lock = new ReentrantLock();

        public ThreadSafeAccount(String accountNumber, double initialBalance) {
            this.accountNumber = accountNumber;
            this.balance = initialBalance;
        }

        public void deposit(double amount) {
            lock.lock();
            try {
                this.balance += amount;
            } finally {
                lock.unlock();
            }
        }

        public boolean withdraw(double amount) {
            lock.lock();
            try {
                if (this.balance >= amount) {
                    this.balance -= amount;
                    return true;
                }
                return false;
            } finally {
                lock.unlock();
            }
        }

        public double getBalance() {
            lock.lock();
            try {
                return balance;
            } finally {
                lock.unlock();
            }
        }

        public String getAccountNumber() { return accountNumber; }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== High-Concurrency Bank Account Settlement ===");

        double initialBalance = 10_000.00;
        ThreadSafeAccount account = new ThreadSafeAccount("AC-984210", initialBalance);

        int depositCount = 100;
        double depositAmount = 100.0;
        int withdrawCount = 100;
        double withdrawAmount = 50.0;

        int totalTasks = depositCount + withdrawCount;
        CountDownLatch latch = new CountDownLatch(totalTasks);

        ExecutorService pool = Executors.newFixedThreadPool(10);

        // Submit concurrent deposits
        for (int i = 0; i < depositCount; i++) {
            pool.submit(() -> {
                try {
                    account.deposit(depositAmount);
                } finally {
                    latch.countDown();
                }
            });
        }

        // Submit concurrent withdrawals
        for (int i = 0; i < withdrawCount; i++) {
            pool.submit(() -> {
                try {
                    account.withdraw(withdrawAmount);
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await(); // Wait for all 200 concurrent tasks to complete
        pool.shutdown();

        double expectedBalance = initialBalance + (depositCount * depositAmount) - (withdrawCount * withdrawAmount);
        double actualBalance = account.getBalance();

        System.out.printf("Initial Balance   : $%,.2f%n", initialBalance);
        System.out.printf("Total Deposited   : +$%,.2f (%d tx)%n", depositCount * depositAmount, depositCount);
        System.out.printf("Total Withdrawn   : -$%,.2f (%d tx)%n", withdrawCount * withdrawAmount, withdrawCount);
        System.out.printf("Expected Balance  : $%,.2f%n", expectedBalance);
        System.out.printf("Actual Balance    : $%,.2f%n", actualBalance);

        if (Double.compare(expectedBalance, actualBalance) == 0) {
            System.out.println("SUCCESS! Account balance is 100% mathematically consistent under heavy concurrency.");
        } else {
            System.err.println("FAILURE! Race condition corrupted account balance.");
        }
    }
}
