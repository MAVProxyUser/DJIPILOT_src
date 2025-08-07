package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

public final class TaskExecutors {
    static final class zza implements Executor {
        private final Handler mHandler;

        public zza() {
            this.mHandler = new Handler(Looper.getMainLooper());
        }

        @Override
        public final void execute(Runnable runnable0) {
        }
    }

    public static final Executor MAIN_THREAD;
    static final Executor zzw;

    static {
    }
}

