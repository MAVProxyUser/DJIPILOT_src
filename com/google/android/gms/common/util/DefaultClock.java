package com.google.android.gms.common.util;

public class DefaultClock implements Clock {
    private static final DefaultClock zzgm;

    static {
        DefaultClock.zzgm = new DefaultClock();
    }

    @Override  // com.google.android.gms.common.util.Clock
    public long currentThreadTimeMillis() {
    }

    @Override  // com.google.android.gms.common.util.Clock
    public long currentTimeMillis() {
    }

    @Override  // com.google.android.gms.common.util.Clock
    public long elapsedRealtime() {
    }

    public static Clock getInstance() {
    }

    @Override  // com.google.android.gms.common.util.Clock
    public long nanoTime() {
    }
}

