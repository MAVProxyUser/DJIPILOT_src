package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public final class ExecutorUtils {
    private static final long DEFAULT_TERMINATION_TIMEOUT;

    private static final void addDelayedShutdownHook(String s, ExecutorService executorService0) {
    }

    public static final void addDelayedShutdownHook(String s, ExecutorService executorService0, long v, TimeUnit timeUnit0) {
        Runtime.getRuntime().addShutdownHook(new Thread(new BackgroundPriorityRunnable(s, executorService0, v, timeUnit0) {
            final ExecutorService val$service;
            final String val$serviceName;
            final long val$terminationTimeout;
            final TimeUnit val$timeUnit;

            @Override  // com.google.firebase.crashlytics.internal.common.BackgroundPriorityRunnable
            public void onRun() {
            }
        }, "Crashlytics Shutdown Hook for " + s));
    }

    public static ExecutorService buildSingleThreadExecutorService(String s) {
    }

    public static ScheduledExecutorService buildSingleThreadScheduledExecutorService(String s) {
    }

    public static final ThreadFactory getNamedThreadFactory(String s) {

        class com.google.firebase.crashlytics.internal.common.ExecutorUtils.1 implements ThreadFactory {
            final AtomicLong val$count;
            final String val$threadNameTemplate;

            com.google.firebase.crashlytics.internal.common.ExecutorUtils.1(String s, AtomicLong atomicLong0) {
                this.val$threadNameTemplate = s;
                this.val$count = atomicLong0;
                super();
            }

            @Override
            public Thread newThread(Runnable runnable0) {
                Thread thread0 = Executors.defaultThreadFactory().newThread(new BackgroundPriorityRunnable(runnable0) {
                    final Runnable val$runnable;

                    {
                        com.google.firebase.crashlytics.internal.common.ExecutorUtils.1.this = executorUtils$10;
                        this.val$runnable = runnable0;
                    }

                    @Override  // com.google.firebase.crashlytics.internal.common.BackgroundPriorityRunnable
                    public void onRun() {
                    }
                });
                thread0.setName(this.val$threadNameTemplate + this.val$count.getAndIncrement());
                return thread0;
            }
        }

    }
}

