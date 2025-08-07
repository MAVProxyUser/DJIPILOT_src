package io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    static final class RxCustomThread extends Thread implements NonBlockingThread {
        RxCustomThread(Runnable runnable0, String s) {
        }
    }

    final boolean nonBlocking;
    final String prefix;
    final int priority;
    private static final long serialVersionUID;

    public RxThreadFactory(String s) {
        this(s, 5, false);
    }

    public RxThreadFactory(String s, int v) {
    }

    public RxThreadFactory(String s, int v, boolean z) {
    }

    @Override
    public Thread newThread(Runnable runnable0) {
    }

    @Override
    public String toString() {
    }
}

