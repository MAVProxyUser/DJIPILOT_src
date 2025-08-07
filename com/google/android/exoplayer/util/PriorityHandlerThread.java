package com.google.android.exoplayer.util;

import android.os.HandlerThread;

public final class PriorityHandlerThread extends HandlerThread {
    private final int priority;

    public PriorityHandlerThread(String s, int v) {
        super(s);
        this.priority = v;
    }

    @Override  // android.os.HandlerThread
    public void run() {
    }
}

