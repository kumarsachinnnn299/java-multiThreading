package org.example.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockCounter {
    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private final Lock readLock = lock.readLock();
    private final Lock writeLock = lock.writeLock();
    private int count = 0;

    public static void main(String[] args) throws InterruptedException {
        ReadWriteLockCounter obj = new ReadWriteLockCounter();
        Runnable readTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Thread " + Thread.currentThread().getName() + " read count: " + obj.getCount());
                }
            }
        };
        Runnable writeTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    obj.increment();
                    System.out.println("Thread " + Thread.currentThread().getName() + " incremented count.");
                }
            }
        };

        Thread writerThread = new Thread(writeTask, "Writer-Thread");
        Thread readerThread1 = new Thread(readTask, "Reader-Thread-1");
        Thread readerThread2 = new Thread(readTask, "Reader-Thread-2");
        writerThread.start();
        readerThread1.start();
        readerThread2.start();
        writerThread.join();
        readerThread1.join();
        readerThread2.join();
        System.out.println("Final count: " + obj.getCount());
    }

    public void increment() {
        writeLock.lock();
        try {
            count++;
        } finally {
            writeLock.unlock();
        }
    }

    public int getCount() {
        readLock.lock();
        try {
            return count;
        } finally {
            readLock.unlock();
        }
    }
}
