package org.example;

public class ThreadInterrupt extends Thread{

    @Override
    public void run() {
        try {
            System.out.println("Thread is running...");
            System.out.println("Thread is going to sleep for 5 seconds...");
                Thread.sleep(5000);

        } catch (InterruptedException e) {
            System.out.println("Thread was interrupted: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ThreadInterrupt t1 = new ThreadInterrupt();
        t1.start();


        System.out.println("Main thread is interrupting the sleeping thread...");
        t1.interrupt(); // Interrupt the sleeping thread
    }
}
