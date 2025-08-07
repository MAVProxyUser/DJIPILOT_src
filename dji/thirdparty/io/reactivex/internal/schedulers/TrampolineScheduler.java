package dji.thirdparty.io.reactivex.internal.schedulers;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class TrampolineScheduler extends Scheduler {
    static final class SleepingRunnable implements Runnable {
        private final long execTime;
        private final Runnable run;
        private final TrampolineWorker worker;

        SleepingRunnable(Runnable runnable0, TrampolineWorker trampolineScheduler$TrampolineWorker0, long v) {
        }

        @Override
        public void run() {
        }
    }

    static final class TimedRunnable implements Comparable {
        final int count;
        volatile boolean disposed;
        final long execTime;
        final Runnable run;

        TimedRunnable(Runnable runnable0, Long long0, int v) {
        }

        public int compareTo(TimedRunnable trampolineScheduler$TimedRunnable0) {
        }

        @Override
        public int compareTo(Object object0) {
        }
    }

    static final class TrampolineWorker extends Worker implements Disposable {
        final AtomicInteger counter;
        volatile boolean disposed;
        final PriorityBlockingQueue queue;
        private final AtomicInteger wip;

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.disposed = true;
        }

        Disposable enqueue(Runnable runnable0, long v) {

            class dji.thirdparty.io.reactivex.internal.schedulers.TrampolineScheduler.TrampolineWorker.1 implements Runnable {
                final TimedRunnable val$timedRunnable;

                dji.thirdparty.io.reactivex.internal.schedulers.TrampolineScheduler.TrampolineWorker.1(TrampolineWorker trampolineScheduler$TrampolineWorker0, TimedRunnable trampolineScheduler$TimedRunnable0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0) {
            return this.enqueue(runnable0, this.now(TimeUnit.MILLISECONDS));
        }

        @Override  // dji.thirdparty.io.reactivex.Scheduler$Worker
        public Disposable schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        }
    }

    private static final TrampolineScheduler INSTANCE;

    static {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Worker createWorker() {
    }

    public static TrampolineScheduler instance() {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
    }
}

