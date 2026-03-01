package org.example;

//Note: Running State is not shown: So when the thread state is RUNNABLE, it may be running or waiting for CPU time.

public class StatesOfThread extends Thread {

    @Override
    public void run() {
        System.out.println("Thread %s is running".formatted(Thread.currentThread().getName()));
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        StatesOfThread t1= new StatesOfThread();
        System.out.println("Thread state after creation: " + t1.getState()); // NEW
        t1.start();
        System.out.println("Thread state after starting: " + t1.getState()); // RUNNABLE
        Thread.sleep(500);
        System.out.println("Thread state while sleeping: " + t1.getState()); // TIMED_WAITING
        t1.join();//Main thread will wait for t1 to finish
        System.out.println("Thread state after completion: " + t1.getState()); // TERMINATED
    }
}
