package com.alibaba.sdk.android.oss.common;

import java.util.Queue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

public class LogThreadPoolManager {
    private static final int ble;
    private static final int blf;
    private static final int blg;
    private static final int blh;
    private static final int bli;
    private static final int blj;
    private static LogThreadPoolManager blk;
    private final Queue bll;
    private final RejectedExecutionHandler blm;
    private final ScheduledExecutorService bln;
    private final ThreadPoolExecutor blo;
    private final Runnable blp;
    protected final ScheduledFuture blq;

    static {
        LogThreadPoolManager.blk = new LogThreadPoolManager();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    static ThreadPoolExecutor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogThreadPoolManager logThreadPoolManager0) {
        return logThreadPoolManager0.blo;
    }

    static Queue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogThreadPoolManager logThreadPoolManager0) {
    }

    public static LogThreadPoolManager xl() {
    }

    private boolean xm() {
    }

    class com.alibaba.sdk.android.oss.common.LogThreadPoolManager.1 implements RejectedExecutionHandler {
        final LogThreadPoolManager blr;

        com.alibaba.sdk.android.oss.common.LogThreadPoolManager.1(LogThreadPoolManager logThreadPoolManager0) {
        }

        @Override
        public void rejectedExecution(Runnable runnable0, ThreadPoolExecutor threadPoolExecutor0) {
        }
    }


    class com.alibaba.sdk.android.oss.common.LogThreadPoolManager.2 implements ThreadFactory {
        final LogThreadPoolManager blr;

        com.alibaba.sdk.android.oss.common.LogThreadPoolManager.2() {
            LogThreadPoolManager.this = logThreadPoolManager0;
            super();
        }

        @Override
        public Thread newThread(Runnable runnable0) {
            return new Thread(runnable0, "oss-android-log-thread");
        }
    }


    class com.alibaba.sdk.android.oss.common.LogThreadPoolManager.3 implements Runnable {
        final LogThreadPoolManager blr;

        com.alibaba.sdk.android.oss.common.LogThreadPoolManager.3() {
            LogThreadPoolManager.this = logThreadPoolManager0;
            super();
        }

        @Override
        public void run() {
            if(LogThreadPoolManager.this.xm()) {
                LogThreadPoolManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogThreadPoolManager.this).execute(((Runnable)LogThreadPoolManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogThreadPoolManager.this).poll()));
            }
        }
    }

}

