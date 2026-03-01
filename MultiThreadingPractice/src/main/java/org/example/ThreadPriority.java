package org.example;

public class ThreadPriority extends Thread {

    public ThreadPriority(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            String a="";
            for(int j=0;j<100000;j++){
                a+="a";// To consume some CPU time
            }
            System.out.println(Thread.currentThread().getName() + " priority: " + Thread.currentThread().getPriority()+" count : "+i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }

    public static void main(String[] args) {
        ThreadPriority t1 = new ThreadPriority("Low Priority Thread");
        ThreadPriority t2 = new ThreadPriority("Medium Priority Thread");
        ThreadPriority t3 = new ThreadPriority("High Priority Thread");

        t1.setPriority(Thread.MIN_PRIORITY); // 1
        t2.setPriority(Thread.NORM_PRIORITY); // 5
        t3.setPriority(Thread.MAX_PRIORITY); // 10

        t1.start();
        t2.start();
        t3.start();

    }
}
