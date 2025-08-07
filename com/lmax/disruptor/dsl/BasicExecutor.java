package com.lmax.disruptor.dsl;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

public class BasicExecutor implements Executor {
    private final ThreadFactory factory;
    private final Queue threads;

    public BasicExecutor(ThreadFactory threadFactory0) {
        this.threads = new ConcurrentLinkedQueue();
        this.factory = threadFactory0;
    }

    private String dumpThreadInfo() {
    }

    @Override
    public void execute(Runnable runnable0) {
    }

    @Override
    public String toString() {
    }
}

