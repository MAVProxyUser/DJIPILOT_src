package com.facebook.stetho.inspector.helper;

import com.facebook.stetho.common.ThreadBound;
import com.facebook.stetho.common.UncheckedCallable;
import com.facebook.stetho.common.Util;

public abstract class ThreadBoundProxy implements ThreadBound {
    private final ThreadBound mEnforcer;

    public ThreadBoundProxy(ThreadBound threadBound0) {
        this.mEnforcer = (ThreadBound)Util.throwIfNull(threadBound0);
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final boolean checkThreadAccess() {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final Object postAndWait(UncheckedCallable uncheckedCallable0) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final void postAndWait(Runnable runnable0) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final void postDelayed(Runnable runnable0, long v) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final void removeCallbacks(Runnable runnable0) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final void verifyThreadAccess() {
    }
}

