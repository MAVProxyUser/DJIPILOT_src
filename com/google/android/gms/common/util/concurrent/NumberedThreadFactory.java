package com.google.android.gms.common.util.concurrent;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class NumberedThreadFactory implements ThreadFactory {
    private final int priority;
    private final ThreadFactory zzhr;
    private final String zzhs;
    private final AtomicInteger zzht;

    public NumberedThreadFactory(String s) {
        this(s, 0);
    }

    private NumberedThreadFactory(String s, int v) {
    }

    @Override
    public Thread newThread(Runnable runnable0) {
        zza zza0 = new zza(runnable0, 0);
        Thread thread0 = this.zzhr.newThread(zza0);
        int v = this.zzht.getAndIncrement();
        thread0.setName(this.zzhs + "[" + v + "]");
        return thread0;
    }
}

