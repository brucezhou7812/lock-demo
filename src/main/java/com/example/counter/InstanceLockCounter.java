package com.example.counter;

public class InstanceLockCounter implements Counter{
    private int count;

    public InstanceLockCounter() {
        this.count = 0;
    }

    public synchronized void increment() {
        this.count++;
    }

    public synchronized int getCount() {
        return this.count;
    }
}
