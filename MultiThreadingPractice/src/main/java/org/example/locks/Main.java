package org.example.locks;

public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        BankAccount bankAccount2 = new BankAccount();
        //This is another way of directly calling a method using a new Thread without creating a separate class that extends Thread or implements Runnable
        Runnable task = new Runnable() {
            @Override
            public void run() {
                try {
                    bankAccount.withdrawWithSynchronised(50);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Runnable task2 = new Runnable() {
            @Override
            public void run() {
                try {
                    bankAccount2.withdrawWithExplicitLock(50);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };


        Thread t1 = new Thread(task, "T1");
        Thread t2 = new Thread(task, "T2");
        t1.start();
        t2.start();
        Thread t3 = new Thread(task2, "T3");
        Thread t4 = new Thread(task2, "T4");
        t3.start();
        t4.start();
    }
}
