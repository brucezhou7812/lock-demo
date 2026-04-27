package com.example;

import com.example.counter.Counter;
import com.example.counter.InstanceLockCounter;
import com.example.thread.ThreadA;

public class Main {
    public static void main(String[] args) {
        Counter counter = new InstanceLockCounter();
        ThreadA threadA = new ThreadA(counter);
        Thread threadB = new Thread (() -> {
            for (int i=0; i<100000; i++) {
                counter.increment();
            }
        });

        threadA.start();
        threadB.start();

        try {
            threadA.join();
            threadB.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final count: " + counter.getCount());
    }
}