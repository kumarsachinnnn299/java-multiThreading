package org.example;

public class SetDaemon extends Thread{

    @Override
    public void run() {

            for (; ; ) {
                System.out.println("Hello  from " + Thread.currentThread().getName());

            }

    }

    public static void main(String[] args) throws InterruptedException {
        SetDaemon t1 = new SetDaemon();
        t1.setName("Daemon-Thread");
        t1.setDaemon(true); // Set the thread as a daemon thread and once the main thread finishes, the JVM will exit and the daemon thread will be terminated.
        t1.start();
        Thread.sleep(500);

        System.out.println("Main thread is exiting...");
    }
}
