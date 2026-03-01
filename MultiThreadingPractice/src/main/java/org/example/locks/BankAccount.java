package org.example.locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private final Lock lock = new ReentrantLock();
    private int balance = 100;

    public void withdrawWithExplicitLock(int amount) throws InterruptedException {
        System.out.println("Thread " + Thread.currentThread().getName() + " is trying to withdraw " + amount);
        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {//it will wait for lock to acquire for this time
                if (balance >= amount) {
                    try {
                        System.out.println("Thread " + Thread.currentThread().getName() + " is proceeding with withdrawal  ");
                        Thread.sleep(3000);
                        balance -= amount;
                        System.out.println("Thread " + Thread.currentThread().getName() + " completed withdrawal. Remaining balance: " + balance);
                    } catch (Exception e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println("Thread " + Thread.currentThread().getName() + " insufficient balance to withdraw " + amount);

                }
            } else {
                System.out.println("Thread " + Thread.currentThread().getName() + " could not acquire lock to withdraw " + amount);
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized void withdrawWithSynchronised(int amount) throws InterruptedException {
        System.out.println("Thread " + Thread.currentThread().getName() + " is trying to withdraw " + amount);
        if (balance >= amount) {
            System.out.println("Thread " + Thread.currentThread().getName() + " is proceeding with withdrawal  ");
            Thread.sleep(10000);
            balance -= amount;
            System.out.println("Thread " + Thread.currentThread().getName() + " completed withdrawal. Remaining balance: " + balance);
        } else {
            System.out.println("Thread " + Thread.currentThread().getName() + " insufficient balance to withdraw " + amount);

        }
    }
}
