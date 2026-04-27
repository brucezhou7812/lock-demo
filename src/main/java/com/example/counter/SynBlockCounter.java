package com.example.counter;

public class SynBlockCounter implements Counter {
    private int count;

    public SynBlockCounter() {
        this.count = 0;
    }

    public void increment() {
        synchronized(this) {
            this.count++;
        }
    }

    public int getCount() {
        synchronized(this) {
            return this.count;
        }
    }
}
