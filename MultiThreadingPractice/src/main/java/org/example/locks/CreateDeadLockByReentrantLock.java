package org.example.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CreateDeadLockByReentrantLock {
    private final Lock lock1 = new ReentrantLock();
    private final Lock lock2 = new ReentrantLock();

    public static void main(String[] args) {
        CreateDeadLockByReentrantLock obj = new CreateDeadLockByReentrantLock();
        Thread t1 = new Thread(obj::method1);
        Thread t2 = new Thread(obj::method2);

        t1.start();
        t2.start();

    }

    public void method1() {
        lock1.lock();
        try {
            System.out.println("Lock 1 is acquired by " + Thread.currentThread().getName());
            try {
                Thread.sleep(3000);
                lock2.lock();
                try {
                    System.out.println("Lock 2 is acquired by " + Thread.currentThread().getName());
                } finally {
                    lock2.unlock();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } finally {
            lock1.unlock();
        }
    }

    public void method2() {
        lock2.lock();
        try {
            System.out.println("Lock 2 is acquired by " + Thread.currentThread().getName());
            try {
                Thread.sleep(3000);
                lock1.lock();
                try {
                    System.out.println("Lock 1 is acquired by " + Thread.currentThread().getName());
                } finally {
                    lock1.unlock();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } finally {
            lock2.unlock();
        }


    }
}
