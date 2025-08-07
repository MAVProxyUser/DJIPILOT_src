package com.google.android.exoplayer.upstream;

import java.io.IOException;
import java.util.PriorityQueue;

public final class NetworkLock {
    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int v, int v1) {
        }
    }

    public static final int DOWNLOAD_PRIORITY;
    public static final int STREAMING_PRIORITY;
    private int highestPriority;
    public static final NetworkLock instance;
    private final Object lock;
    private final PriorityQueue queue;

    static {
    }

    public void add(int v) {
    }

    public void proceed(int v) throws InterruptedException {
        Object object0 = this.lock;
        synchronized(object0) {
            while(this.highestPriority < v) {
                this.lock.wait();
            }
            return;
        }
    }

    public boolean proceedNonBlocking(int v) {
    }

    public void proceedOrThrow(int v) throws PriorityTooLowException {
        Object object0 = this.lock;
        __monitor_enter(object0);
        try {
            if(this.highestPriority >= v) {
                __monitor_exit(object0);
                return;
            }
            throw new PriorityTooLowException(v, this.highestPriority);
        label_7:
            __monitor_exit(object0);
        }
        catch(Throwable throwable0) {
            goto label_7;
        }
        throw throwable0;
    }

    public void remove(int v) {
    }
}

