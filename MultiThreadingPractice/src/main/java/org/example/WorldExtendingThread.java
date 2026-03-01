package org.example;

public class WorldExtendingThread extends Thread{

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i + " from " + Thread.currentThread().getName());
        }
    }
}
