package org.example;

public class WorldImplementingRunnable implements Runnable{

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i + " from " + Thread.currentThread().getName());
        }
    }
}
