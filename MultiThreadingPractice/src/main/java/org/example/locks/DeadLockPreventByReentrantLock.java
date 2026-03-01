package org.example.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockPreventByReentrantLock {
    private final Lock lock = new ReentrantLock();

    public static void main(String[] args) {
        DeadLockPreventByReentrantLock obj = new DeadLockPreventByReentrantLock();
        obj.outerMethod();

        //Dead Lock when Different Thread access the same method
        Runnable task = new Runnable() {
            @Override
            public void run() {
                obj.outerMethod();
            }
        };


    }

    public void outerMethod() {
        lock.lock();
        try {
            System.out.println("Outer method is executing by " + Thread.currentThread().getName());
            innerMethod();
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }

    public void innerMethod() {
        lock.lock();
        try {
            System.out.println("Inner method is executing by " + Thread.currentThread().getName());
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }
}
