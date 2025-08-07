package com.bumptech.glide.load.engine.executor;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class FifoPriorityThreadPoolExecutor extends ThreadPoolExecutor {
    public static class DefaultThreadFactory implements ThreadFactory {
        int bwV;

        @Override
        public Thread newThread(Runnable runnable0) {

            class com.bumptech.glide.load.engine.executor.FifoPriorityThreadPoolExecutor.DefaultThreadFactory.1 extends Thread {
                final DefaultThreadFactory bwW;

                com.bumptech.glide.load.engine.executor.FifoPriorityThreadPoolExecutor.DefaultThreadFactory.1(DefaultThreadFactory fifoPriorityThreadPoolExecutor$DefaultThreadFactory0, Runnable runnable0, String s) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    static class LoadTask extends FutureTask implements Comparable {
        private final int order;
        private final int priority;

        public LoadTask(Runnable runnable0, Object object0, int v) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadTask fifoPriorityThreadPoolExecutor$LoadTask0) {
            int v = this.priority - fifoPriorityThreadPoolExecutor$LoadTask0.priority;
            return v == 0 ? this.order - fifoPriorityThreadPoolExecutor$LoadTask0.order : v;
        }

        @Override
        public int compareTo(Object object0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static class UncaughtThrowableStrategy extends Enum {
        public static final enum UncaughtThrowableStrategy IGNORE;
        public static final enum UncaughtThrowableStrategy LOG;
        public static final enum UncaughtThrowableStrategy THROW;
        private static final UncaughtThrowableStrategy[] bwX;

        static {
        }

        private UncaughtThrowableStrategy(String s, int v) {
        }

        UncaughtThrowableStrategy(String s, int v, com.bumptech.glide.load.engine.executor.FifoPriorityThreadPoolExecutor.1 fifoPriorityThreadPoolExecutor$10) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
        }

        public static UncaughtThrowableStrategy valueOf(String s) {
        }

        public static UncaughtThrowableStrategy[] values() {
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class com.bumptech.glide.load.engine.executor.FifoPriorityThreadPoolExecutor.UncaughtThrowableStrategy.1 extends UncaughtThrowableStrategy {
            com.bumptech.glide.load.engine.executor.FifoPriorityThreadPoolExecutor.UncaughtThrowableStrategy.1(String s, int v) {
            }

            @Override  // com.bumptech.glide.load.engine.executor.FifoPriorityThreadPoolExecutor$UncaughtThrowableStrategy
            protected void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class com.bumptech.glide.load.engine.executor.FifoPriorityThreadPoolExecutor.UncaughtThrowableStrategy.2 extends UncaughtThrowableStrategy {
            com.bumptech.glide.load.engine.executor.FifoPriorityThreadPoolExecutor.UncaughtThrowableStrategy.2(String s, int v) {
            }

            @Override  // com.bumptech.glide.load.engine.executor.FifoPriorityThreadPoolExecutor$UncaughtThrowableStrategy
            protected void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }
        }

    }

    private static final String TAG;
    private final AtomicInteger bwT;
    private final UncaughtThrowableStrategy bwU;

    public FifoPriorityThreadPoolExecutor(int v) {
    }

    public FifoPriorityThreadPoolExecutor(int v, int v1, long v2, TimeUnit timeUnit0, ThreadFactory threadFactory0, UncaughtThrowableStrategy fifoPriorityThreadPoolExecutor$UncaughtThrowableStrategy0) {
    }

    public FifoPriorityThreadPoolExecutor(int v, UncaughtThrowableStrategy fifoPriorityThreadPoolExecutor$UncaughtThrowableStrategy0) {
    }

    @Override
    protected void afterExecute(Runnable runnable0, Throwable throwable0) {
        super.afterExecute(runnable0, throwable0);
        if(throwable0 == null && ((runnable0 instanceof Future))) {
            Future future0 = (Future)runnable0;
            if((future0.isDone()) && !future0.isCancelled()) {
                try {
                    future0.get();
                }
                catch(InterruptedException interruptedException0) {
                    this.bwU.Wwwwwwwwwwwwwwwwwwwwwwwwwww(interruptedException0);
                }
                catch(ExecutionException executionException0) {
                    this.bwU.Wwwwwwwwwwwwwwwwwwwwwwwwwww(executionException0);
                }
                return;
            }
        }
    }

    @Override
    protected RunnableFuture newTaskFor(Runnable runnable0, Object object0) {
    }

    class com.bumptech.glide.load.engine.executor.FifoPriorityThreadPoolExecutor.1 {
    }

}

