package org.example.synchronised;

import org.example.ThreadPriority;

import java.util.concurrent.Callable;

public class TestSynchronisation extends Thread {




    public static void main(String[] args) {
        Counter counter=new Counter();
        MyThread t1=new MyThread(counter);
        MyThread t2=new MyThread(counter);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        }catch (Exception e){

        }
        System.out.println("Final count: " + counter.getCount());
    }


}
