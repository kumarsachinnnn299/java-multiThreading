package org.example;

public class ThreadYield extends Thread{

    @Override
    public void run() {
        System.out.println("Thread " + Thread.currentThread().getName() + " is running.");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i + " from " + Thread.currentThread().getName());
            if (i == 3) {
                System.out.println("Thread " + Thread.currentThread().getName() + " is yielding...");
                Thread.yield(); // Yield to allow other threads to run
            }
        }
    }

    public static void main(String[] args) {
        ThreadYield t1 = new ThreadYield();
        ThreadYield t2 = new ThreadYield();

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        t1.start();
        t2.start();
    }
}
