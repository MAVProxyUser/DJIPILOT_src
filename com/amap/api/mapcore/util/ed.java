package com.amap.api.mapcore.util;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class ed implements ThreadFactory {
    private static final AtomicInteger a;
    private final AtomicInteger b;
    private final String c;
    private final boolean d;
    private final ThreadGroup e;

    static {
    }

    public ed() {
    }

    public ed(String s) {
    }

    public ed(String s, boolean z) {
    }

    @Override
    public Thread newThread(Runnable runnable0) {
        Thread thread0 = new Thread(this.e, runnable0, this.c + this.b.getAndIncrement(), 0L);
        thread0.setDaemon(this.d);
        return thread0;
    }
}

