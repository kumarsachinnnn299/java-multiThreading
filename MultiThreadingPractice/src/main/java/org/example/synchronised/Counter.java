package org.example.synchronised;

public class Counter {
    private int c=0;

    public synchronized void increment() {//synchronized method to ensure that only one thread can access it at a time
        c++;
    }

    public int getCount() {
        return c;
    }
}
