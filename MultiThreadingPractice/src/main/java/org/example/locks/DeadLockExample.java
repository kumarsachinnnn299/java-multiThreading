package org.example.locks;

class Pen {
    public synchronized void writeWithPenAndPaper(Paper paper) {
        System.out.println("Writing with pen and paper by " + Thread.currentThread().getName());
        paper.finishWriting();
    }

    public synchronized void finishWriting() {
        System.out.println("Thread " + Thread.currentThread().getName() + " has finished writing using pen " + this);
    }
}

class Paper {
    public synchronized void writeWithPaperAndPen(Pen pen) {
        System.out.println("Writing with paper and pen by " + Thread.currentThread().getName());
        pen.finishWriting();
    }

    public synchronized void finishWriting() {
        System.out.println("Thread " + Thread.currentThread().getName() + " has finished writing using paper " + this);
    }
}

class Task1 implements Runnable {

    private final Pen pen;
    private final Paper paper;

    public Task1(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        pen.writeWithPenAndPaper(paper);
    }
}

class Task2 implements Runnable {

    private final Pen pen;
    private final Paper paper;

    public Task2(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        paper.writeWithPaperAndPen(pen);
    }
}

public class DeadLockExample {


    public static void main(String[] args) {
        Pen pen = new Pen();
        Paper paper = new Paper();
        Task1 task1 = new Task1(pen, paper);
        Task2 task2 = new Task2(pen, paper);
        Thread t1 = new Thread(task1, "Thread-1");
        Thread t2 = new Thread(task2, "Thread-2");
        t1.start();
        t2.start();

    }
}

