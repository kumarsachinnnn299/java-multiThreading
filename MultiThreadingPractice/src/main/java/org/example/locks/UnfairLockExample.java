package org.example.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UnfairLockExample {

    private final Lock unfairLock = new ReentrantLock();//if we pass true in constructor it will create fair lock

    public static void main(String[] args) {
        UnfairLockExample obj = new UnfairLockExample();
        Thread t1 = new Thread(obj::accessResource, "Thread-1");
        Thread t2 = new Thread(obj::accessResource, "Thread-2");
        Thread t3 = new Thread(obj::accessResource, "Thread-3");
        t1.start();
        t2.start();
        t3.start();
    }

    public void accessResource() {
        unfairLock.lock();
        try {
            System.out.println("Thread " + Thread.currentThread().getName() + " acquired the lock and is accessing the resource.");
            Thread.sleep(2000); // Simulate work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.println("Thread " + Thread.currentThread().getName() + " is releasing the lock.");
            unfairLock.unlock();
        }
    }
}
