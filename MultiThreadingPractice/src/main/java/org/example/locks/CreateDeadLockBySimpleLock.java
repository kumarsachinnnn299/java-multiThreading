package org.example.locks;

public class CreateDeadLockBySimpleLock {
    private final SimpleLock lock = new SimpleLock();

    public static void main(String[] args) throws InterruptedException {

        CreateDeadLockBySimpleLock obj = new CreateDeadLockBySimpleLock();
        obj.outerMethod();

    }

    public void outerMethod() throws InterruptedException {

        lock.lock();
        try {
            System.out.println("Outer method is executing by " + Thread.currentThread().getName());
            innerMethod();
        } finally {
            lock.unlock();
        }

    }

    public void innerMethod() throws InterruptedException {
        lock.lock();
        try {
            System.out.println("Inner method is executing by " + Thread.currentThread().getName());
        } finally {
            lock.unlock();
        }
    }
}
