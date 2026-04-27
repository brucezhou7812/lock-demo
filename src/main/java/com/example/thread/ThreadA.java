package com.example.thread;

import com.example.counter.Counter;

public class ThreadA extends Thread{
    private final Counter counter;

    public ThreadA(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 100000; i++) {
            counter.increment();
        }
    }
}
